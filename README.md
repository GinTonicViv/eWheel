# eWheel

eWheel is a Slovak-language JavaFX desktop application for managing a vehicle fleet and its trip log. It covers trip requests and approvals, vehicle records, contracts, maintenance, users, and activity history. It was built for the PAZ1c course. See [Authors](AUTHORS.md) and [License](LICENSE).

[Local setup](#local-setup) · [Application navigation](#application-navigation) · [Project layout](#project-layout) · [Method reference](#method-reference) · [Tests and reports](#tests-and-reports)

## Local setup

| Tool | Purpose |
| --- | --- |
| JDK 21 or newer | Build and run the JavaFX application. JDK 25 was used for the verified Maven test runs. |
| Maven 3.9.x | Run the application, tests, and Allure report. A system installation or IntelliJ IDEA’s bundled Maven works. |
| Docker with Compose | Run the local MySQL database. The DAO tests also need a running Docker engine. Docker Desktop supplies both on macOS. |
| Web browser | Open the generated Allure report. |

Maven downloads JavaFX, the MySQL driver, the test libraries, and the Allure report generator. A separate local MySQL installation is optional.

### Configure the database

From the repository root, copy [.env.example](.env.example) to `.env` if you do not already have one. Fill in the values using this example for a fresh local database.

```dotenv
MYSQL_DATABASE=ewheel
MYSQL_USER=ewheel_app
MYSQL_PASSWORD=replace-with-local-app-password
MYSQL_ROOT_PASSWORD=replace-with-local-root-password
URL=jdbc:mysql://localhost:3307/ewheel
```

| Variable | Used by |
| --- | --- |
| `MYSQL_DATABASE` | Compose creates this schema. Use the same name at the end of `URL`. |
| `MYSQL_USER` and `MYSQL_PASSWORD` | Compose creates the application account. Java uses these same credentials. |
| `MYSQL_ROOT_PASSWORD` | Initializes the MySQL root account for local administration. |
| `URL` | Tells Java where to reach MySQL. The host port is `3307` as configured in [docker-compose.yaml](docker-compose.yaml). |

Start MySQL and check the container status.

```sh
docker compose up -d
docker compose ps
```

Wait for the `mysql` service to become healthy. On a fresh MySQL data directory, Compose loads [ewheel_ddl.sql](ewheel_ddl.sql) and [seed.sql](seed.sql). Changes to seed data or account environment variables apply automatically at initial database creation. An existing database retains its rows and credentials.

### Run and sign in

```sh
mvn javafx:run
```

Run the command from the repository root so the application can find `.env`. In IntelliJ, open the Maven tool window, choose **Execute Maven Goal**, and enter `javafx:run`. If `mvn` is missing from your macOS terminal and IntelliJ is installed at its standard path, use its bundled executable.

```sh
"/Applications/IntelliJ IDEA.app/Contents/plugins/maven-plugin/lib/maven3/bin/mvn" javafx:run
```

Sign in with an administrator or employee from the [demo accounts](DEMO_ACCOUNTS.md). The demo seed includes BCrypt hashes, multiple months of trips, and vehicles with different maintenance alerts.

Use a fresh local database if you previously imported a demo seed with different UUIDs. The current seed uses fixed UUIDv4 identifiers, so reloading this version updates its demo records in place.

```sh
docker compose exec -T mysql sh -c 'MYSQL_PWD="$MYSQL_PASSWORD" mysql -u "$MYSQL_USER" "$MYSQL_DATABASE"' < seed.sql
```

Reloading restores the demo records, including any demo passwords or fields you edited. Records with other identifiers are preserved. For connection errors, check `docker compose ps` and `docker compose logs mysql`, then confirm the account in `.env` matches the one already stored in MySQL.

## Application navigation

The sidebar is loaded by [MainPageController](src/main/java/org/upjs/ewheel/controllers/mainPage/MainPageController.java). Signing in as an employee displays **Prehľad** and **Kniha výjazdov**. An administrator also has access to the management and activity screens.

| Screen | What you can find there | View |
| --- | --- | --- |
| **Prehľad** | Selected vehicle, recent approved trips, and a monthly trip chart | [dashboard.fxml](src/main/resources/org/upjs/ewheel/view/dashboard.fxml) |
| **Kniha výjazdov** | Trip history, filters, and trip details | [tripsBook.fxml](src/main/resources/org/upjs/ewheel/view/tripsBook.fxml) |
| **Schvaľovanie výjazdov** | Trip requests and status changes | [tripApprovals.fxml](src/main/resources/org/upjs/ewheel/view/tripApprovals.fxml) |
| **Administratíva vozidiel** | Vehicles and their details, contracts, and maintenance history | [vehicleAdministration.fxml](src/main/resources/org/upjs/ewheel/view/vehicleAdministration.fxml) |
| **Správa používateľov** | User records, roles, and driving licence rights | [userAdministration.fxml](src/main/resources/org/upjs/ewheel/view/userAdministration.fxml) |
| **Aktivity** | Activity log with user and status filters | [activityReader.fxml](src/main/resources/org/upjs/ewheel/view/activityReader.fxml) |

The [navigation diagram](eWheel_smd.png) and the [database diagram](eWheel_erd.png) provide visual context. The FXML files and [DDL](ewheel_ddl.sql) show the current implementation.

## Project layout

| Location | Contents |
| --- | --- |
| [Application source](src/main/java/org/upjs/ewheel) | `EWheelApp` starts JavaFX and loads the login screen. `DaoFactory` provides the JDBC connection configuration and DAO instances. |
| [Controllers](src/main/java/org/upjs/ewheel/controllers) | Each screen’s event handlers, form validation, paging, and dialog wiring. Spring Security setup and authentication helpers live in `controllers/login/auth`. |
| [Trip packages](src/main/java/org/upjs/ewheel/trips) | Trip and address models, DAO interfaces, SQL implementations, and row mappers. |
| [User packages](src/main/java/org/upjs/ewheel/users) | Users, activity logging, and driving licence rights. |
| [Vehicle packages](src/main/java/org/upjs/ewheel/vehicles) | Vehicles, service schedules, contracts, and repairs. Repairs are stored in the `Vehicle_Service` table. |
| [FXML views](src/main/resources/org/upjs/ewheel/view) | Main screens and the `forms`, `items`, and `dialogs` subdirectories. [Custom list cells](src/main/java/org/upjs/ewheel/cells) load the item views. |
| [Test source](src/test/java/org/upjs/ewheel) | Unit tests grouped by feature and DAO integration tests in the dedicated `dao` package. |
| [Test seed](src/test/resources/test-seed.sql) | Deterministic fixtures for all eight MySQL tables, loaded only by the DAO test database. |

## Method reference

Controllers handle UI events, DAO interfaces define persistence operations, and the `Mysql…Dao` classes implement them with `JdbcTemplate`. Row mappers convert query results into application records. Enum methods such as `fromDatabase(…)` parse stored values. Enum `name()` provides the Java constant name, and overridden `toString()` methods provide display labels where defined.

### Application and business logic

| Method | What it does |
| --- | --- |
| `EWheelApp.init()`, `start(…)`, `stop()` | Initialize Spring Security, open the login scene, and clear the security context on shutdown. |
| `DaoFactory.getJdbcOperations()` | Create and cache a `JdbcTemplate` configured from `.env`. |
| `DaoFactory.get…Dao()` | Lazily create and return the DAO for a feature. |
| `EWheelUserSecurityService.loadUserByUsername(…)` | Load an account, password hash, and role by email for Spring Security. |
| `MainPageController.setContent(…)` | Load the requested FXML into the main content area. |
| List controllers’ `loadPage(…)` | Refresh the displayed records using the current page and filters. |
| Detail controllers’ `setData(…)` | Populate fields from the selected record and initialize the form state. |
| `TripApprovalController.saveTripStatus(…)` | Handle a trip status change initiated by the approval list. |
| `TripData.withStatus(…)` | Return a copy of the trip data with a different status. |
| `Vehicle.parseOdometer(…)` | Accept a decimal comma or point and enforce the odometer range and precision. |
| `OilChangeSchedule.fromService(…)`, `isDue(…)` | Set the next thresholds at 15,000 km and two years after service. Mark the change due when either threshold is reached. |
| `VehicleData.oilChangeSchedule()`, `nextStkDate()`, `isStkDue(…)` | Read the saved oil-change schedule, calculate the next STK date two years after the last inspection, and check if it is due. |
| `FieldUtil.isMissing(…)`, `is…Valid(…)` | Check required values, length limits, and email format. |
| `FieldUtil.setDisabled(…)`, `setAvailable(…)` | Set disabled styling and control whether elements are visible and occupy layout space. |
| `UuidUtil.getUUID()`, `toBytes(…)`, `toUuid(…)` | Generate a UUID and convert between Java UUIDs and the binary format used in MySQL. |

### DAO methods

| Interface | Methods | What they do |
| --- | --- | --- |
| `TripsDao` | `create`, `update`, `updateStatus` | Insert a trip, save edits, or change its approval status. |
| `TripsDao` | `findAll`, `listTripRequests`, `countAll` | Read filtered trip and request pages and count matching trips. |
| `TripsDao` | `listTripsOfVehicleAnalytics`, `listCarTrips` | Read recent approved trips or trip history for a selected vehicle. |
| `AddressDao` | `create`, `update`, `findById`, `findAll` | Save and retrieve address records. |
| `AddressDao` | `countAll` | The current implementation counts rows in `Business_Trip`. |
| `VehiclesDao` | `create`, `update`, `deactivate` | Register, edit, or deactivate a vehicle. The create overload with a last oil-change date calculates the next schedule. |
| `VehiclesDao` | `findById`, `findByCategory`, `searchVehicle`, `findAll`, `countAll` | Look up vehicles, search by name or plate, and read or count filtered results. |
| `ContractDao` | `create`, `update`, `findAllById` | Record a contract, change its end date or full details, and list contracts for a vehicle. |
| `RepairDao` | `create`, `update`, `findAllById` | Record, edit, or list repairs and service entries. Creating an oil change or STK entry also updates the vehicle in the same transaction. |
| `UsersDao` | `create`, `update`, `resetPassword`, `deactivate` | Create and edit users, save a new BCrypt password hash, or deactivate an account. |
| `UsersDao` | `findById`, `findByEmail`, `searchUser`, `findAll`, `countAll` | Look up accounts, search names, and read or count filtered users. |
| `DrivingLicenceRightsDao` | `create`, `findUsersRights`, `removeForUser` | Add a licence category, read a user’s rights, or remove their rights. |
| `ActivityDao` | `create`, `findByStatus`, `findByUser`, `findAll`, `countAll` | Write activity entries and read or count activity filtered by users and statuses. |

## Tests and reports

| Command | What it runs | Docker needed |
| --- | --- | --- |
| `mvn test` | JUnit tests for business rules, validation, and value conversions | No |
| `mvn clean verify` | Unit tests, DAO integration tests, and a fresh Allure HTML report | Yes |
| `mvn allure:report` | Rebuilds the HTML using existing Allure results | No |

You can enter the goals `test`, `clean verify`, or `allure:report` in IntelliJ’s **Execute Maven Goal**. `clean verify` runs in order. The clean phase removes old build output and the verify run produces fresh results.

DAO tests use [TestFactory](src/test/java/org/upjs/ewheel/dao/TestFactory.java) to start a shared MySQL Testcontainers instance on a dynamically assigned port. The factory loads the project DDL and the test seed. Start Docker before running the DAO suite. These tests use their own container, independent of the database started by Compose. Tests that write data roll back their changes.

Each test uses a lowercase `@Description` and Arrange, Act, Assert sections. Allure displays the descriptions as test names.

| Output | Location |
| --- | --- |
| **Allure HTML report** | `target/allure-report/index.html` |
| Raw Allure results | `target/allure-results/` |

Open `target/allure-report/index.html` in a browser after verification. It is a standalone HTML file with the combined unit and DAO results.
