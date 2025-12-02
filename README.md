## Employee directory organization

This is an application for managing employees of a company. Employees belong to organizations within the company.

As recognition, employees can receive Dundie Awards.

* A `Dundie Award` is in reference to the TV show [The Office](https://en.wikipedia.org/wiki/The_Dundies) in which the main character hands out awards to his colleagues. For our purposes, it's a generic award.

## Instructions

In preparation for the upcoming call with NinjaOne, `clone` this repo and run it locally. If everything runs successfully, you will see the following page in your browser.

![success](success.png)

Become familiar with the application and it's characteristics. Use your favorite HTTP Client (like [Postman](https://www.postman.com/)) to exercise the endpoints and step through the code to help you get to know the application. 

In the call, we will introduce new code to the application, and you will comment on issues with the endpoint. Please be ready to share your screen in the call with us with the application ready to run. 

**Bonus:** Spot any issues or potential improvements you notice in the application while you're familiarizing yourself and make note of them for our call. We would love to see your input in how to make this application better.

## How to run it

### SDK Man
```bash
sdk current java
#Using java version 11.0.23-amzn
sdk list java
sdk list java | grep 17
sdk install java 17.0.17-amzn
sdk use java 17.0.17-amzn
```

### Gradle
```bash
./gradlew clean build
./gradlew bootRun
```

### Utils
- http://localhost:3000/
- http://localhost:3000/employees
- http://localhost:3000/h2-console
- http://localhost:3000/swagger-ui/index.html


### Fetch to original project
```bash
git remote add upstream https://github.com/ninjaone/dundie-awards.git
git fetch upstream
git checkout main
git merge upstream/main
```