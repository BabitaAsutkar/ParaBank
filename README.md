# 🏦 ParaBank — Selenium Test Automation Framework

> **POM-based Test Automation Suite with Data-Driven Testing** for [ParaBank](https://parabank.parasoft.com/parabank/index.htm) — a realistic online banking demo application by Parasoft. This framework validates **end-to-end banking workflows**, **positive & negative scenarios**, **cross-browser compatibility**, and supports **Selenium Grid (Docker)** execution.

---

## 📑 Table of Contents

- [Project Overview](#project-overview)
- [Technology Stack](#technology-stack)
- [Project Architecture](#project-architecture)
- [Test Inventory](#test-inventory)
- [Prerequisites](#prerequisites)
- [Setup & Installation](#setup--installation)
- [Configuration](#configuration)
- [Test Execution](#test-execution)
- [Test Suites (TestNG XML)](#test-suites-testng-xml)
- [Selenium Grid — Docker Setup](#selenium-grid--docker-setup)
- [Reporting](#reporting)
- [Logging](#logging)
- [Screenshots](#screenshots)
- [Folder Structure](#folder-structure)
- [Best Practices Followed](#best-practices-followed)
- [Known Limitations](#known-limitations)
- [Security Notice](#security-notice)
- [Recommended .gitignore](#recommended-gitignore)
- [Author](#author)

---

## Project Overview

ParaBank is a web-based banking application that provides functionalities such as user registration, login, account management, fund transfers, and loan requests. This framework automates the testing of those critical features using the **Page Object Model (POM)** design pattern combined with **Data-Driven Testing (DDT)** via Excel and TestNG DataProviders.

### Key Highlights

| Feature                    | Description                                                         |
|----------------------------|---------------------------------------------------------------------|
| **Design Pattern**         | Page Object Model (POM)                                             |
| **Test Framework**         | TestNG 7.11.0                                                       |
| **Data-Driven Testing**    | Apache POI (Excel) + TestNG `@DataProvider`                         |
| **Cross-Browser Support**  | Chrome, Edge, Firefox                                               |
| **Execution Modes**        | Local & Remote (Selenium Grid via Docker)                           |
| **Reporting**              | Extent Reports 5.x (Spark Reporter — Dark Theme)                   |
| **Logging**                | Log4j2 (Console + Rolling File appender)                            |
| **Failure Evidence**       | Auto-captured screenshots on test failure with timestamped filenames|
| **Test Grouping**          | Sanity, Regression, Master, DDT, Security — fully configurable      |

---

## Technology Stack

| Technology              | Version   | Purpose                                     |
|-------------------------|-----------|---------------------------------------------|
| **Java**                | 11        | Programming language                        |
| **Selenium WebDriver**  | 4.27.0    | Browser automation                          |
| **TestNG**              | 7.11.0    | Test framework, grouping, parameterisation  |
| **Maven**               | 3.x       | Build & dependency management               |
| **WebDriverManager**    | 5.5.3     | Automatic browser driver management         |
| **Apache POI**          | 5.5.1     | Excel-based test data handling              |
| **Extent Reports**      | 5.1.2     | HTML test reporting (Spark Reporter)        |
| **Log4j2**              | 2.23.1    | Structured logging                          |
| **Commons IO**          | 2.21.0    | File I/O utilities                          |
| **Commons Lang3**       | 3.20.0    | Random data generation for test data        |
| **Docker Compose**      | 3.8       | Selenium Grid containerised execution       |

---

## Project Architecture

```
┌──────────────────────────────────────────────────────────┐
│                    TestNG XML Suites                     │
│  (Master.xml | CrossBrowsertesting.xml | Grouping.xml)   │
└───────────────────────┬──────────────────────────────────┘
                        │
                        ▼
┌──────────────────────────────────────────────────────────┐
│                   Test Cases Layer                        │
│  Tc_001 to Tc_012 (Positive, Negative, E2E, Security)    │
└───────────────────────┬──────────────────────────────────┘
                        │  extends
                        ▼
┌──────────────────────────────────────────────────────────┐
│                   Base Class (testBase)                   │
│  - WebDriver setup (Local / Remote Grid)                 │
│  - Config.properties loader                              │
│  - Random data generators                                │
│  - Screenshot capture                                    │
│  - Browser teardown                                      │
└───────────────────────┬──────────────────────────────────┘
                        │  uses
                        ▼
┌────────────────────────┬─────────────────────────────────┐
│   Page Objects Layer   │       Utilities Layer            │
│  - HomePage            │  - ExcelUtility                  │
│  - AccountRegPage      │  - DataProviders                 │
│  - OpenNewAccountPage  │  - ExtentReportManager           │
│  - resetPasswordPage   │    (ITestListener)               │
│  - tranferFund         │                                  │
│  - basePage            │                                  │
│  - And more...         │                                  │
└────────────────────────┴─────────────────────────────────┘
```

---

## Test Inventory

| Sr No | TC ID   | Test Class                          | Test Method                                 | Type     | Description                                | Groups                             |
|:-----:|---------|-------------------------------------|---------------------------------------------|----------|--------------------------------------------|-------------------------------------|
| 1     | TC_001  | `Tc_001_AccountRegistration`        | `verify_AccountRegistration`                | Positive | Register new user with random data         | Regression, Master, Registration    |
| 2     | TC_002  | `Tc_002_Login`                      | `verify_login`                              | Positive | Login with valid credentials               | Regression, Sanity, Master          |
| 3     | TC_003  | `Tc_003_LoginDDT`                   | `verify_LoginDDT`                           | DDT      | Data-driven login from Excel               | Regression, DDT, Master             |
| 4     | TC_004  | `Tc_004_forgotPwdTest`              | `verify_forgotPassword`                     | Positive | Forgot password — valid user lookup        | Sanity, Master, ForgotPassword      |
| 5     | TC_005a | `Tc_005_OpenNewAccountTest`         | `verify_NewAccount`                         | Positive | Open new Savings account                   | Regression, Master, OpenAccount     |
| 6     | TC_005b | `Tc_005_OpenNewAccountTest`         | `verify_NewCheckingAccount`                 | Positive | Open new Checking account                  | Regression, Master, OpenAccount     |
| 7     | TC_006  | `Tc_006_LogOut`                     | `Verify_LogOut`                             | Positive | Login then verify logout                   | Regression, Master, Sanity          |
| 8     | TC_007  | `Tc_007_EndtoEndFinicial`           | `verify_EndToEndFinicial`                   | E2E      | Register → Login → Open Acc → Transfer    | Regression, Master, EndToEnd        |
| 9     | TC_008a | `Tc_008_tranferFund`                | `Verify_tranferFund_TwoDifferentAccounts`   | Positive | Transfer $200 between two accounts         | Regression, Master, Transfer        |
| 10    | TC_008b | `Tc_008_tranferFund`                | `Verify_tranferFund_ZeroAmount`             | Negative | Attempt $0 transfer (should fail)          | Regression, Master, Transfer        |
| 11    | TC_009a | `Tc_009_RegistrationNegativeTest`   | `verify_Registration_EmptyForm`             | Negative | Submit empty registration form             | Regression, Master, Registration    |
| 12    | TC_009b | `Tc_009_RegistrationNegativeTest`   | `verify_Registration_DuplicateUsername`     | Negative | Register with existing username            | Regression, Master, Registration    |
| 13    | TC_009c | `Tc_009_RegistrationNegativeTest`   | `verify_Registration_PasswordMismatch`      | Negative | Mismatched password and confirm            | Regression, Master, Registration    |
| 14    | TC_010a | `Tc_010_LoginNegativeTest`          | `verify_Login_EmptyCredentials`             | Negative | Login with both fields empty               | Regression, Master, Sanity          |
| 15    | TC_010b | `Tc_010_LoginNegativeTest`          | `verify_Login_EmptyPassword`                | Negative | Valid username, empty password              | Regression, Master, Sanity          |
| 16    | TC_010c | `Tc_010_LoginNegativeTest`          | `verify_Login_EmptyUsername`                | Negative | Empty username, valid password              | Regression, Master, Sanity          |
| 17    | TC_010d | `Tc_010_LoginNegativeTest`          | `verify_Login_BackButtonAfterLogout`        | Security | Press Back button after logout             | Regression, Master, Security        |
| 18    | TC_010e | `Tc_010_LoginNegativeTest`          | `verify_Login_WrongPassword`                | Negative | Login with incorrect password              | Regression, Master                  |
| 19    | TC_011a | `Tc_011_ForgotPasswordNegativeTest` | `verify_ForgotPassword_EmptyForm`           | Negative | Submit empty forgot password form          | Regression, Master, ForgotPassword  |
| 20    | TC_011b | `Tc_011_ForgotPasswordNegativeTest` | `verify_ForgotPassword_NonExistentUser`     | Negative | Forgot password with fake user data        | Regression, Master, ForgotPassword  |
| 21    | TC_011c | `Tc_011_ForgotPasswordNegativeTest` | `verify_ForgotPassword_ValidUser_HasResult` | Positive | Valid user forgot password shows result     | Sanity, Master, ForgotPassword      |
| 22    | TC_012a | `Tc_012_AccountsOverviewTest`       | `verify_AccountsOverview_PageLoad`          | Positive | Accounts Overview page and table visible   | Regression, Master, AccountServices |
| 23    | TC_012b | `Tc_012_AccountsOverviewTest`       | `verify_FindTransactions_PageLoad`          | Positive | Find Transactions page loads               | Regression, Master, AccountServices |
| 24    | TC_012c | `Tc_012_AccountsOverviewTest`       | `verify_RequestLoan_PageLoad`               | Positive | Request Loan form loads                    | Regression, Master, AccountServices |
| 25    | TC_012d | `Tc_012_AccountsOverviewTest`       | `verify_UpdateContactInfo_PageLoad`         | Positive | Update Contact Info pre-populated           | Regression, Master, AccountServices |

> **Total: 12 test classes | 25 test methods | Covering: Positive, Negative, DDT, E2E, and Security scenarios.**


---

## Prerequisites

| Requirement      | Minimum Version |
|------------------|-----------------|
| **Java JDK**     | 11 or higher    |
| **Maven**        | 3.6+            |
| **Browser**      | Chrome / Edge / Firefox (latest stable) |
| **Docker** *(optional)* | 20.10+ (for Selenium Grid execution) |

Ensure `JAVA_HOME` and `MAVEN_HOME` are set in your system PATH.

---

## Setup & Installation

1. **Clone the repository**
   ```bash
   git clone <your-repository-url>
   cd ParaBank
   ```
   > ⚠️ Replace `<your-repository-url>` with the actual Git remote URL of this project.

2. **Configure credentials**
   
   Copy and update the config file with your own ParaBank credentials (see [Security Notice](#security-notice)):
   ```bash
   # Edit src/test/resources/config.properties
   # Set username and password to a valid pre-registered ParaBank account
   ```

3. **Install dependencies**
   ```bash
   mvn clean install -DskipTests
   ```

4. **Verify setup**
   ```bash
   mvn test -Dtest=Tc_001_AccountRegistration
   ```

---

## Configuration

All runtime configuration is managed via:

📄 **`src/test/resources/config.properties`**

| Property          | Description                                      | Example                                                |
|-------------------|--------------------------------------------------|--------------------------------------------------------|
| `execution_env`   | Execution mode — `local` or `remote`             | `local`                                                |
| `hubURL`          | Selenium Grid hub URL (used when `remote`)       | `http://localhost:4444/wd/hub`                         |
| `appURL`          | Application Under Test URL                       | `https://parabank.parasoft.com/parabank/index.htm`     |
| `username`        | Pre-registered username for login tests          | `YourUsername`                                         |
| `password`        | Password for the above user                      | `YourPassword`                                         |

> ⚠️ **Note:** Ensure `username` and `password` refer to a valid, pre-registered account on ParaBank before running login-dependent tests. ParaBank periodically resets its database, so previously registered users may become invalid.

---

## Test Execution

### Run All Tests (Master Suite)
```bash
mvn test
```
This executes the `Master.xml` suite (configured in `pom.xml` via `maven-surefire-plugin`).

### Run a Specific Test Class
```bash
mvn test -Dtest=Tc_005_OpenNewAccountTest
```

### Run a Specific TestNG Suite
```bash
mvn test -DsuiteXmlFile=CrossBrowsertesting.xml
```

### Run Tests by Group
```bash
mvn test -DsuiteXmlFile=Grouping.xml
```

### Pass Browser & OS Parameters
Parameters are defined in TestNG XML suites. Defaults are `chrome` and `Windows` if not provided.

---

## Test Suites (TestNG XML)

| Suite File                  | Description                                                    |
|-----------------------------|----------------------------------------------------------------|
| `Master.xml`                | Primary suite — runs core test classes on Chrome/Windows        |
| `CrossBrowsertesting.xml`   | Parallel cross-browser execution on Chrome and Edge            |
| `Grouping.xml`              | Group-based execution (Sanity / Regression / Master)           |
| `gridA_Docker.xml`          | Selenium Grid execution on Linux (Chrome + Firefox via Docker) |

All suites use the `ExtentReportManager` listener for automatic HTML report generation.

---

## Selenium Grid — Docker Setup

### Start the Grid
```bash
docker-compose -f Docker-compose.yaml up -d
```

This spins up:
- **Selenium Hub** (ports 4442, 4443, 4444)
- **Chrome Node** (1 session)
- **Firefox Node** (1 session)

### Verify Grid is Running
Open: [http://localhost:4444/ui](http://localhost:4444/ui)

### Run Tests on the Grid
1. Set `execution_env=remote` in `config.properties`
2. Update `hubURL` to point to your grid hub
3. Execute:
   ```bash
   mvn test -DsuiteXmlFile=gridA_Docker.xml
   ```

### Stop the Grid
```bash
docker-compose -f Docker-compose.yaml down
```

---

## Reporting

### Extent Reports (HTML)

Reports are auto-generated on every test run in the `reports/` directory with timestamped filenames:

```
reports/Test-Report-2026.08.23.15.46.00.html
```

**Report Features:**
- 🌑 Dark-themed Spark Reporter
- Test pass/fail/skip status with categorisation by TestNG groups
- Failure screenshots embedded directly in the report
- System info panel (OS, browser, environment, user)
- Auto-opens in default browser after suite completion

### TestNG Default Reports
Available at:
```
test-output/index.html
```

---

## Logging

Logging is powered by **Log4j2** (`src/test/resources/log4j2.xml`).

- **Console output** — Real-time test progress
- **Rolling file logs** — Persisted in the `logs/` directory

Each test method logs its start, key actions, assertions, and finish for full traceability.

---

## Screenshots

On test **failure**, a screenshot is automatically captured and saved to:

```
screenshots/<TestMethodName>_<yyyyMMddHHmmss>.png
```

Screenshots are linked in the Extent Report using relative paths so they render correctly when the HTML is opened.

---

## Folder Structure

```
ParaBank/
├── pom.xml                          # Maven build & dependency configuration
├── Master.xml                       # Primary TestNG suite
├── CrossBrowsertesting.xml          # Cross-browser parallel suite
├── Grouping.xml                     # Group-based suite
├── gridA_Docker.xml                 # Selenium Grid (Docker) suite
├── Docker-compose.yaml              # Docker Compose for Selenium Grid
├── run.bat                          # Windows batch runner (see Known Limitations)
│
├── src/
│   └── test/
│       ├── java/
│       │   ├── testBase/
│       │   │   └── baseClass.java              # WebDriver setup, teardown, utilities
│       │   │
│       │   ├── pageObjects/
│       │   │   ├── basePage.java                # Base page abstraction
│       │   │   ├── HomePage.java                # Login form, register, forgot password
│       │   │   ├── AccountRegistrationPage.java # Registration form fields & submit
│       │   │   ├── AccountCreatedMyAccount.java # My Account page (post-login)
│       │   │   ├── OpenNewAccountPage.java      # Open new account workflow
│       │   │   ├── newAccountcreatemsgPage.java # Account creation confirmation
│       │   │   ├── tranferFund.java             # Transfer funds form
│       │   │   ├── tranferCompletedPage.java    # Transfer confirmation
│       │   │   └── resetPasswordPage.java       # Forgot/reset password form
│       │   │
│       │   ├── testCases/
│       │   │   ├── Tc_001_AccountRegistration.java
│       │   │   ├── Tc_002_Login.java
│       │   │   ├── Tc_003_LoginDDT.java
│       │   │   ├── Tc_004_forgotPwdTest.java
│       │   │   ├── Tc_005_OpenNewAccountTest.java
│       │   │   ├── Tc_006_LogOut.java
│       │   │   ├── Tc_007_EndtoEndFinicial.java
│       │   │   ├── Tc_008_tranferFund.java
│       │   │   ├── Tc_009_RegistrationNegativeTest.java
│       │   │   ├── Tc_010_LoginNegativeTest.java
│       │   │   ├── Tc_011_ForgotPasswordNegativeTest.java
│       │   │   └── Tc_012_AccountsOverviewTest.java
│       │   │
│       │   └── utilities/
│       │       ├── ExcelUtility.java            # Read/write Excel files (Apache POI)
│       │       ├── DataProviders.java           # TestNG @DataProvider methods
│       │       └── ExtentReportManager.java     # ITestListener for Extent Reports
│       │
│       └── resources/
│           ├── config.properties                # Runtime configuration
│           ├── log4j2.xml                       # Log4j2 configuration
│           └── log4j2.xsd                       # Log4j2 schema
│
├── testData/
│   └── testData_parabank.xlsx                   # Excel test data for DDT tests
│
├── reports/                                     # Generated Extent HTML reports
├── screenshots/                                 # Failure screenshots
├── logs/                                        # Log4j2 rolling log files
└── test-output/                                 # TestNG default reports
```

---

## Best Practices Followed

| Practice                              | Implementation                                                       |
|---------------------------------------|----------------------------------------------------------------------|
| ✅ **Page Object Model**              | All page interactions encapsulated in dedicated Page Object classes   |
| ✅ **Separation of Concerns**         | Test logic, page actions, utilities, and config clearly separated     |
| ✅ **Data-Driven Testing**            | Excel-based data via Apache POI + TestNG `@DataProvider`             |
| ✅ **Externalised Configuration**     | `config.properties` for URLs, credentials, and execution mode        |
| ✅ **Test Grouping**                  | Sanity / Regression / Master / DDT / Security groups                 |
| ✅ **Cross-Browser Support**          | Chrome, Edge, Firefox via parameterised TestNG suites                |
| ✅ **Negative Testing**               | Dedicated negative test classes for Registration, Login, Forgot Pwd  |
| ✅ **Security Testing**               | Back-button-after-logout session validation test                     |
| ✅ **End-to-End Testing**             | Full workflow coverage (Register → Login → Open Account → Transfer)  |
| ✅ **Rich Reporting**                 | Extent Spark Reports with embedded failure screenshots               |
| ✅ **Structured Logging**             | Log4j2 with console + file appenders                                 |
| ✅ **Random Test Data**               | `RandomStringUtils` for unique test data in every run                |
| ✅ **Docker/Grid Support**            | Docker Compose + Grid XML suite for distributed execution            |

---

## Known Limitations

> These are known issues and areas for future improvement.

### 1. ParaBank Resets Its Database Periodically

- **Impact:** Pre-registered users (e.g. `username` in `config.properties`) may become invalid between runs, causing login-dependent tests to fail.
- **Fix:** Run `Tc_001_AccountRegistration` first to create a fresh user, then update `config.properties` with the new credentials.

### 2. `WebDriver` Is Declared `static` in `baseClass`

- **Impact:** Tests sharing the same `static` driver instance cannot run in true parallel at the class level. Parallel execution at the `tests` level (separate JVM threads per `<test>` in TestNG XML) works, but parallel at the `methods` level will cause race conditions.
- **Fix:** Refactor to use `ThreadLocal<WebDriver>` for thread-safe parallel execution.

### 3. `run.bat` Contains a Hardcoded Local Path

- **Impact:** The batch script references `C:\Users\Shree\eclipse-workspace\Opencartv2` which will not work on any other machine.
- **Fix:** Update `run.bat` to use relative paths or remove the hardcoded path entirely — just `mvn test` is sufficient.

### 4. No Explicit Waits in Several Page Objects

- **Impact:** Framework relies heavily on the 10-second implicit wait set in `baseClass`. Pages that load dynamically or have AJAX calls may intermittently fail.
- **Fix:** Add `WebDriverWait` (explicit waits) in Page Object methods where elements are loaded asynchronously.

### 5. No CI/CD Pipeline Configuration

- **Impact:** There is no `Jenkinsfile`, GitHub Actions workflow (`.github/workflows/`), or GitLab CI config. Tests can only be triggered manually via Maven or the batch script.
- **Fix:** Add a `Jenkinsfile` or GitHub Actions YAML for automated pipeline execution.

### 6. Some Class/Method Names Contain Typos

- **Impact:** `tranferFund` (should be `transferFund`), `EndtoEndFinicial` (should be `EndToEndFinancial`), `ClickFirstName` (performs `sendKeys`, not a click). These don't affect functionality but reduce code readability.
- **Fix:** Refactor class and method names to follow clean naming conventions.

---

## Security Notice

⚠️ **Do NOT commit real credentials to version control.**

The `config.properties` file contains `username` and `password` fields. Before pushing to any remote repository:

1. **Replace real credentials** with placeholder values:
   ```properties
   username=YOUR_USERNAME
   password=YOUR_PASSWORD
   ```

2. **Use environment variables** as an alternative (requires code changes in `baseClass.java`):
   ```java
   String username = System.getenv("PARABANK_USERNAME");
   String password = System.getenv("PARABANK_PASSWORD");
   ```

3. **Add `config.properties` to `.gitignore`** and provide a `config.properties.example` template instead.

> ParaBank is a public demo application, so the risk is low — but following secure credential management practices is essential for building professional habits that transfer to real-world projects.

---

## Recommended .gitignore

If you don't already have a `.gitignore` file, create one at the project root with the following entries to prevent committing generated/temporary files:

```gitignore
# Build output
target/

# IDE files
.classpath
.project
.settings/
*.iml
.idea/

# Generated reports & logs
reports/
test-output/
logs/

# Failure screenshots
screenshots/

# Sensitive configuration (commit config.properties.example instead)
# src/test/resources/config.properties

# OS files
Thumbs.db
.DS_Store
```

---

## Author

**Babita Asutkar**

- 🔗 GitHub: [BabitaAsutkar](https://github.com/BabitaAsutkar)

---

> _This framework is built for learning and demonstration purposes using [ParaBank by Parasoft](https://parabank.parasoft.com/parabank/index.htm) — a publicly available online banking demo._
