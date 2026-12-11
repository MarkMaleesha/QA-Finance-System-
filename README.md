# Youth Club Management App — Selenium Test Automation

Selenium WebDriver (Java) automation scripts for a youth club management web application. The scripts log in and run core user flows end to end: Income, Expenses, Members & Payments, and module navigation.

> **Application under test:** https://sjycpamunugama.lovable.app

---

## Tech Stack

| Area | Details |
|---|---|
| Language | Java |
| Automation | Selenium WebDriver 4.46.0 (`selenium-java`) |
| Build tool | Maven |
| Browser | Google Chrome (ChromeDriver) |
| IDE | Eclipse (with Maven Integration) |
| Locators | ID, XPath |

---

## Project Structure

```
Redbus/
├── pom.xml
└── src/main/java/com/maleeshatest/
    ├── LunchURL.java     # Login + navigation across all modules
    ├── Income.java       # Add an income record
    ├── Expencess.java    # Add an expense record
    └── Members.java      # Add a new member
```

Maven coordinates: `QAJAVA : Redbus : 0.0.1-SNAPSHOT`

---

## Test Scenarios

| Script | Scenario | Steps |
|---|---|---|
| `LunchURL` | Login and navigation smoke test | Open app → log in → open Income, Expenses, Members & Payments, Collections, Reports, AI Assistant, and Users in turn |
| `Income` | Add income record | Log in → Income → Add → enter amount, select category, add description → Save |
| `Expencess` | Add expense record | Log in → Expenses → Add → enter amount, select category, add description → Save |
| `Members` | Add new member | Log in → Members & Payments → Add Member → enter name, phone, email → Save |

---

## Prerequisites

- JDK installed (the project was built with a recent JDK; JDK 17 or later is recommended)
- Apache Maven
- Google Chrome (latest). Selenium 4 manages ChromeDriver automatically through Selenium Manager.
- Eclipse or any Java IDE (optional)

---

## Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/MarkMaleesha/<your-repo-name>.git
   cd <your-repo-name>
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Add your test credentials**
   The scripts log in with an email and password. Replace the placeholder values in each script with your own test account:
   ```java
   driver.findElement(By.id("email")).sendKeys("<your-test-email>");
   driver.findElement(By.id("password")).sendKeys("<your-test-password>");
   ```
   > Never commit real credentials to a public repository. Use a dedicated test account.

4. **Run a script**
   - In Eclipse: right-click a class (for example `Income.java`) → **Run As → Java Application**
   - Or compile and run from the command line:
     ```bash
     mvn compile
     mvn exec:java -Dexec.mainClass="com.maleeshatest.Income"
     ```
     (`exec:java` needs the `exec-maven-plugin`, which is not in the current `pom.xml`. Running from the IDE is the simplest option.)

---

## Current Limitations

These scripts are a first automation pass and have known gaps:

- Fixed waits (`Thread.sleep`) are used instead of explicit waits
- No assertions, so the scripts do not yet pass or fail based on results
- Credentials and test data are hard-coded in each script
- Some XPaths are long and tied to CSS class names, which makes them fragile
- Login code is duplicated across all four scripts

---

## Planned Improvements

- [ ] Add TestNG and convert the scripts into proper test cases with assertions
- [ ] Introduce the Page Object Model (login, income, expenses, and members pages)
- [ ] Replace `Thread.sleep` with `WebDriverWait` and `ExpectedConditions`
- [ ] Move credentials and URLs into a config file or environment variables
- [ ] Use shorter, more stable locators
- [ ] Add reporting (for example Extent Reports) and screenshots on failure
- [ ] Add negative tests (invalid login, empty required fields, boundary amounts)

---

## Author

**Maleesha Nanayakkara**
Associate QA Engineer | ISTQB Certified Tester (CTFL)

- GitHub: [github.com/MarkMaleesha](https://github.com/MarkMaleesha)
- LinkedIn: [linkedin.com/in/maleesha-nanayakkara-772062317](https://www.linkedin.com/in/maleesha-nanayakkara-772062317)
- Email: nanayakkaramaleesha80@gmail.com
