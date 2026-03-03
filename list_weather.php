<?php

include 'config.php';

$sql = "SELECT sd.* , w.name
        FROM `sensor_data` sd
        LEFT JOIN weather w
        ON w.id_weather = sd.id_weather";
$sensor_datas = $conn->query($sql);

?>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>List of Weather Data</title>
    <style>
        table {
            width: 100%;
            border-collapse: collapse;
        }

        th,
        td {
            border: 1px solid black;
            border-collapse: collapse;
            text-align: center;
        }

        table {
            margin-left: auto;
            margin-right: auto;
            width: 100%;
        }
    </style>
</head>

<body>
    <h1 style="color: blue;">List of Weather Data</h1>
    <table border="1">
        <tr>
            <th>No</th>
            <th>Temperature</th>
            <th>Humidity</th>
            <th>Pressure</th>
            <th>Wind speed</th>
            <th>Weather</th>
            <th>#</th>
        </tr>
        <?php foreach ($sensor_datas as $sensor_data) { ?>
            <tr>
                <td><?php echo $sensor_data['id_data']; ?></td>
                <td><?php echo $sensor_data['temp_value']; ?></td>
                <td><?php echo $sensor_data['humidity_value']; ?></td>
                <td><?php echo $sensor_data['pressure_value']; ?></td>
                <td><?php echo $sensor_data['wind_value']; ?></td>
                <td><?php echo $sensor_data['name']; ?></td>
                <td><a href="delete_weather.php?id_data=<?php echo $sensor_data['id_data']; ?>">Delete</a></td>
            </tr>
        <?php } ?>
    </table>
</body>

</html>