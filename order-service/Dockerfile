FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /w
COPY pom.xml .
COPY order-service/pom.xml order-service/pom.xml
COPY discovery-server/pom.xml discovery-server/pom.xml
COPY inventory-service/pom.xml inventory-service/pom.xml
COPY order-service/pom.xml order-service/pom.xml
COPY order-service/src order-service/src
RUN mvn -q -pl order-service -am -DskipTests package
FROM eclipse-temurin:11-jre
COPY --from=build /w/order-service/target/order-service-1.0.0.jar /app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
