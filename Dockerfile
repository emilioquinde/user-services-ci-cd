FROM eclipse-temurin:24-jdk-alpine

WORKDIR /app

COPY . .

RUN chmod +x gradlew && ./gradlew bootJar --no-daemon && rm build/libs/*-plain.jar

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java -jar build/libs/*.jar"]