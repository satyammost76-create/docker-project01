# base image with jdk21
FROM eclipse-temurin:21-jdk-jammy

# working directory inside container
WORKDIR /app

# copy jar file into container
COPY target/demo-docker-project01-0.0.1-SNAPSHOT.jar app.jar

# expose application port (container port)
EXPOSE 8080

# command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]








