FROM ubuntu:latest
LABEL authors="shyam"

# Step 1: Use a lightweight JDK base image
FROM openjdk:21-jdk-slim

#Step 2: Set a working directory
WORKDIR /app

#Step 3: Copy the JAR file into the container
COPY target/*.jar app.jar

#Step 4: Expose the port your app runs on (usually 8080)
EXPOSE 8080

#Step 5: Run the JAR
ENTRYPOINT ["java", "-jar", "app.jar"]