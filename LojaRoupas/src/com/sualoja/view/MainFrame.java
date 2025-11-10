package com.sualoja.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {
    
    private JPanel mainContentPanel; // Painel que vai segurar o CRUD

    public MainFrame() {
        setTitle("Sistema de Gerenciamento da Loja");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. Criar a Barra de Menu
        JMenuBar menuBar = new JMenuBar();
        
        // Menu "Arquivo"
        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem itemSair = new JMenuItem("Sair (Logout)");
        itemSair.addActionListener(this::performLogout);
        menuArquivo.add(itemSair);
        
        // Menu "Gerenciar"
        JMenu menuGerenciar = new JMenu("Gerenciar");
        JMenuItem itemGerenciarRoupas = new JMenuItem("Roupas");
        itemGerenciarRoupas.addActionListener(this::abrirCrudRoupas);
        menuGerenciar.add(itemGerenciarRoupas);

        menuBar.add(menuArquivo);
        menuBar.add(menuGerenciar);
        setJMenuBar(menuBar);

        // 2. Painel de Conteúdo Principal
        // Usamos BorderLayout para que o painel de conteúdo ocupe o centro
        mainContentPanel = new JPanel(new BorderLayout());
        add(mainContentPanel, BorderLayout.CENTER);

        // Inicia com o painel de boas-vindas (ou o CRUD direto)
        abrirCrudRoupas(null); // Abre o CRUD de Roupas por padrão
    }

    private void abrirCrudRoupas(ActionEvent e) {
        // Cria uma nova instância do painel de CRUD
        RoupasPanel roupasPanel = new RoupasPanel();
        
        // Limpa o painel central e adiciona o novo painel
        mainContentPanel.removeAll();
        mainContentPanel.add(roupasPanel, BorderLayout.CENTER);
        
        // "Redesenha" a tela
        mainContentPanel.revalidate();
        mainContentPanel.repaint();
    }

    private void performLogout(ActionEvent e) {
        // Variável 'confirm' declarada corretamente
        int confirm = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja sair?", 
            "Logout", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Fecha a janela principal
            this.dispose();
            // Abre uma nova janela de login
            new LoginFrame().setVisible(true);
        }
    }
}