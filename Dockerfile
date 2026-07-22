FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /docVault
COPY pom.xml .
COPY src ./src
RUN mvn clean install -DskipTests

# FROM eclipse-temurin:21-jre-alpine AS runtime
# WORKDIR /docVault
# COPY --from=build /docVault/target/file-upload-0.0.1-SNAPSHOT.jar app.jar
# ENTRYPOINT ["java", "-jar", "app.jar"]

FROM eclipse-temurin:21-jre-alpine AS runtime
WORKDIR /docVault
COPY --from=build /docVault/target/file-upload-0.0.1-SNAPSHOT.jar app.jar
COPY entrypoint.sh entrypoint.sh
RUN chmod +x entrypoint.sh
ENTRYPOINT ["./entrypoint.sh"]