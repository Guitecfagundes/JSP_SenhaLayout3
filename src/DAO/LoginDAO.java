package DAO;



import java.sql.Connection;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.PreparedStatement;








/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author marcelo
 */
public class LoginDAO {
    public void cadastrarUsuario(String nome, String email, String senha) throws SQLException, IOException, ClassNotFoundException{
     try {
         
    Connection c = new Conexao().getConnection();
    String sql = "INSERT INTO senha(nome, email, senha) VALUES ('"+nome+"', '"+email+"','"+senha+"')";
   
           
            PreparedStatement statement;
            statement = c.prepareStatement(sql);
            statement.setString(1, nome);
            statement.setString(2, email);
            statement.setString(3, senha);

            statement.execute();
            c.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
