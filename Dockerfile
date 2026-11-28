FROM amazoncorretto:25-alpine3.24

ARG JAR_FILE=discordbot/build/libs/moneycrew-discord*-all.jar
COPY ${JAR_FILE} app.jar

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-XX:+UseSerialGC", "-jar", "/app.jar"]
