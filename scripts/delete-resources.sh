#!/bin/bash

RESOURCE_GROUP="rg-alwayspet-devops"

az group delete --name $RESOURCE_GROUP --yes --no-wait

echo "Solicitação de exclusão enviada para o grupo de recursos: $RESOURCE_GROUP"
echo "Após alguns minutos, confirme no portal da Azure e tire o print da remoção."
