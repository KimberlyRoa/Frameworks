package SQL;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.Statement;
import java.sql.CallableStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import javax.swing.JTextField;

public class CDatos {
    
    public void mostrarDatos(JTable paramTableDatos){
        
        //llamado de modulo conexion
       ConexionSQL_2 objetoConexion = new ConexionSQL_2();
       DefaultTableModel modelo = new DefaultTableModel();
       
       //variable para llamar la tabla que vamos a utilizar
       String Sql = "";
       
       
      //columnas de nuestra base de datos
       modelo.addColumn("Nombre");
       modelo.addColumn("Cedula");
       modelo.addColumn("Edad");
       
       paramTableDatos.setModel(modelo);
       
       //indicando base datos que se va a utilizar       
       Sql="SELECT * FROM [Java].[dbo].[CLIENTES]";
       
       
       //variables que necesitas solicitar
       String[] datos = new String[3];
       
       Statement st;
       
        try {
            
            st = objetoConexion.Conectarse().createStatement();
            ResultSet rs = st.executeQuery(Sql);
            
            while (rs.next()){
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                
                modelo.addRow(datos);
                
            }
            
            paramTableDatos.setModel(modelo);
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "No Se Mostraron Registros"+e.toString());
        }
       
    }
    
    //metodo de seleccion de datos
    public void SeleccionarDatos(JTable paramTableDatos ,JTextField paramNombre ,JTextField paramCedula ,JTextField paramEdad){
        
        try {
            int fila = paramTableDatos.getSelectedRow();
            
            if(fila>=0){
                
                //texto y parametos a motrar
                paramNombre.setText(paramTableDatos.getValueAt(fila, 0).toString());
                paramCedula.setText(paramTableDatos.getValueAt(fila, 1).toString());
                paramEdad.setText(paramTableDatos.getValueAt(fila, 2).toString());
                
            } else {
                JOptionPane.showMessageDialog(null, "No Se Selecciono Registros");
            }
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error de Seleccion"+e.toString());
        }
        
    }
    
    //metodo para insertar datos
    public void InsertarDatos(JTextField paramNombre,JTextField paramCedula,JTextField paramEdad){
        
        //Conexion a la base de datos
        ConexionSQL_2 objetoConexion = new ConexionSQL_2();
        
        //consulta que se va a utilizar
        String colsulta = "INSERT INTO [Java].[dbo].[CLIENTES]([Nombre],[Cedula],[Edad])VALUES(?,?,?)";
        
        try {
            
            CallableStatement cs = objetoConexion.Conectarse().prepareCall(colsulta);
            
            //campos y parametos que vamos a insertar
            cs.setString(1, paramNombre.getText());
            cs.setInt(2, Integer.parseInt(paramCedula.getText()));
            cs.setInt(3, Integer.parseInt(paramEdad.getText()));
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Registros insertados");
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error de inserción "+e.toString());
        }
        
    }
    
    //metodo de modificacion de datos
    public void ModificarDatos(JTextField paramNombre,JTextField paramCedula,JTextField paramEdad){
        
        //Conexion a la base de datos
        ConexionSQL_2 objetoConexion = new ConexionSQL_2();
        
        //consulta que se va a utilizar
        String colsulta = "UPDATE [Java].[dbo].[CLIENTES] SET [Nombre] = ?,[Cedula] = ?,[Edad] = ? WHERE [Nombre]=?";
        
        try {
            
            CallableStatement cs = objetoConexion.Conectarse().prepareCall(colsulta);
            
            //indicamos los campos a modificar y el campo que se va a usar para buscar los datos
            cs.setString(1, paramNombre.getText());
            cs.setInt(2, Integer.parseInt(paramCedula.getText()));
            cs.setInt(3, Integer.parseInt(paramEdad.getText()));
            cs.setString(4, paramNombre.getText());
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Datos Modificados");
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error de Modificacion "+e.toString());
        }
        
    }
    
    
    //metodo para eliminar datos de base de datos
    public void EliminarDatos(JTextField paramNombre){
        
        
       //Conexion a la base de datos
        ConexionSQL_2 objetoConexion = new ConexionSQL_2();
        
        //consulta que se va a utilizar
        String colsulta = "DELETE FROM [Java].[dbo].[CLIENTES] WHERE Nombre=?";
        
        try {
            
            CallableStatement cs = objetoConexion.Conectarse().prepareCall(colsulta);
            
            cs.setString(1, paramNombre.getText());//variable que vamos a buscar o seleccionar para emiliar los registros
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null, "Datos Eliminados");//Mensaje eliminacion exitosa
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error de Eliminarcion"+e.toString());
        }
        
    }
    
}
