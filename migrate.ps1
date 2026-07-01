# migrate.ps1
# Загружаем .env файл
Get-Content .env | ForEach-Object {
    $key, $value = $_ -split '=', 2
    if ($key -and $value -and -not $key.StartsWith('#')) {
        [Environment]::SetEnvironmentVariable($key.Trim(), $value.Trim(), 'Process')
    }
}

mvn flyway:migrate