<?php

$json=file_get_contents('php://input');
$data=json_decode($json,true);

$name=$data['name'];
$number=$data['number'];
$email=$data['email'];

$temp=array();

$temp['name'] =$name;
$temp['number'] =$number;
$temp['email'] =$email;

echo json_encode ($temp);


?>