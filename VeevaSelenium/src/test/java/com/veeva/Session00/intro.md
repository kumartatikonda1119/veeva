---

## 🛠️ Session 1: Environment Setup

### 📌 Key Concepts
* **JDK vs. JRE vs. JVM:**
  * **JVM (Java Virtual Machine):** Executes compiled Java bytecode.
  * **JRE (Java Runtime Environment):** JVM + core libraries required to *run* Java applications.
  * **JDK (Java Development Kit):** JRE + compilers (`javac`) and debuggers required to *write and compile* automation scripts.
* **Environment Variables:**
  * `JAVA_HOME`: Points build tools (Maven) and IDEs to the JDK installation root directory.
  * `Path`: Exposes `%JAVA_HOME%\bin` globally so `java` and `javac` commands run from any terminal path.
* **Selenium Manager (Selenium 4.6+):** Built-in driver management that automatically resolves, downloads, and caches matching browser drivers (`chromedriver`, `geckodriver`), eliminating manual `.exe` driver setup.

### 💻 Hands-On Verification Checklist
1. Install **Java LTS (JDK 17 or JDK 21)** from Oracle or Eclipse Adoptium.
2. Configure `JAVA_HOME` and add `%JAVA_HOME%\bin` to system `Path`.
3. Verify in terminal:
   ```bash
   java -version
   javac -version
   ```
4. Install **IntelliJ IDEA Community Edition** or **Eclipse IDE for Java Developers**.

### 🏆 Industry Best Practices
* Standardize on **Java LTS versions (17 or 21)** for long-term stability and enterprise CI/CD compatibility.
* Avoid hardcoding local driver paths (`System.setProperty(...)`); rely on **Selenium Manager** in Selenium 4+.

---