package org.example;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        DbFunctions db = new DbFunctions();
        //Connection conn = db.dbConnections("tutdb", "postgres", "tiger1905");

        String[] columns = {
                "emp_id SERIAL PRIMARY KEY",
                "emp_fname varchar(50)",
                "emp_lname varchar(50)",
                "emp_address varchar(100)"
        };

        //db.createTableDynamically(conn, "employees", columns);
        String[] columnsForInsert = {
                "emp_fname", "emp_lname", "emp_address"
        };

        String[] valuesForInsert = {
                "", "", ""
        };

        //db.insertDynamicValues(conn, "employees", columnsForInsert, valuesForInsert);


        String[] columnsForUpdate = {
                "emp_fname", "emp_lname"
        };

        Object[] valuesForUpdate = {
                "", ""
        };

        //db.updateDynamicData(conn, "employees", columnsForUpdate, valuesForUpdate, "emp_id", 1);

        //db.searchByName(conn, "employees", "emp_id", 2);
        //db.deleteDataDynamically(conn, "employees", "emp_id", 3);

        //db.fetchDynamicData(conn, "employees");
        //db.truncateFun(conn, "employees");

        //db.deleteTable(conn, "employees");



    }
}