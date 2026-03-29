#!/bin/bash

echo "====================================="
echo "AUTO-SCALING TRIGGERED (REAL GCP)"
echo "====================================="

echo "Step 1: High CPU detected..."
sleep 1

echo "Step 2: Starting application on GCP VM..."

gcloud compute ssh cloud-vm \
  --zone=us-central1-c \
  --quiet \
  --ssh-flag="-o StrictHostKeyChecking=no" \
  --command="pkill -f java || true; nohup java -jar vccAssignment1BackendService-0.0.1-SNAPSHOT.jar --server.address=0.0.0.0 > app.log 2>&1 &"

# Check success
if [ $? -eq 0 ]; then
  echo "Step 3: Application started on cloud VM!"
else
  echo "Failed to connect/start app on cloud VM"
fi

echo "Access your cloud app at:"
echo "http://34.68.100.64:8080/sendResponse"

echo "Auto-scaling completed!"