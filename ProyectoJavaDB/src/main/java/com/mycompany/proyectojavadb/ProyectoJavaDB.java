package com.mycompany.proyectojavadb;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ProyectoJavaDB {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("====== SISTEMA DE ALUMNOS ======");
        //System.out.println("ESTOY EJECUTANDO EL CRUD NUEVO");

        Connection cn = ConexionDB.getConexion();

        if (cn == null) {
            System.out.println("No se pudo conectar a la base de datos");
            return;
        }

        int opcion = 0;

        do {
            System.out.println("\n===== MENU DE ALUMNOS =====");
            System.out.println("1. Ingresar alumno");
            System.out.println("2. Mostrar alumnos");
            System.out.println("3. Actualizar alumno");
            System.out.println("4. Eliminar alumno");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    insertarAlumno(cn);
                    mostrarAlumnos(cn);
                    break;
                case 2:
                    mostrarAlumnos(cn);
                    break;
                case 3:
                    actualizarAlumno(cn);
                    break;
                case 4:
                    eliminarAlumno(cn);
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 5);

        ConexionDB.cerrarConexion();
        sc.close();
    }

    private static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un numero valido: ");
            sc.nextLine();
        }
        int numero = sc.nextInt();
        sc.nextLine(); 
        return numero;
    }

    public static void insertarAlumno(Connection cn) {
        String sql = "INSERT INTO Alumnos(nombre, correo) VALUES (?, ?)";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            System.out.println("\n--- INGRESAR ALUMNO ---");

            System.out.print("Ingrese el nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese el correo: ");
            String correo = sc.nextLine();

            ps.setString(1, nombre);
            ps.setString(2, correo);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Alumno ingresado exitosamente");
            }
        } catch (SQLException e) {
            System.out.println("Error al ingresar alumno: " + e.getMessage());
        }
    }

    public static void mostrarAlumnos(Connection cn) {
        String sql = "SELECT id, nombre, correo FROM Alumnos ORDER BY id ASC";

        try (PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- LISTA DE ALUMNOS ---");
            System.out.println("\nID | NOMBRE | CORREO");
            System.out.println("--------------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                System.out.println(id + " | " + nombre + " | " + correo);
            }
        } catch (SQLException e) {
            System.out.println("Error al mostrar alumnos: " + e.getMessage());
        }
    }

    public static void actualizarAlumno(Connection cn) {
        String sql = "UPDATE Alumnos SET nombre = ?, correo = ? WHERE id = ?";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            System.out.println("\n--- ACTUALIZAR ALUMNO ---");

            System.out.print("Ingrese el ID del alumno: ");
            int id = leerEntero();

            System.out.print("Ingrese el nuevo nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese el nuevo correo: ");
            String correo = sc.nextLine();

            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setInt(3, id);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Alumno actualizado exitosamente");
            } else {
                System.out.println("No se encontro el alumno");
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar alumno: " + e.getMessage());
        }
    }

    public static void eliminarAlumno(Connection cn) {
        String sql = "DELETE FROM Alumnos WHERE id = ?";

        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            System.out.println("\n--- ELIMINAR ALUMNO ---");

            System.out.print("Ingrese el ID del alumno: ");
            int id = leerEntero();

            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Alumno eliminado exitosamente");
            } else {
                System.out.println("No se encontro el alumno");
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar alumno: " + e.getMessage());
        }
    }
}