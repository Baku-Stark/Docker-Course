FROM maven:3.9.9-eclipse-temurin-21-alpine AS build

WORKDIR /workspace

COPY api/pom.xml api/pom.xml
RUN mvn -B -f api/pom.xml dependency:go-offline

COPY api/src api/src
RUN mvn -B -f api/pom.xml -DskipTests package

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

RUN addgroup -S spring && adduser -S spring -G spring
COPY --from=build --chown=spring:spring /workspace/api/target/api-0.0.1-SNAPSHOT.jar app.jar

USER spring

EXPOSE 4000

HEALTHCHECK --interval=10s --timeout=3s --start-period=30s --retries=5 \
  CMD wget -q -O /dev/null http://127.0.0.1:4000/api/v1/index/ || exit 1

ENTRYPOINT ["sh", "-c", "exec java ${JAVA_OPTS:-} -jar /app/app.jar"]