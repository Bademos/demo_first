# Этап извлечения слоев
FROM eclipse-temurin:17-jre-alpine AS builder

WORKDIR /builder

# Копируем JAR и извлекаем слои
COPY target/demo_first-0.0.1-SNAPSHOT.jar application.jar
RUN java -Djarmode=layertools -jar application.jar extract

# Финальный этап
FROM eclipse-temurin:17-jre-alpine

WORKDIR /application

# Копируем слои по отдельности (для оптимального кэширования)
COPY --from=builder /builder/dependencies/ ./
COPY --from=builder /builder/spring-boot-loader/ ./
COPY --from=builder /builder/snapshot-dependencies/ ./
COPY --from=builder /builder/application/ ./

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
  CMD wget -qO- http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["java", "org.springframework.boot.loader.launch.JarLauncher"]
