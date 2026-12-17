# Hospital reception desktop app

A Java desktop prototype for a hospital reception desk. Use fictional records only.

## Features

- Register patients and update admission details.
- Search rooms and view department information.
- Record patient discharges.

## Tech stack

Java Swing, JDBC and MySQL

## Local setup

**Status** — The current checkout needs a database schema and a JDBC fix before it can run.

~~~sh
git clone https://github.com/sriloke95/HospitalSystem.git
cd HospitalSystem
~~~

1. Open the project in a Java IDE, select a JDK and mark `src` as the source root.
2. Add MySQL Connector/J to the classpath and resolve any missing UI dependencies.
3. Create a local `hospital` database and provide the tables referenced by the SQL queries. The repository does not include a schema script.
4. Configure `conn.java` to read local database settings from environment variables. Use a dedicated development account.
5. Replace references to the missing statement field in `NEW_PATIENT.java` with statements created from the JDBC connection.
6. Check that the icon resources are on the classpath, rebuild and run `hospital.management.system.Login`.

## Screenshots

<!-- ![Reception screen with fictional data](docs/preview.png) -->
