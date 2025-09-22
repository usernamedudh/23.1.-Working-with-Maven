 📦 Maven Java Project Template

![Java CI](https://img.shields.io/github/workflow/status/usernamedudh/23.1.-Working-with-Maven/Java%20CI?logo=github\&label=Build)

## 🧠 Description

This is a Java project template using Apache Maven as the build system. The project includes:

 A parent POM configured for multi-module Maven projects.
 A `password-generator` module for generating passwords.
 A `password-app` module that uses the `password-generator`.
 Unit tests using JUnit 4.

## 🚀 Quick Start

1. Clone the repository:

   ```bash
   git clone https://github.com/usernamedudh/23.1.-Working-with-Maven.git
   cd 23.1.-Working-with-Maven
   ```

2. Build the project with Maven:

   ```bash
   mvn clean install
   ```

3. Run the application:

   ```bash
   mvn exec:java -Dexec.mainClass="com.example.App"
   ```

## 🔧 Project Structure

```
├── pom.xml                  # Parent POM
├── password-generator/      # Password generator module
│   ├── pom.xml              # Module POM
│   └── src/                 # Source code
├── password-app/            # Application module
│   ├── pom.xml              # Module POM
│   └── src/                 # Source code
└── README.md                # This file
```

## 🧪 Testing

To run the tests:

```bash
mvn test
```

## 📄 License

This project is licensed under the Apache License 2.0. See the [LICENSE](LICENSE) file for details.

---

### Additional Recommendations

Consider JUnit 5: Updating tests to JUnit 5 is recommended, as JUnit 4 is legacy.
Update dependencies: Ensure the dependencies in the POM files are up-to-date.
Documentation: Add usage examples and module functionality descriptions to improve clarity.

