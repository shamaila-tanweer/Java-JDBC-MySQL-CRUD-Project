# Product Management - JDBC CRUD

A small Java practice program, based on a course example, that adds, reads, updates and deletes a product record in MySQL.

## Concepts used
Java, JDBC, MySQL, PreparedStatement, try-with-resources, exception handling

## How to run
1. Run `schema.sql` in MySQL.
2. In `ProductCRUD.java`, replace `YOUR_PASSWORD` with your MySQL password.
3. Add MySQL Connector/J to the classpath, then compile and run:

Windows:

    javac ProductCRUD.java
    java -cp ".;mysql-connector-j.jar" ProductCRUD

On macOS or Linux, use `:` instead of `;`.
