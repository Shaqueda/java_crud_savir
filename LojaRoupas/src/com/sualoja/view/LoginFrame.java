package com.sualoja.view;

import com.sualoja.model.Usuario;
import com.sualoja.service.AuthService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {
    
    private final AuthService authService = new AuthService();
    
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginFrame() {
        setTitle("Login - Loja de Roupas");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centralizar
        
        // Usar um layout mais flexível
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Espaçamento

        // Label Usuário
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Usuário:"), gbc);

        // Campo Usuário
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtUsername = new JTextField(15);
        add(txtUsername, gbc);

        // Label Senha
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Senha:"), gbc);

        // Campo Senha
        gbc.gridx = 1;
        gbc.gridy = 1;
        txtPassword = new JPasswordField(15);
        add(txtPassword, gbc);

        // Botão Entrar
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2; // Ocupar 2 colunas
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        JButton btnLogin = new JButton("Entrar");
        add(btnLogin, gbc);

        // Ação do Botão
        btnLogin.addActionListener(this::performLogin);
    }

    private void performLogin(ActionEvent e) {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        Usuario usuario = authService.login(username, password);

        if (usuario != null) {
            // Login bem-sucedido!
            // Abrir a tela principal e fechar a de login
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
            this.dispose(); // Fecha esta janela de login
        } else {
            // Falha no login
            JOptionPane.showMessageDialog(this, 
                "Usuário ou senha inválidos.", 
                "Erro de Login", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}