# Use Java 17 base image
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Install netcat-openbsd for wait-for-it.sh
RUN apt-get update && apt-get install -y netcat-openbsd

# Copy the built jar file into the container
COPY build/libs/*.jar app.jar

# Copy the wait-for-it script into the container
COPY wait-for-it.sh /wait-for-it.sh
RUN chmod +x /wait-for-it.sh

# Expose the port your app runs on
EXPOSE 8082

# Wait for Redis before starting the app
ENTRYPOINT ["/wait-for-it.sh", "redis", "6379", "--", "java", "-jar", "app.jar"]