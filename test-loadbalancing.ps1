$counts = @{}

for ($i = 1; $i -le 30; $i++) {
    $response = Invoke-RestMethod -Uri "http://localhost:8082/products/comm/1"
    $instance = $response.instance

    if ($counts.ContainsKey($instance)) {
        $counts[$instance]++
    } else {
        $counts[$instance] = 1
    }

    Write-Host "Request $i -> $instance"
}

Write-Host "`nSummary:"
$counts.GetEnumerator() | ForEach-Object {
    Write-Host "$($_.Key) handled $($_.Value) requests"
}