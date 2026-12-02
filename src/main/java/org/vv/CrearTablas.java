package org.vv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CrearTablas {
    public static void main(String[] args) {
        // OJO: aquí la URL NO lleva "/aerolinea", porque la base de datos aún no existe
        String url = "jdbc:mysql://localhost:3306/";
        String usuario = "root";
        String contrasena = "";   // la tuya

        try (Connection con = DriverManager.getConnection(url, usuario, contrasena);
             Statement st = con.createStatement()) {

            st.executeUpdate("CREATE DATABASE IF NOT EXISTS aerolinea");
            st.executeUpdate("USE aerolinea");
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS vuelo (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    origen VARCHAR(50) NOT NULL,
                    destino VARCHAR(50) NOT NULL,
                    plazas INT NOT NULL,
                    precio DECIMAL(8,2) NOT NULL
                )
                """);

            System.out.println("Base de datos y tabla creadas");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}