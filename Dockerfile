FROM tomcat:10.1-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/*
COPY target/calculator.war /usr/local/tomcat/webapps/calculator.war

EXPOSE 8080
