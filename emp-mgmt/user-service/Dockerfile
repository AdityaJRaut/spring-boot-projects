# Use an official Java runtime as base image
FROM eclipse-temurin:21-jdk

# Set the working directory
WORKDIR /app

# Copy the jar file
COPY target/my-app.jar app.jar

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
