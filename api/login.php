<?php
include '../config.php';

$email    = trim($_POST['email'] ?? '');
$password = $_POST['password'] ?? '';

if ($email === "" || $password === "") {
    echo json_encode(["success" => false]);
    exit;
}

$sql = "SELECT * FROM users 
        WHERE email='$email' 
        AND password=MD5('$password')";
$result = $conn->query($sql);
$user = $result->fetch_assoc();

if (!$user) {
    echo json_encode(["success" => false]);
    exit;
}

echo json_encode([
    "success" => true,
    'user_id' => (int) $user['id_user']
]);
