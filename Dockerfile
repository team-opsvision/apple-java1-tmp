FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /src
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN chmod +x mvnw && ./mvnw -B -ntp dependency:go-offline
COPY src ./src
RUN ./mvnw -B -ntp package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S app && adduser -S -G app app
COPY --from=build /src/target/*.jar /app/app.jar
USER app
EXPOSE 8081
HEALTHCHECK --interval=10s --timeout=3s CMD wget -q -O - http://localhost:8081/actuator/health | grep -q UP
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
