package SQL;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class ConexionSQL_2 {
    
    Connection cn = null;
    
    public Connection Conectarse(){        
                
        try {
            
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");//libreria que vamos usar para la conexion
            cn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;datababaseName=Java;encrypt=true;trustserverCertificate=true;user=sa;password=1234");//conexion a la base datos con certificacion usuariop y contraseña
            System.out.println("CONEXION EXITOSA");
            
        } catch (Exception e) {
            
             JOptionPane.showMessageDialog(null, "Error"+e.toString());
        }
        
        return cn;
        
    }
    
}
