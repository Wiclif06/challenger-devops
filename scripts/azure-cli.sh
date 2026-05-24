#!/bin/bash

# Script de provisionamento da infraestrutura AlwaysPet na Azure.
# Ajuste as variáveis abaixo antes de executar.

RESOURCE_GROUP="rg-alwayspet-devops"
LOCATION="brazilsouth"
VM_NAME="vm-alwayspet"
ADMIN_USER="azureuser"
IMAGE="Ubuntu2204"
SIZE="Standard_B1s"

az group create --name $RESOURCE_GROUP --location $LOCATION

az vm create \
  --resource-group $RESOURCE_GROUP \
  --name $VM_NAME \
  --image $IMAGE \
  --size $SIZE \
  --admin-username $ADMIN_USER \
  --generate-ssh-keys \
  --public-ip-sku Standard

az vm open-port --resource-group $RESOURCE_GROUP --name $VM_NAME --port 22
az vm open-port --resource-group $RESOURCE_GROUP --name $VM_NAME --port 8080
az vm open-port --resource-group $RESOURCE_GROUP --name $VM_NAME --port 8082
az vm open-port --resource-group $RESOURCE_GROUP --name $VM_NAME --port 9092

az vm run-command invoke \
  --resource-group $RESOURCE_GROUP \
  --name $VM_NAME \
  --command-id RunShellScript \
  --scripts "
    sudo apt-get update -y
    sudo apt-get install -y ca-certificates curl gnupg git nano
    sudo install -m 0755 -d /etc/apt/keyrings
    curl -fsSL https://download.docker.com/linux/ubuntu/gpg | sudo gpg --dearmor -o /etc/apt/keyrings/docker.gpg
    sudo chmod a+r /etc/apt/keyrings/docker.gpg
    echo \"deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.gpg] https://download.docker.com/linux/ubuntu $(. /etc/os-release && echo $VERSION_CODENAME) stable\" | sudo tee /etc/apt/sources.list.d/docker.list > /dev/null
    sudo apt-get update -y
    sudo apt-get install -y docker-ce docker-ce-cli containerd.io docker-buildx-plugin docker-compose-plugin
    sudo usermod -aG docker $ADMIN_USER
    docker --version
    docker compose version
  "

az vm show -d -g $RESOURCE_GROUP -n $VM_NAME --query publicIps -o tsv
