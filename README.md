# 🧪 Katalon Studio — QA Automation Portfolio

> **Automated Web Testing** | Page Object Model | Custom Reporting | PDF Report Generation

---

## 📌 Overview

This repository showcases a professional QA Automation portfolio built with **Katalon Studio**, demonstrating clean scripting practices, structured test architecture, and automated PDF reporting. The suite targets the [OrangeHRM Demo](https://opensource-demo.orangehrmlive.com/) as a real-world web application under test.

---

## 🏗️ Architecture & Design Pattern

This project implements a **Page Object Model (POM)** approach — separating element locators, action methods, and test logic into distinct layers for maintainability and scalability.

```
📦 Project Root
├── 📁 Keywords/
│   └── 📁 orangehrm/
│       ├── LoginPage.groovy        # Login page elements & actions
│       ├── MainPage.groovy         # Main page elements & actions
│       └── ...
├── 📁 Test Cases/
│   └── TC_OrangeHRM_001.groovy     # Sanity test: Login & Logout
├── 📁 Keywords/report/
│   ├── Helper.groovy               # Base class with screenshot utilities
│   └── ReportCLI.groovy            # CLI-based PDF report generator
└── 📁 Reports/
    └── TC_OrangeHRM_001_20260605_184405/   # Generated test report
```

---

## ✨ Scripting Style & Conventions

### 🔷 Page Object Class

Each page is encapsulated in its own Groovy class that extends `Helper`. Element locators are defined as **private getter methods** returning `TestObject`, and business actions are exposed as **public methods**.

```groovy
package orangehrm

public class LoginPage extends Helper {

    // =========================================================
    // ELEMENT LOCATORS / OBJECT REPOSITORY
    // =========================================================

    private TestObject getInput_Username() {
        return createTestObject("//input[@name='username']")
    }

    private TestObject getButton_Login() {
        return createTestObject("//button[text()=' Login ']")
    }

    // =========================================================
    // ACTION FUNCTIONS / WORKFLOWS
    // =========================================================

    public Login(String Username, String Password) {
        WebUI.waitForElementPresent(input_Username, 20)
        WebUI.setText(input_Username, Username)
        WebUI.setText(input_Password, Password)
        takeScreenshot("Input Field Login", STATUS.DONE, "Berhasil input semua field")
        WebUI.click(button_Login)

        def isLogin = WebUI.verifyElementVisible(element_Dashboard)
        if (isLogin) {
            takeScreenshot("Validasi Dashboard", STATUS.PASSED, "User berhasil login")
        } else {
            takeScreenshot("Validasi Dashboard", STATUS.FAILED, "Gagal login")
        }
    }
}
```

**Key principles applied:**
- ✅ XPath-based locators defined inline via `createTestObject()`
- ✅ Screenshot capture at every critical step with descriptive labels
- ✅ Status enums (`PASSED`, `FAILED`, `DONE`) for structured reporting
- ✅ Page classes extend `Helper` for shared utilities

---

### 🔷 Test Case Structure

Test cases are clean orchestration scripts — no element logic, just flow.

```groovy
ReportCLI report = new ReportCLI()
LoginPage loginPage = new LoginPage()

report.initReport("TC_OrangeHRM_001", "OrangeHRM Automation", "Sanity Test Report")

WebUI.openBrowser("")
WebUI.navigateToUrl("https://opensource-demo.orangehrmlive.com/")

report.addSection("Autentikasi & Login System")
loginPage.Login("Admin", "admin123")

report.addSection("Logout")
mainPage.Logout()

report.generatePDF()
WebUI.closeBrowser()
```

---

## 🧾 Custom Reporting System

One of the highlights of this portfolio is the **custom `ReportCLI` reporting engine** — a built-from-scratch PDF report generator that captures:

| Feature | Detail |
|---|---|
| 📄 Report Format | PDF with structured sections |
| 📸 Screenshots | Auto-embedded per test step |
| 🏷️ Status Labels | `PASSED` / `FAILED` / `DONE` |
| 📝 Step Descriptions | Human-readable annotations |
| 🕒 Timestamped Output | File named with execution datetime |

### 📂 Report Output

```
Reports/
└── TC_OrangeHRM_001_20260605_184405/
    └── TC_OrangeHRM_001_20260605_184405.pdf
```

> Report filename format: `{TestCaseID}_{YYYYMMDD}_{HHmmss}`

---

## 🧩 Test Suite Coverage

| Test Case ID | Title | Type | Status |
|---|---|---|---|
| `TC_OrangeHRM_001` | Login & Logout Flow | Sanity | ✅ Automated |

---

## 🛠️ Tech Stack

| Tool | Version | Purpose |
|---|---|---|
| **Katalon Studio** | 9.x+ | Test IDE & Execution Engine |
| **Groovy** | 3.x | Scripting Language |
| **Selenium WebDriver** | (bundled) | Web Browser Automation |
| **WebUI Keywords** | Built-in | Browser Interaction API |
| **Custom ReportCLI** | Internal | PDF Report Generation |

---

## 🚀 How to Run

1. **Clone or open** this project in Katalon Studio
2. Ensure browser driver is configured (Chrome recommended)
3. Navigate to **Test Cases** → `TC_OrangeHRM_001`
4. Click **Run** ▶️
5. Find the generated PDF report under `Reports/TC_OrangeHRM_001_{timestamp}/`

---

## 👤 About

This portfolio demonstrates QA automation skills including:
- Structured test design with Page Object Model
- Clean, readable Groovy scripting
- Custom utility development (reporting, screenshot helpers)
- End-to-end web test automation with Katalon Studio

---

*Built with Katalon Studio · Groovy · Selenium*
