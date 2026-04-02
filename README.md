## Patient Appointment Management System (PAMS)

A CLI application that creates Patient records, converts them to JSON
sorted by age (oldest first), and writes the output to `patients.json`.

**Requirements:** Java 17, Maven 3.9+

**Build:**
```
mvn package
```

**Run:**
```
java -jar target/PAMS-1.0.0.jar
```

**Output:** `patients.json` written to the working directory.
