FROM markhobson/maven-chrome:latest

WORKDIR /tests

COPY pom.xml .
RUN mvn dependency:resolve

COPY src ./src

CMD ["mvn", "test"]