#! /bin/bash 
apt update
apt install apache2 -y 
echo "Auto Scaled Instance Working" > /var/www/html/index.html 
systemctl restart apache2