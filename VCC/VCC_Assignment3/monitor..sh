#!/bin/bash

THRESHOLD=75

while true
do
  CPU=$(top -bn1 | grep "Cpu(s)" | awk '{print 100 - $8}')
  CPU_INT=${CPU%.*}

  echo "CPU Usage: $CPU_INT%"

  if [ "$CPU_INT" -gt "$THRESHOLD" ]; then
    echo "Threshold exceeded!"
    bash trigger_cloud.sh
    break
  fi

  sleep 5
done