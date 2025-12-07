FROM eclipse-temurin:21-jre
VOLUME /tmp
# Copy the fat jar built by Gradle into the image
COPY build/libs/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
