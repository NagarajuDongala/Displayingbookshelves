# Urban Ladder Test Automation Framework
 
A comprehensive automated testing framework for the Urban Ladder web application using Selenium WebDriver, TestNG, and Cucumber.
 
## Project Objectives
 
- Conduct end-to-end automated UI testing of the Urban Ladder website
- Facilitate cross-browser testing using Selenium Grid
- Implement data-driven testing for extensive input coverage
- Generate structured logs and reports for better traceability
- Capture failure evidence using automated screenshots
- Provide a reusable and scalable testing architecture
 
## Tech Stack
 
- Java 21
- Selenium WebDriver
- TestNG & Cucumber
- Maven
- Log4j2
- Allure Reports
- Apache POI
- Selenium Grid
 
## Project Structure
 
```
Displayingbookshelves
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com.displaybookshelves/
    │   │       ├── base/                     # Base setup classes (BaseClass, MainApp)
    │   │       ├── pages/                    # Page Object Model classes
    │   │       └── utils/                    # Utility classes (Excel, Screenshot, ConfigReader)
    │   └── resources/
    │       └── log4j2.xml                    # Logging configuration
    └── test/
        ├── java/
        │   └── com.displaybookshelves/
        │       ├── hooks/                    # Cucumber hooks (@Before, @After)
        │       ├── runners/                  # Test runners (Cucumber/TestNG)
        │       └── stepdefinitions/          # Step definitions for feature files
        └── resources/
            ├── config/                       # Configuration files
            ├── features/                     # Gherkin feature files
            │   ├── TC_01_login.feature
            │   ├── TC_02_HomepageTitle.feature
            │   ├── TC_03_socialMedia.feature
            │   ├── TC_04_findstore.feature
            │   ├── TC_05_bookShelves.feature
            │   ├── TC_06_studyChair.feature
            │   ├── TC_07_beingAtHome.feature
            │   ├── TC_08_wishlist.feature
            │   ├── TC_09_shippingAddress.feature
            │   └── TC_10_helpPage.feature
            ├── allure.properties            # Allure report configuration
            └── testdata/                    # Test data files
├── allure-results/                          # Allure test results
├── pom.xml                                  # Maven configuration
└── testng.xml                               #TestNG configurations
```
## Prerequisites
 
- Java JDK 21
- Maven 3.6+
- Chrome/Edge browser
- Allure Command Line
- Selenium Grid (optional)
 
## Quick Start
 
1. Clone the repository
2. Install dependencies:
```bash
mvn clean install
```
 
3. Run tests:
```bash
mvn test
```
 
4. Generate Allure report:
```bash
allure serve target/allure-results
```
 
## Key Features
 
- Page Object Model with PageFactory
- Cross-browser testing (Chrome/Edge)
- BDD support with Cucumber
- Data-driven testing (Excel/XML/Properties)
- Automatic retry for failed tests
- Comprehensive logging
- Failure screenshots
- Parallel execution with Selenium Grid
- Detailed Allure reporting
 
## Framework Features
 
### Page Object Model (POM)
The framework uses the Page Object Model with PageFactory to ensure separation of concerns and improve reusability and readability.
 
### Cross-Browser Testing
Browser support is parameterized via TestNG. The framework supports execution on both Chrome and Edge.
 
### Cucumber Integration
Supports BDD-style test development using Gherkin feature files and step definitions.
 
### Data-Driven Testing
Supports dynamic input through external data sources:
- Excel files using Apache POI
- XML files for structured data
- `.properties` files for configuration
 
### Retry Mechanism
Includes a custom implementation of TestNG's `IRetryAnalyzer` to rerun failed tests and handle flaky test cases.
 
## Test Execution
 
### Regular Run
```bash
mvn test
```
 
### Specific Suite
```bash
mvn test -DsuiteXmlFile=testng.xml
```
 
### Grid Execution
```bash
./gridRun.bat
```
 
## Output Locations
 
- Logs: `logs/automation.log`
- Screenshots: `screenshots/`
- Reports: `target/allure-results/`
- Test Results: `target/test-output/`
 
## Contributing
 
Feel free to submit issues and enhancement requests.
 
## License
 
For educational and non-commercial use only.
 