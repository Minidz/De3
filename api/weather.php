<?php
include '../config.php';
header('Content-Type: application/json');

$sql = "SELECT sd.id_data, sd.temp_value, sd.humidity_value, sd.pressure_value,
               sd.wind_value, sd.created_at, w.name AS weather_name
        FROM sensor_data sd
        LEFT JOIN weather w ON sd.id_weather = w.id_weather
        ORDER BY sd.created_at DESC";

$result = $conn->query($sql);

$data = [];
while ($row = $result->fetch_assoc()) {
    $data[] = $row;
}

echo json_encode([
    'success' => true,
    'data' => $data
]);
