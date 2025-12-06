FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copiază orice .jar din target ca app.jar
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Port intern al aplicației (application.properties -> server.port=8084)
EXPOSE 8084

ENTRYPOINT ["java", "-jar", "app.jar"]
