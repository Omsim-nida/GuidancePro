# GuidancePro: Smart Guidance Office Management System

## Overview
GuidancePro is a Java Swing-based GUI application designed for managing guidance office operations. It follows the MVC (Model-View-Controller) architecture and includes features for scheduling appointments, tracking student cases, organizing workshops, and generating reports.

## Features
- **Main Dashboard**: Menu-driven interface with access to all modules.
- **Counseling Sessions**: Schedule appointments with students, counselors, date/time, notes, and reminders.
- **Student Cases**: Track student wellness, case notes, and follow-up dates.
- **Workshops & Programs**: Organize seminars with title, date/time, target audience, and registration lists.
- **Reports**: Generate summary reports on sessions, cases, and workshops; export to CSV.

## Architecture
- **Model**: Data classes (Student, Counselor, Appointment, Case, Workshop, Report).
- **View**: GUI components (MainDashboard, panels for each module).
- **Controller**: Business logic handlers.
- **DAO**: Data Access Objects for CRUD operations (stubbed with SQLite placeholders).
- **Util**: Database utilities.

## Requirements
- Java 8 or higher
- SQLite JDBC driver (download from https://github.com/xerial/sqlite-jdbc and add to classpath)

## How to Compile and Run
1. Ensure Java is installed and JAVA_HOME is set.
2. Download SQLite JDBC driver (sqlite-jdbc-3.x.x.jar) and place it in the project root or add to classpath.
3. Compile the project:
   ```
   javac -cp sqlite-jdbc-3.x.x.jar com/guidancepro/model/*.java com/guidancepro/view/*.java com/guidancepro/controller/*.java com/guidancepro/dao/*.java com/guidancepro/util/*.java GuidanceProApp.java
   ```
4. Run the application:
   ```
   java -cp .:sqlite-jdbc-3.x.x.jar GuidanceProApp
   ```
   (Use `;` instead of `:` on Windows)

## Database
- Uses SQLite for local storage.
- Database file: guidancepro.db (created automatically).
- DAOs are stubbed; replace with actual JDBC code for full functionality.

## Notes
- All DAOs are currently stubbed with sample data. Implement actual database operations as needed.
- For charts in reports, consider adding JFreeChart library.
- The application is designed for Eclipse IDE; import as a Java project.
