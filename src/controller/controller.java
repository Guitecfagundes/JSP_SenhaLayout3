/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.LoginDAO;
import DAO.Conexao;
import com.sun.jdi.connect.spi.Connection;
import java.io.IOException;
import java.sql.SQLException;
import loginview.JFrameCadastro;

/**
 *
 * @author marcelo
 */
public class controller {
    public void cadastroUsuario(JFrameCadastro view) throws SQLException, IOException, ClassNotFoundException{
        Connection Conexao = new Conexao().getConnection();
        LoginDAO cadastro = new LoginDAO();
        cadastro.cadastrarUsuario(view.getnome().toString(), view.getemail().toString(),view.getsenha().toString());
        
        
        
        
    }
}
