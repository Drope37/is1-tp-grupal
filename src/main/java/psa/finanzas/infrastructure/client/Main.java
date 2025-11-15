package psa.finanzas.infrastructure.client;

import psa.finanzas.infrastructure.repository.DBConnection;

public class Main {
    public static void main(String[] args) {
        DBConnection db = new DBConnection();
        try {
           //db.delete_tables();
           //db.create_tables();
            // db.insert_hardodeado();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
