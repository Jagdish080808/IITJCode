# Auto Scaling from Local VM to Google Cloud

## 📌 Overview
This project demonstrates a hybrid auto-scaling system where a local VM monitors CPU usage and automatically triggers deployment of an application on a Google Cloud VM when CPU usage exceeds 75%.

---

## 🧩 Architecture

Local VM → CPU Monitoring → Threshold → Trigger Script → GCP VM → Application Deployment

---

## ⚙️ Technologies Used

- VirtualBox (Local VM)
- Ubuntu Server
- Spring Boot (Java 17)
- Google Cloud Platform (Compute Engine)
- gcloud CLI
- Bash Scripting

---

## 🚀 Setup Instructions

### 1. Run Application on Local VM
```bash
java -jar app.jar --server.address=0.0.0.0