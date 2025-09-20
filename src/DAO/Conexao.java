/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author marcelo
 */
public class Conexao {
    
    public Connection getConnection() throws SQLException{
    
    Connection conexao = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/senhabd", "root","root");
    return conexao;
    
    }
    
}
