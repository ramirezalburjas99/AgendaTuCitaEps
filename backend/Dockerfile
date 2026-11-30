# ------------- EPATA 1: COMPILAR EL WAR -----------------
FROM maven:3.9-eclipse-temurin-26 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q -B clean package -DskipTests

#-------------- ETAPA 2: EJECUTAR -------------------
FROM eclipse-temurin:26-jre
WORKDIR /app
ENV TZ=AMERICA/BOGOTA
COPY --from=build /app/target/*.war app.war
EXPOSE 8080
ENTRYPOINT ["java", "-XX:+UseSerialGC", "-XX:MaxRAMPercentage=70","-Duser.timezone=America/Bogota","-jar","app.war"]