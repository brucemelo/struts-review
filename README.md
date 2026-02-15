# Struts Review

Sample project configured with Apache Struts on the latest version, using the students and courses domain.

## Stack
- Java 17
- Apache Struts 7.1.1
- Jakarta Servlet 6 (compatible container, for example Tomcat 10.1+)

## Main structure
- `src/main/resources/struts.xml`: action mappings
- `src/main/webapp/WEB-INF/web.xml`: Struts filter
- `src/main/java/com/brucemelo/web/action`: actions
- `src/main/webapp/WEB-INF/jsp`: views (JSP)

## Endpoints
- `/students`: list students
- `/courses`: list courses and insert a course

## How to run
1) Build the WAR:
   ```
   mvn package
   ```
2) Deploy it to a Jakarta Servlet 6 container (for example Tomcat 10.1+).
3) Visit:
   - `http://localhost:8080/struts-review/students`
   - `http://localhost:8080/struts-review/courses`

## Notes
- The `StrutsPrepareAndExecuteFilter` in `web.xml` is the entry point for requests.
- The examples use in-memory data only for demonstration.
