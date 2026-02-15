# Struts Review

Projeto exemplo configurado com Apache Struts na versao mais recente, usando o dominio students e courses.

## Stack
- Java 17
- Apache Struts 7.1.1
- Jakarta Servlet 6 (container compativel, ex: Tomcat 10.1+)

## Estrutura principal
- `src/main/resources/struts.xml`: mapeamento das actions
- `src/main/webapp/WEB-INF/web.xml`: filtro do Struts
- `src/main/java/com/brucemelo/web/action`: actions
- `src/main/webapp/WEB-INF/jsp`: views (JSP)

## Endpoints
- `/students`: lista students
- `/courses`: lista courses

## Como rodar
1) Gere o WAR:
   ```
   mvn package
   ```
2) Faca deploy em um container Jakarta Servlet 6 (ex: Tomcat 10.1+).
3) Acesse:
   - `http://localhost:8080/struts-review/students`
   - `http://localhost:8080/struts-review/courses`

## Observacoes
- O filtro `StrutsPrepareAndExecuteFilter` no `web.xml` e o ponto de entrada das requests.
- Os exemplos usam dados em memoria apenas para demonstracao.
