/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package smartbuy;
// PUNTO 3 - Importar el paquete java.sql
import java.sql.*;
/**
 *
 * @author Usuario
 */
public class SmartBuyJDBC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     String usuario = "root";
String password = "Luci1033@";
String url = "jdbc:mysql://localhost:3306/smartbuy";

Connection conexion;
Statement statement;
ResultSet rs;
// PUNTO 4 - Inicializar el driver JDBC
try {
    Class.forName("com.mysql.cj.jdbc.Driver");
} catch (ClassNotFoundException ex) {
    System.out.println("Error al cargar el driver: " + ex.getMessage());
}
// PUNTO 5 - Crear la conexión con la base de datos
try {
conexion = DriverManager.getConnection(url, usuario, password);
// PUNTO 6 - Crear el objeto Statement
statement = conexion.createStatement();
System.out.println("Conexión exitosa a Smart Buy");
// PUNTO 7 - Ejecutar la consulta SQL
rs = statement.executeQuery("SELECT * FROM productos");
// PUNTO 8 - Procesar los resultados con ResultSet
while (rs.next()) {
    System.out.println(rs.getString("nombre_producto"));
}
}
catch (SQLException ex) {
    System.out.println("Error de conexión: " + ex.getMessage());
}
    }
    }   
