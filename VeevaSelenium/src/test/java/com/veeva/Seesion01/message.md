## 📦 Session 2: Maven Setup

### 📌 Key Concepts
* **Apache Maven:** A build automation and dependency management tool driven by `pom.xml` (**Project Object Model**).
* **Dependency Resolution Order:** When resolving libraries, Maven searches sequentially:
    1. **Local Repository** (`~/.m2/repository`)
    2. **Maven Central Repository** (online)
    3. **Remote/Enterprise Repository** (e.g., Nexus, JFrog Artifactory)
* **Standard Maven Directory Structure:**
  ```text
  SeleniumAutomationPractice/
  ├── src/
  │   ├── main/java/        # Framework utilities, Base classes, Page Objects
  │   └── test/java/        # Test scripts, assertions, test runners
  │   └── test/resources/   # Test data (JSON/Excel), config.properties
  ├── target/               # Compiled bytecode & reports (excluded from Git)
  └── pom.xml               # Project dependencies, plugins & compiler config
  ```

### 💻 Hands-On `pom.xml` Configuration
```xml
<project xmlns="http://apache.org"
         xmlns:xsi="http://w3.org"
         xsi:schemaLocation="http://apache.org http://apache.org">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.qa.automation</groupId>
    <artifactId>SeleniumAutomationPractice</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <selenium.version>4.27.0</selenium.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.seleniumhq.selenium</groupId>
            <artifactId>selenium-java</artifactId>
            <version>\${selenium.version}</version>
        </dependency>
    </dependencies>
</project>
```

### 🏆 Industry Best Practices
* **Centralize Dependency Versions:** Define versions inside `<properties>` (e.g., `${selenium.version}`) so upgrades are managed in one place.
* **Clean Version Control (`.gitignore`):** Always ignore `target/`, `.idea/`, `.settings/`, and `.classpath` so only source code and `pom.xml` are tracked in Git.
* **Force Dependency Refresh:** Use `mvn clean install -U` (or IDE Maven Reload) when updating library versions.