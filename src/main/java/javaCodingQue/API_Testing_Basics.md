# API Testing Basics – Interview Preparation

**Topics:** API Testing, HTTP Status Codes, PUT vs PATCH, Postman, REST Assured  
**Purpose:** QA Automation / SDET Interview Preparation

---

# 1. What is API Testing?

### English Explanation

API (Application Programming Interface) testing is the process of testing communication between two software applications.

We verify whether an API sends the correct response for a given request.

### Hindi Explanation

Jab ek application dusri application se data communicate karti hai, toh API ke through karti hai.

API testing mein hum check karte hain ki request bhejne par correct response aa raha hai ya nahi.

### Real-World Example: Banking Application

Suppose you log in to a banking application.

1. You enter your username and password.
2. The application sends a login API request.
3. The server validates your credentials.
4. The server returns a response.
5. The application displays the login result.

### API Communication Flow

```text
Mobile Banking Application
          |
          | HTTP Request
          v
    API / Backend Server
          |
          | HTTP Response
          v
Application Displays Result
```

---

# 2. HTTP Status Codes

HTTP status codes tell us whether an API request was successful or failed.

### Important HTTP Status Codes

| Status Code | Meaning | Explanation |
|---|---|---|
| 200 | OK | Request successful |
| 201 | Created | New resource created |
| 400 | Bad Request | Invalid request or data |
| 401 | Unauthorized | Authentication missing or invalid |
| 403 | Forbidden | No permission to access |
| 404 | Not Found | Requested resource does not exist |
| 500 | Internal Server Error | Unexpected server-side error |

## 2.1 Understand with Real Examples

### 200 – OK

You request your bank account balance.

**Request:**

```http
GET /api/account/balance
```

**Response:**

```json
{
  "accountNumber": "123456",
  "balance": 25000
}
```

The request was successful.

### 201 – Created

You successfully create a new beneficiary.

**Request:**

```http
POST /api/beneficiaries
```

The server creates the beneficiary and returns status code 201.

### 400 – Bad Request

You send an invalid mobile number or a missing mandatory field.

**Request Body:**

```json
{
  "mobileNumber": ""
}
```

The server rejects the invalid request.

### 401 – Unauthorized

You try to access an API without a valid authentication token.

**Example:** Login token is missing, expired or invalid.

### 403 – Forbidden

You have logged in successfully, but you don't have permission to access an admin API.

**Example:** A normal customer tries to access an admin-only API.

### 404 – Not Found

You request an account ID that does not exist.

### 500 – Internal Server Error

The server encounters an unexpected error while processing the request.

---

## 2.2 Difference Between 401 and 403

| 401 Unauthorized | 403 Forbidden |
|---|---|
| Authentication issue | Authorization issue |
| User is not properly authenticated | User lacks required permission |
| Example: Invalid token | Example: Customer accessing admin API |

**Remember:**

- Authentication = Who are you?
- Authorization = What are you allowed to access?

### Interview Answer

401 means the user has not provided valid authentication credentials, whereas 403 means the server understands the request but refuses access due to insufficient permissions.

---

# 3. Difference Between PUT and PATCH

Both PUT and PATCH are HTTP methods used to update existing resources.

| PUT | PATCH |
|---|---|
| Generally replaces the complete resource representation | Updates selected fields |
| Sends the complete updated object | Sends only fields to change |
| Idempotent | Not necessarily idempotent |
| Useful for full updates | Useful for partial updates |

## 3.1 Real-World Example

Suppose your customer profile is:

**Existing Customer Data:**

```json
{
  "name": "Shivam",
  "email": "shivam@gmail.com",
  "city": "Mumbai"
}
```

### PUT Request

You want to update the complete customer profile.

**Request:**

```http
PUT /api/customer/101
```

**Request Body:**

```json
{
  "name": "Shivam",
  "email": "new@gmail.com",
  "city": "Pune"
}
```

Here, you send the complete updated resource representation.

### PATCH Request

You only want to update the customer's city.

**Request:**

```http
PATCH /api/customer/101
```

**Request Body:**

```json
{
  "city": "Pune"
}
```

Only the city field is updated. Other fields remain unchanged.

### Interview Answer

PUT is generally used to replace a resource, whereas PATCH is used to partially update a resource.

**Important Note:** PUT is defined as an idempotent method. PATCH is not necessarily idempotent; it depends on the patch operation.

---

# 4. Postman Basics

Postman is a tool used to send API requests and validate API responses.

It is commonly used for manual API testing and API automation preparation.

## 4.1 Important Postman Components

| Component | Purpose |
|---|---|
| Method | GET, POST, PUT, PATCH, DELETE |
| URL | API endpoint |
| Headers | Additional request information |
| Authorization | Authentication token |
| Params | Query parameters |
| Body | Request payload |
| Response | Server response |
| Tests | Write JavaScript assertions |

## 4.2 Example: POST Login API

**Request Method:** POST

**Request URL:**

```http
POST https://example.com/api/login
```

**Body → raw → JSON:**

```json
{
  "username": "shivam",
  "password": "123456"
}
```

## 4.3 Postman Test Script

Open the Tests or Post-response section in Postman and add:

```javascript
// Verify status code
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

// Verify response time
pm.test("Response time is less than 2000ms", function () {
    pm.expect(pm.response.responseTime).to.be.below(2000);
});

// Verify response contains token
pm.test("Token should exist", function () {

    let response = pm.response.json();

    pm.expect(response).to.have.property("token");

});
```

### Explanation in Hindi

Postman mein hum API request bhejte hain aur response validate karte hain.

Tests tab use karte hain jab hume automatically verify karna ho ki:

1. Status code correct hai ya nahi.
2. Response time acceptable hai ya nahi.
3. Response body mein required fields available hain ya nahi.

---

# 5. REST Assured Basics

REST Assured is a Java library used for REST API automation testing.

It allows us to automate API requests and validate responses using Java.

## 5.1 Maven Dependency

Add the following dependency inside your `pom.xml` file:

```xml
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
    <version>5.5.0</version>
    <scope>test</scope>
</dependency>
```

## 5.2 Basic REST Assured Example

```java
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    public static void main(String[] args) {

        given()

        // Send GET request
        .when()
            .get("https://reqres.in/api/users/2")

        // Validate response
        .then()
            .statusCode(200)
            .body("data.id", equalTo(2));
    }
}
```

**Note:** This is a basic demonstration. Use an accessible API endpoint and configure any required authentication or API key before executing it.

## 5.3 Understand BDD Structure

REST Assured uses a BDD-style syntax.

| Keyword | Meaning |
|---|---|
| given() | Precondition: headers, authentication, request body |
| when() | Perform API action |
| then() | Validate response |

### Remember This Interview Formula

```text
GIVEN  -> Precondition
WHEN   -> Perform API Action
THEN   -> Validate Response
```

### Hindi Explanation

- `given()` – Request bhejne se pehle required setup karna.
- `when()` – API request execute karna.
- `then()` – API response validate karna.

---

# 6. Important Java Concepts for Coding Questions

Before solving Java coding problems, understand these basic methods and concepts.

| Concept | Meaning |
|---|---|
| String | Sequence of characters |
| charAt(i) | Returns character at index i |
| length() | Returns string length |
| HashMap | Stores key-value pairs |
| contains() | Checks whether an element exists |
| put() | Inserts or updates key-value pair |
| get() | Retrieves value using key |
| getOrDefault() | Gets value or returns a default value |
| entrySet() | Returns key-value entries of a map |
| split() | Divides a string into an array |
| replace() | Replaces literal characters or sequences |
| replaceAll() | Replaces using regular expressions |

## 6.1 String Example

```java
public class StringExample {

    public static void main(String[] args) {

        String str = "Java";

        // Get string length
        System.out.println(str.length());

        // Get character at index 0
        System.out.println(str.charAt(0));

        // Split string into words
        String[] words = "Java is easy".split(" ");

        // Print words
        for (String word : words) {
            System.out.println(word);
        }
    }
}
```

**Output:**

```text
4
J
Java
is
easy
```

## 6.2 HashMap Example

HashMap stores data in key-value pairs.

```java
import java.util.HashMap;

public class HashMapExample {

    public static void main(String[] args) {

        // Create HashMap
        HashMap<Character, Integer> map = new HashMap<>();

        // Insert key-value pair
        map.put('a', 1);

        // Update existing key
        map.put('a', 2);

        // Insert another key
        map.put('b', 1);

        // Retrieve value
        System.out.println(map.get('a'));

        // Get value or default 0
        System.out.println(map.getOrDefault('c', 0));

        // Check whether key exists
        System.out.println(map.containsKey('a'));
    }
}
```

**Output:**

```text
2
0
true
```

---

# 7. Important Interview Questions

### Q1. What is an API?

API stands for Application Programming Interface. It allows two software applications to communicate with each other.

### Q2. What is the difference between API Testing and UI Testing?

| API Testing | UI Testing |
|---|---|
| Tests backend functionality | Tests user interface |
| Validates request and response | Validates visual elements and interactions |
| Usually faster | Often slower |
| Tools: Postman, REST Assured | Tools: Selenium, Playwright |

### Q3. What is an endpoint?

An endpoint is a specific URL through which an API can be accessed.

Example:

```http
GET /api/users/101
```

### Q4. What is a request payload?

A request payload is the data sent to the server in the body of an API request.

Example:

```json
{
  "username": "shivam",
  "password": "123456"
}
```

### Q5. What is a response body?

A response body contains the data returned by the server after processing a request.

### Q6. What is JSON?

JSON stands for JavaScript Object Notation. It is a lightweight data format commonly used for exchanging data between applications.

Example:

```json
{
  "name": "Shivam",
  "role": "QA Engineer"
}
```

### Q7. What is REST Assured?

REST Assured is a Java library used to automate REST API testing.

### Q8. What is the difference between GET and POST?

| GET | POST |
|---|---|
| Retrieves data | Creates or submits data |
| Usually sends parameters through URL | Commonly sends data in request body |
| Safe method | Not inherently safe |
| Idempotent | Not necessarily idempotent |

---

# 8. Daily Revision Checklist

Use this checklist to track your learning progress.

- [ ] Understand API Testing definition.
- [ ] Understand API communication flow.
- [ ] Learn HTTP Status Codes: 200, 201, 400, 401, 403, 404, 500.
- [ ] Understand 401 vs 403.
- [ ] Understand PUT vs PATCH.
- [ ] Practice sending GET request in Postman.
- [ ] Practice sending POST request in Postman.
- [ ] Learn Headers, Params, Authorization and Body.
- [ ] Write Postman test scripts.
- [ ] Understand REST Assured.
- [ ] Add REST Assured dependency in Maven.
- [ ] Understand given(), when() and then().
- [ ] Revise Java String methods.
- [ ] Practice HashMap operations.
- [ ] Revise all interview questions.

---

# 9. Useful Resources

1. Postman Learning Center: https://learning.postman.com/
2. REST Assured Documentation: https://rest-assured.io/
3. HTTP Status Codes: https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Status
4. Java Documentation: https://docs.oracle.com/en/java/
5. JSON Introduction: https://www.json.org/json-en.html

---

**Prepared for:** QA Automation / SDET Interview Preparation

**Learning Focus:** API Testing + Java + Postman + REST Assured

**Next Topics:** API Request Methods, Headers, Authentication, JSON Validation, REST Assured CRUD Operations and API Automation Framework.
