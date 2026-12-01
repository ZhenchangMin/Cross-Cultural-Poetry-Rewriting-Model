FROM node:22-bookworm-slim AS frontend
WORKDIR /build
COPY vue-poem-project/package*.json ./
RUN npm ci --no-audit --no-fund --replace-registry-host=always
COPY vue-poem-project/ ./
RUN npm run build

FROM maven:3.9-eclipse-temurin-17 AS backend
WORKDIR /build
COPY poem/pom.xml ./
COPY poem/src/ src/
COPY --from=frontend /build/dist/ src/main/resources/static/
RUN mvn -B package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=backend /build/target/demo-*.jar app.jar
USER 10001
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=55.0 -XX:+UseSerialGC"
CMD ["java", "-jar", "app.jar"]
