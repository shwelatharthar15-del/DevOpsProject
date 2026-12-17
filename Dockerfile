FROM eclipse-temurin:27
LABEL authors="eaint"
COPY ./target/classes/com /tmp/com
WORKDIR /tmp
ENTRYPOINT ["java", "com.test.Main"]