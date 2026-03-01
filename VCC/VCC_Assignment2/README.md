# Cloud Virtualization & Auto-Scaling on Google Cloud Platform

## Project Overview

This project demonstrates the deployment of a Virtual Machine (VM) on Google Cloud Platform (GCP), implementation of auto-scaling based on workload, and configuration of cloud security using firewall rules and IAM policies.

The objective is to showcase cloud virtualization concepts including scalability, availability, and secure infrastructure management.

---

## Technologies Used

* Google Cloud Platform (GCP)
* Compute Engine
* Managed Instance Groups (MIG)
* Auto-Scaling Policies
* Identity and Access Management (IAM)
* VPC Firewall Rules

---

## Architecture Overview

The system consists of:

* Internet users accessing the application via HTTP
* Firewall rules controlling inbound traffic
* Managed Instance Group hosting multiple VM instances
* Auto-scaler adjusting instance count based on CPU utilization
* IAM roles enforcing access control

Architecture Diagram:

Architecture Design.png

---

## Implementation Steps

### Create GCP Project

* Created a new GCP project
* Enabled Compute Engine API and Monitoring API
* Configured billing account

---

### VM Instance Creation

* Machine Type: e2-medium
* OS: Ubuntu 22.04
* Enabled HTTP and HTTPS traffic
* Installed Apache Web Server

```bash
sudo apt update
sudo apt install apache2 -y
```

---

### Instance Template Configuration

Created an instance template with startup script:

```bash
#! /bin/bash
apt update
apt install apache2 -y
echo "Auto Scaled Instance Working" > /var/www/html/index.html
systemctl restart apache2
```

---

### Managed Instance Group (MIG)

* Created Managed Instance Group
* Initial Instances: 1–2
* Used instance template
* Enabled health monitoring

---

### Auto-Scaling Configuration

Auto-scaling policy configured as:

| Parameter         | Value           |
| ----------------- | --------------- |
| Metric            | CPU Utilization |
| Target CPU        | 60%             |
| Minimum Instances | 1               |
| Maximum Instances | 5               |

Scaling behavior:

* High CPU → New VM instances created
* Low CPU → Extra instances removed

---

### Firewall Configuration

#### Allow HTTP Traffic

* Port: 80
* Source: 0.0.0.0/0

#### Secure SSH Access

* Port: 22
* Access limited to administrator IP

---

### IAM Security Implementation

Applied least-privilege access model.

| Role              | Permission          |
| ----------------- | ------------------- |
| Compute Viewer    | Read-only access    |
| Compute Admin     | Instance management |
| Security Reviewer | Security audit      |

---

### Auto-Scaling Testing

CPU load generated using:

```bash
stress-ng --cpu 0 --timeout 600
```

Observed:

* CPU utilization increased
* Auto-scaler created additional VM instances
* Instances scaled down after load reduced

---

## Security Measures Implemented

* IAM Role-based access control
* Firewall ingress filtering
* Restricted SSH access
* Network isolation via VPC

---

## Results

* Successfully deployed scalable cloud infrastructure
* Automatic scaling based on workload verified
* Secure access enforced through IAM and firewall policies

---

## Repository Structure

```
cloud-vm-autoscaling-gcp/
│
├── README.md
├── architecture-diagram.png
├── startup-script.sh
```

---

## Demo Video
https://www.youtube.com/watch?v=5JKx2e--fFM

---

## Learning Outcomes

* Understanding of cloud virtualization
* Hands-on experience with GCP Compute Engine
* Implementation of auto-scaling strategies
* Cloud security configuration using IAM and firewall rules

---

## Author

Jagdish Kumar
M.Tech AI
Roll. No - M30AI2030

---
