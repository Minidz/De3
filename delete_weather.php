<?php

include 'config.php';

$id_data = $_GET['id_data'];

$sql = "DELETE FROM sensor_data WHERE id_data='$id_data'";
$sensor_data = $conn->query($sql);

header("Location: list_weather.php");
