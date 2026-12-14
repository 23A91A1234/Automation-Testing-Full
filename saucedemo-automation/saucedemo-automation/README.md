# SauceDemo Automation Framework

Selenium WebDriver + TestNG + Page Object Model + Maven for https://www.saucedemo.com/

## Run
```
mvn clean test
mvn clean test -Dbrowser=firefox
mvn clean test -Dheadless=true
mvn clean test -Dgroups=smoke
```
Reports: `reports/ExtentReport.html` | Failure screenshots: `screenshots/`

## Requirements
Java 17+, Maven 3.8+, Chrome/Firefox/Edge (drivers are downloaded automatically by Selenium Manager).
