
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author kevin
 */
public class conexion {
    private static final String URL = "jdbc:mariadb://localhost:3306/productos";
    private static final String USER = "root";
    private static final String PASS = "Kevincoloma0123";  
    private static Connection conexion = null;
    
    public static Connection conectar(){
        try{
            if(conexion == null || conexion.isClosed()){
                Class.forName("org.mariadb.jdbc.Driver");
                conexion = DriverManager.getConnection(URL,USER,PASS);
                System.out.println("Conexion Exitosa");
        }
        }catch(SQLException | ClassNotFoundException e){
            System.out.println("Error de conexion"+e.getMessage());
        }
        return conexion;
    } 
    public static void desconectar(){
        try{
            if(conexion !=null && !conexion.isClosed()){
                conexion.close();
                System.out.println("Error al cerrar conexion");
            }
        }catch(SQLException e){
            System.out.println("Error conexion"+e.getMessage());
        }
    }
}
