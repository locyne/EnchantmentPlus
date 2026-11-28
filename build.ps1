param(
    [string]$McDir   = "G:\Mojang\Minecraft\UnOffical\HMCL\.minecraft",
    [string]$Version = "26.3-Fabric_GA"
)
$ErrorActionPreference = "Stop"
$root    = Split-Path -Parent $MyInvocation.MyCommand.Path
$verDir  = Join-Path $McDir "versions\$Version"
$client  = Join-Path $verDir "$Version.jar"
$javaHome = "E:\Dev\Env\Java\Java25\jdk-25.0.2"
$javac   = Join-Path $javaHome "bin\javac.exe"
$jarTool = Join-Path $javaHome "bin\jar.exe"

if (-not (Test-Path $client)) { throw "client jar not found: $client" }

$json = Get-Content (Join-Path $verDir "$Version.json") -Raw | ConvertFrom-Json
$cp = New-Object System.Collections.Generic.List[string]
$cp.Add($client)
foreach ($lib in $json.libraries) {
    $a = $lib.downloads.artifact
    if ($a -and $a.path) {
        $p = Join-Path (Join-Path $McDir "libraries") $a.path
        if (Test-Path $p) { $cp.Add($p) }
    }
}
Get-ChildItem (Join-Path $McDir "libraries\net\fabricmc\sponge-mixin") -Recurse -Filter *.jar -ErrorAction SilentlyContinue |
    ForEach-Object { $cp.Add($_.FullName) }
Get-ChildItem (Join-Path $McDir "libraries\net\fabricmc\fabric-loader") -Recurse -Filter *.jar -ErrorAction SilentlyContinue |
    ForEach-Object { $cp.Add($_.FullName) }

# ModMenu API (Fabric GUI integration)
$modmenu = Get-ChildItem (Join-Path $verDir "mods") -Filter "modmenu-*.jar" -ErrorAction SilentlyContinue | Select-Object -First 1
if ($modmenu) { $cp.Add($modmenu.FullName) } else { Write-Warning "ModMenu jar not found; Fabric config screen will not compile" }

# NeoForge API (NeoForge config screen integration)
$neoforgeJar = Get-ChildItem (Join-Path $McDir "libraries\net\neoforged\neoforge") -Recurse -Filter "*26.3*-universal.jar" -ErrorAction SilentlyContinue | Select-Object -First 1
if ($neoforgeJar) { $cp.Add($neoforgeJar.FullName) } else { Write-Warning "NeoForge universal jar not found" }

# Cloth Config API (visual config screen)
$cloth = Get-ChildItem (Join-Path $verDir "mods") -Filter "cloth-config-*.jar" -ErrorAction SilentlyContinue | Select-Object -First 1
if ($cloth) { $cp.Add($cloth.FullName) } else { Write-Warning "Cloth Config jar not found; visual screen will use the JSON fallback" }

$fml = Join-Path $root "libs\fml-loader-12.0.17.jar"
if (Test-Path $fml) { $cp.Add($fml) }
$cpString = ($cp | Select-Object -Unique) -join ";"

$out = Join-Path $root "build\classes"
$dist = Join-Path $root "build"
if (Test-Path $out) { Remove-Item $out -Recurse -Force }
New-Item -ItemType Directory -Force -Path $out | Out-Null

$sources = Get-ChildItem (Join-Path $root "src\main\java") -Recurse -Filter *.java | ForEach-Object { $_.FullName }
& $javac --release 21 -encoding UTF-8 -cp $cpString -d $out $sources
if ($LASTEXITCODE -ne 0) { throw "javac failed" }

Copy-Item (Join-Path $root "src\main\resources\*") $out -Recurse -Force

$jarPath = Join-Path $dist "EnchantmentPlus_v1.4.0_26.3.jar"
if (Test-Path $jarPath) { Remove-Item $jarPath -Force }
& $jarTool --create --file $jarPath -C $out .
if ($LASTEXITCODE -ne 0) { throw "jar failed" }
Write-Host ""
Write-Host "built: $jarPath"
Write-Host "size : $((Get-Item $jarPath).Length) bytes"
