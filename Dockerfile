FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Detecta el jar más pesado = el fat jar
RUN mkdir /tmp/jar

COPY target/*.jar /tmp/jar/

RUN FAT_JAR=$(ls -S /tmp/jar | head -n 1) && mv /tmp/jar/$FAT_JAR /app/app.jar

ENTRYPOINT ["java","-jar","/app/app.jar"]
