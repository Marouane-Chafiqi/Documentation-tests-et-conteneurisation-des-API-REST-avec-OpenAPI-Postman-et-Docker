#!/bin/sh
# npm i -g newman newman-reporter-htmlextra
cd "$(dirname "$0")"
for p in 8081 8082 8083; do
  newman run Product_API.postman_collection.json -e dev.postman_environment.json \
    --env-var baseUrl=http://localhost:$p -r cli,htmlextra --reporter-htmlextra-export report-$p.html
done
