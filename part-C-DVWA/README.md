Part C – Penetration Testing with DVWA
Student: Ali Murtaza
Registration No: SP23-BSE-033
Course: Automated Software Testing (AST) Lab
Overview
This part demonstrates SQL injection testing in Damn Vulnerable Web Application (DVWA) at the High security level. The lab examines how unsafe SQL query construction can expose database information and why input validation and parameterized queries are important.
Tools and Technologies
- DVWA (Damn Vulnerable Web Application)
- Docker Desktop
- MariaDB
- phpMyAdmin
- Web browser
- Password-hash lookup tool (lab samples only)
How to Run the Lab
1. Start Docker Desktop and the existing local DVWA environment.
2. If DVWA was installed using Docker Compose, open its installation directory and run:
   docker compose up -d
   docker ps
3. Open http://localhost:4280 in your browser (use the actual mapped port if yours differs).
4. Log in with your local DVWA lab account.
5. Open DVWA Security, select High, and save the setting.
6. Open the SQL Injection module and review the testing stages in the report.
Testing Stages and Results
Stage	Activity	Observed result
1	Access mapping	Identified session-based input handling and unsafe SQL construction.
2	Confirm injectability	Captured the baseline record; standalone quote and true/false probes are not documented.
3	Column count	Two output columns identified; a database error appeared when testing a third position.
4	Backend identification	Identified MariaDB 10.11.20 and the dvwa database.
5	Schema enumeration	Identified four tables and ten columns in the users table through phpMyAdmin. Injection-based enumeration remains undocumented.
6	Boolean-based testing	Confirmed a first-name length of five; purely blind true/false extraction is not fully demonstrated.
7	Data extraction	Retrieved five name pairs; the username and password-hash dump is not documented.
8	Hash lookup	One of two sample hashes matched; a second successful recovery and account linkage remain unverified.
Report
The [Part C report](SP23-BSE-033_AST_Part_C_Report.docx) includes all 16 screenshots, the observed queries, one-line explanations, results, and answers to the six assignment questions.
Security Recommendations
- Use parameterized SQL queries (prepared statements).
- Validate input on the server.
- Avoid exposing raw database errors to users.
- Apply least-privilege database access.
- Store passwords with a modern salted password-hashing algorithm such as Argon2id.
Ethical Use
This project is intended for educational purposes in a controlled, authorized local DVWA environment only. Do not test third-party websites without explicit permission or publish real credentials, session tokens, or sensitive database contents.