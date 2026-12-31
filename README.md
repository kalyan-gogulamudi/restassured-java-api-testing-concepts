# Rest Assured Java API Testing Concepts

A Maven-based TestNG project demonstrating common REST API testing concepts with Java and Rest Assured.

The examples use public test APIs such as ReqRes, Postman Echo, httpbin, Google, and GoRest. Some GoRest tests require a personal API token.

## Features

- HTTP methods: GET, POST, PUT, PATCH, and DELETE
- Request paths and query parameters
- Request bodies using `HashMap`, `org.json`, POJOs, and JSON files
- Response parsing for JSON and XML
- JSON and XML schema validation
- Basic, digest, preemptive basic, bearer, OAuth, and API-key authentication examples
- Cookies and headers
- Request and response logging
- Single and multiple file uploads
- File downloads
- Random test data generation with Java Faker
- Test dependencies and end-to-end GoRest create/read/update/delete chaining
- Serialization and deserialization examples

## Technology Stack

| Technology | Version |
|---|---|
| Java | 18 |
| Maven | 3.x |
| Rest Assured | 7.0.1 |
| TestNG | 7.11.0 |
| JSON | 20260814 |
| Java Faker | 1.0.2 |

## Prerequisites

- JDK 18 or later
- Apache Maven 3.x
- Internet access for the public APIs used by the tests
- An IDE such as IntelliJ IDEA or Eclipse with TestNG support
- A GoRest API token only for the GoRest create/read/update/delete suite

Verify the local tools:

```bash
java -version
mvn -version
```

## Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/kalyan-gogulamudi/restassured-java-api-testing-concepts.git
   cd restassured-java-api-testing-concepts
   ```

2. Configure the GoRest token if needed:

   ```bash
   copy .env.example .env
   ```

   Add the real token to `.env`:

   ```dotenv
   GOREST_API_TOKEN=your_gorest_api_token
   ```

   Alternatively, set an environment variable or Maven/JVM property:

   **Windows PowerShell**

   ```powershell
   $env:GOREST_API_TOKEN="your_gorest_api_token"
   ```

   **Windows Command Prompt**

   ```cmd
   set GOREST_API_TOKEN=your_gorest_api_token
   ```

   **Linux/macOS**

   ```bash
   export GOREST_API_TOKEN="your_gorest_api_token"
   ```

   **Maven system property**

   ```bash
   mvn test -Dgorest.api.token=your_gorest_api_token
   ```

   `.env` is local-only and is excluded by `.gitignore`.

3. Restore dependencies and run the tests:

   ```bash
   mvn test
   ```

## Running Tests

Run all discovered TestNG tests:

```bash
mvn test
```

Run one test class:

```bash
mvn test -Dtest=Authentications
mvn test -Dtest=HTTPRequests
mvn test -Dtest=FileUploadAndDownload
mvn test -Dtest=JsonSchemaValidation
mvn test -Dtest=ParsingJsonResponseData
```

Run multiple test classes:

```bash
mvn test -Dtest=HTTPRequests,HeadersDemo,FileUploadAndDownload
```

Run the GoRest chaining suite:

```bash
mvn test -Dsurefire.suiteXmlFiles=src/test/java/Chaining/testing.xml
```

The suite runs create, get, update, and delete in sequence and shares the generated user ID through the TestNG suite context.

Run the suite from an IDE by opening `src/test/java/Chaining/testing.xml`, or `testing2.xml`, and selecting **Run**. TestNG must be available as a plugin or IDE integration.

## Project Structure

```text
.
|-- pom.xml                                      Maven configuration and dependencies
|-- .env.example                                Template for the GoRest token
|-- testdata/
|   |-- payload/create_request.json             External POST request payload
|   `-- schema/getSchema.json                   JSON schema for validation
|-- src/
|   |-- main/java/org/example/Main.java         Application entry point
|   `-- test/
|       |-- java/
|       |   |-- Authentications.java             Basic, digest, bearer, and OAuth examples
|       |   |-- CookiesDemo.java                 Cookie handling
|       |   |-- FakerGenerateDummyData.java      Java Faker examples
|       |   |-- FileUploadAndDownload.java       Multipart uploads and downloads
|       |   |-- HeadersDemo.java                 Request/response headers
|       |   |-- HTTPRequests.java                CRUD flow using ReqRes
|       |   |-- JsonSchemaValidation.java        JSON schema validation
|       |   |-- LoggingDemo.java                 Rest Assured logging
|       |   |-- ParsingJsonResponseData.java      JSON extraction and assertions
|       |   |-- ParsingXMLResponse.java          XML response parsing
|       |   |-- PathAndQueryParams.java          Path/query parameter usage
|       |   |-- SerializationAndDeSeriialization.java
|       |   |-- xmlSchemaValidation.java         XML schema validation
|       |   |-- POST/
|       |   |   |-- Pojo_PostRequest.java        POST request POJO
|       |   |   `-- waysToCreatePostRequestBody.java
|       |   `-- Chaining/
|       |       |-- CreateUser.java
|       |       |-- GetUser.java
|       |       |-- UpdateUser.java
|       |       |-- DeleteUser.java
|       |       |-- testing.xml
|       |       `-- testing2.xml
|       `-- resources/xmlSchema.xsd              XML schema for validation
`-- target/surefire-reports/                     Maven-generated test reports
```

## Test Coverage

| Area | Example |
|---|---|
| CRUD operations | `HTTPRequests`, GoRest chaining classes |
| POST payload formats | `POST/waysToCreatePostRequestBody`, `POST/Pojo_PostRequest` |
| JSON parsing | `ParsingJsonResponseData` |
| XML parsing | `ParsingXMLResponse` |
| JSON schema | `JsonSchemaValidation` |
| XML schema | `xmlSchemaValidation` |
| Authentication | `Authentications` |
| Headers/cookies | `HeadersDemo`, `CookiesDemo` |
| File operations | `FileUploadAndDownload` |
| Logging | `LoggingDemo` |
| Serialization | `SerializationAndDeSeriialization` |
| Dynamic data | `FakerGenerateDummyData` |
| Path/query parameters | `PathAndQueryParams` |

## Test Reports

Maven generates reports in `target/surefire-reports/`.

- Text summaries: `target/surefire-reports/*.txt`
- XML reports: `target/surefire-reports/TEST-*.xml`
- HTML report: `target/surefire-reports/index.html`
- TestNG HTML report: `target/surefire-reports/Surefire suite/Surefire test.html`

Open the HTML report with a browser after a test run.

## Public API Requirements

These tests depend on external APIs and may fail if an API changes or is unavailable.

| API | Usage |
|---|---|
| ReqRes | CRUD, JSON parsing, POST bodies, JSON schema |
| Postman Echo | Basic and digest authentication |
| httpbin | File upload and download |
| GoRest | Create/get/update/delete chaining |
| Google | Cookie and header/logging examples |

GoRest chaining tests skip when no token is configured. Add the token through `.env`, `GOREST_API_TOKEN`, or `-Dgorest.api.token`.

## Troubleshooting

**GoRest tests are skipped**

Set `GOREST_API_TOKEN`, create `.env` from `.env.example`, or pass `-Dgorest.api.token`.

**A request fails with status 401 or 403**

Confirm that the GoRest token is valid and that the request includes `Authorization: Bearer <token>`.

**A public API test fails unexpectedly**

The API may be unavailable or may have changed response values, schema, or authentication behavior. Re-run a single class to isolate the failure.

**External file is not found**

Run Maven or TestNG from the repository root so relative paths such as `testdata/schema/getSchema.json` and `testdata/payload/create_request.json` resolve correctly.

**TestNG suite ID is missing**

The suite XML must run `CreateUser` first. The create test stores `user_id` in the suite context and later classes retrieve it.

**Java compiler version mismatch**

Install JDK 18 and ensure `JAVA_HOME` and `PATH` point to the JDK rather than only a JRE.
