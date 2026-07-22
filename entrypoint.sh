#!/bin/sh
set -e

openssl pkcs12 -export -in /etc/secrets/service.cert -inkey /etc/secrets/service.key -out /tmp/client.keystore.p12 -name service_key -passout pass:changeit
keytool -import -file /etc/secrets/ca.pem -alias aiven-ca -keystore /tmp/client.truststore.jks -storepass changeit -noprompt

exec java -jar app.jar