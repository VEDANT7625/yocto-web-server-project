# Yocto Web Server Project

## Overview
This project demonstrates building a custom embedded Linux system using Yocto and deploying a web application using lighttpd.

## Features
- Custom Yocto image
- HTML & CSS webpage
- Lighttpd web server
- Runs on QEMU

## Steps
1. Build Yocto image using bitbake
2. Create custom layer (meta-custom)
3. Add webpage recipe
4. Deploy files to /var/www/html
5. Run QEMU
6. Verify using:
   wget -O- http://localhost

## Output
Webpage successfully served inside embedded system.

## Author
Vedant Kumar
