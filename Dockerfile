# ---------- build ----------
FROM gradle:8.14-jdk21 AS build
WORKDIR /workspace
COPY . .
RUN gradle clean build -x test --no-daemon

# ---------- runtime ----------
FROM eclipse-temurin:21-jre-alpine
RUN apk add --no-cache curl
WORKDIR /app
COPY --from=build /workspace/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
