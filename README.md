# SpringUMA — Medical Records System

![Java CI](https://github.com/Felisuco092/GitHubActions--IT--Practica/actions/workflows/main.yml/badge.svg)
![Branches](https://img.shields.io/badge/branches-80%25-brightgreen)
![Jacoco](https://img.shields.io/badge/coverage-85%25-brightgreen)

SpringUMA is a robust Spring Boot REST API designed to manage medical records, including doctors, patients, diagnostic images, and AI-generated reports. This project serves as a comprehensive example of CI/CD integration, automated testing, and clean code practices.

---

## 📖 Documentation & Guidelines

This project adheres to strict architectural and coding standards. Please refer to the following documents for detailed information:

- [**AGENTS.md**](./AGENTS.md): Detailed description of the system's logical components and their responsibilities.
- [**JAVA_CODING_GUIDELINES.md**](./JAVA_CODING_GUIDELINES.md): Standards for Java development, including the use of modern features (Java 21+).
- [**GIT_GUIDELINES.md**](./GIT_GUIDELINES.md): Rules for version control and commit message formatting (Conventional Commits).

---

## 🏗️ Domain Model

| Entity    | Description                                                             |
|-----------|-------------------------------------------------------------------------|
| `Medico`  | Medical doctor with specialized fields and registry tracking.           |
| `Paciente`| Patient information linked to a primary physician.                      |
| `Imagen`  | Diagnostic images (DICOM/PNG) with automated compression.               |
| `Informe` | AI-generated diagnostic predictions based on medical images.           |

**Relationships:** `Medico` (1) ↔ (N) `Paciente` (1) ↔ (N) `Imagen` (1) ↔ (N) `Informe`

---

## 📂 Project Structure

```text
src/
├── main/java/com/uma/example/springuma/
│   ├── controller/    # REST Endpoints
│   ├── model/         # JPA Entities, Services, and Repositories
│   └── utils/         # Technical helpers (Compression, etc.)
└── test/java/com/uma/example/springuma/
    └── integration/   # Integration tests (MockMvc, WebTestClient)
```

---

## 🛠️ Technical Stack

- **Backend:** Java 21, Spring Boot 3.2
- **Persistence:** Spring Data JPA, H2 (In-memory)
- **Observability:** Actuator, Micrometer (Prometheus)
- **API Documentation:** SpringDoc OpenAPI (Swagger UI)
- **Testing:** JUnit 5, Jacoco (Coverage)
- **CI/CD:** GitHub Actions

---

## 🚀 Getting Started

### Prerequisites
- JDK 21
- Maven 3.8+

### Running Locally
```bash
./mvnw spring-boot:run
```
- **API:** `http://localhost:8080`
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`

### Executing Tests
```bash
# Unit & Integration Tests
./mvnw verify
```

---

## 🧪 CI/CD Pipeline

Our GitHub Actions workflow automatically:
1. Compiles the project using JDK 21.
2. Executes the full test suite (Surefire & Failsafe).
3. Generates Jacoco coverage reports.
4. Publishes test results and artifacts.

