# HealthMetrics

**HealthMetrics** — A Java web application for tracking personal health metrics and providing simple AI-driven recommendations.  
This project was developed as a 4-person group assignment for **Infotact Solutions (Remote)** — *Associate L1 — Web Development Intern*.

---

## Table of Contents
- [Project Overview](#project-overview)
- [Features](#features)
- [Architecture & Project Structure](#architecture--project-structure)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation & Run (local)](#installation--run-local)
- [Team / Contributors](#team--contributors)
- [Contact](#contact)

---

## Project Overview
HealthMetrics is a web application that allows users to register, set up a profile, log daily health metrics (weight, heart rate, steps, blood pressure, sleep, calories, temperature, hydration, respiration, etc.), and view these on a dashboard. The app also includes a small recommendation form (AI module) that accepts age, BMI and goals and returns recommendations (simple rule-based).

The project is implemented as a Java Servlet/JSP web application (NetBeans/Ant style project) and uses MySQL for persistence.

---

## Features
- User registration and login.
- Profile setup and update.
- Dashboard to view and input health metrics.
- BMI calculation and storage of health records.
- Simple recommendation form (AI.jsp) for personalised suggestions.
- Community listing page showing registered users.
- Upload of assets and client-side interactivity using JavaScript.

---

## Architecture & Project Structure
Top-level (inside `HealthMetrics/`):
```
build.xml
nbproject/             # NetBeans project meta
src/                   # Java source: controllers and DB helper
  java/controller/     # Servlets: Login, Register, bmi, ai, profile, DashboardHandler
  java/db/DB.java      # DB connection helper (uses MySQL)
web/                   # Web content (JSP/HTML/JS/CSS/images)
  WEB-INF/web.xml
  META-INF/context.xml
  *.jsp, *.html
build/                 # build outputs (WAR/web build)
mysql-connector-java-5.0.7-bin.jar
```

Important server-side files:
- `src/java/controller/Login.java` — handles authentication.
- `src/java/controller/Register.java` — handles registration and inserting into `info` and `user_profile`.
- `src/java/controller/bmi.java` — receives metric inputs and stores them in `health_metrics`.
- `src/java/controller/ai.java` — handles the recommendation form (AI.jsp / aijsp.jsp).
- `src/java/db/DB.java` — static DB connection (currently configured for `jdbc:mysql://localhost:3306/login` with username/password `root`/`root`).

Client-side pages:
- `web/index.html`, `web/Login.html`, `web/Register.html`
- `web/AI.jsp`, `web/Dashboard.jsp`, `web/bmi.jsp`, `web/ProfileSetup.jsp`, `web/community.jsp`
- `web/javascript/`, `web/images/`

---

## Tech Stack
- Java (Servlet API) — servlets and JSPs
- JSP/HTML/CSS/JavaScript for frontend
- MySQL for database
- Apache Ant / NetBeans (project includes `build.xml` and `nbproject`)
- Tomcat / any Java EE compatible servlet container for deployment

---

## Prerequisites
- Java JDK 8 or newer
- Apache Tomcat 8+ (or another servlet container)
- MySQL 5.7+ (or compatible)
- Ant (optional — NetBeans can build directly)
- (Optional) NetBeans IDE for easy import and run

---

## Installation & Run (local)
### Option A — Using NetBeans (recommended for ease)
1. Open NetBeans → `File` → `Open Project` and choose the `HealthMetrics` folder.
2. Right-click project → `Build` to compile. NetBeans will use the bundled Ant scripts.
3. Make sure MySQL is running and run the SQL above to create the `login` DB and tables.
4. Update DB credentials in `src/java/db/DB.java` if needed.
5. Right-click → `Run` (NetBeans will deploy to an internal or configured Tomcat/GlassFish instance).
6. Visit `http://localhost:8080/HealthMetrics` (or the context path shown by NetBeans).

### Option B — Build WAR with Ant and Deploy to Tomcat
1. From project root:
```bash
ant clean
ant
# or specifically create-war target if defined: ant war
```
2. Locate the generated `dist/HealthMetrics.war` or `build/...` war output.
3. Copy the WAR to Tomcat's `webapps/` directory and start Tomcat.
4. Ensure MySQL is running and DB/tables exist as above.
5. Visit `http://localhost:8080/HealthMetrics`.

---

## Team / Contributors
This is a 4-person group project:

- **Anubhab Das** — GitHub: [@anubhab7105](https://github.com/anubhab7105)
- **Pranay Ojha** — GitHub: [@pranayojha123](https://github.com/pranayojha123)
- **Charita Gopivarthnam** — GitHub: [@gcharita25](https://github.com/gcharita25)
- **Likith Kumar** — GitHub:[@Likithhub](https://github.com/Likithhub)

---

## Contact
Project for **Infotact Solutions** — *Associate L1 — Web Development Intern*.  
For queries, reach out to: `anubhab7105@gmail.com`.
