FROM eclipse-temurin:17-jdk
WORKDIR /app
RUN apt-get update && apt-get install -y netcat-openbsd
COPY build/libs/app.jar app.jar
COPY wait-for-it.sh /wait-for-it.sh
RUN chmod +x /wait-for-it.sh
EXPOSE 8083
ENTRYPOINT ["/wait-for-it.sh", "redis", "6379", "--", "java", "-jar", "app.jar"]