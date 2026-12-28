FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace
COPY gradlew build.gradle settings.gradle ./
COPY gradle/ gradle/
COPY src/ src/
RUN --mount=type=cache,id=client-spring-gradle,target=/root/.gradle,sharing=locked \
    sh gradlew --no-daemon bootJar

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /workspace/build/libs/*.jar app.jar
ADD --checksum=sha256:0315f3f657876302c6205a98d4036ec775dca529c5d0419ca60ee669c688239f https://github.com/prometheus/jmx_exporter/releases/download/1.5.0/jmx_prometheus_javaagent-1.5.0.jar jmx-agent.jar
COPY jmx-exporter.yml ./
ENTRYPOINT ["java", "-javaagent:/app/jmx-agent.jar=9404:/app/jmx-exporter.yml", "-jar", "/app/app.jar"]
