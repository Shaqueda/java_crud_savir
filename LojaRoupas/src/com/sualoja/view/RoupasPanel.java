package com.sualoja.view;

import com.sualoja.model.Roupa;
import com.sualoja.service.RoupaService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent; // <-- CORREÇÃO: IMPORT ADICIONADO
import java.util.List;

public class RoupasPanel extends JPanel {

    private final RoupaService roupaService = new RoupaService();
    
    // Componentes do Formulário
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtTipo;
    private JTextField txtPreco;
    private JTextField txtQuantidade;
    
    // Botões
    private JButton btnSalvar;
    private JButton btnExcluir;
    private JButton btnLimpar;

    // Tabela
    private JTable tabelaRoupas;
    private DefaultTableModel tableModel;

    public RoupasPanel() {
        setLayout(new BorderLayout(10, 10)); // Layout principal
        
        // 1. Painel do Formulário (Norte)
        JPanel painelForm = new JPanel(new GridBagLayout());
        painelForm.setBorder(BorderFactory.createTitledBorder("Formulário de Roupa"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        // IDs (escondido ou desabilitado)
        gbc.gridx = 0; gbc.gridy = 0;
        painelForm.add(new JLabel("ID:"), gbc);
        txtId = new JTextField(5);
        txtId.setEditable(false);
        gbc.gridx = 1; gbc.gridy = 0;
        painelForm.add(txtId, gbc);

        // Nome
        gbc.gridx = 0; gbc.gridy = 1;
        painelForm.add(new JLabel("Nome:"), gbc);
        txtNome = new JTextField(20);
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 3; // Ocupa 3 colunas
        painelForm.add(txtNome, gbc);

        // Tipo
        gbc.gridx = 0; gbc.gridy = 2;
        painelForm.add(new JLabel("Tipo:"), gbc);
        txtTipo = new JTextField(15);
        gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 1;
        painelForm.add(txtTipo, gbc);

        // Preço
        gbc.gridx = 2; gbc.gridy = 2;
        painelForm.add(new JLabel("Preço:"), gbc);
        txtPreco = new JTextField(10);
        gbc.gridx = 3; gbc.gridy = 2;
        painelForm.add(txtPreco, gbc);

        // Quantidade
        gbc.gridx = 0; gbc.gridy = 3;
        painelForm.add(new JLabel("Qtd:"), gbc);
        txtQuantidade = new JTextField(5);
        gbc.gridx = 1; gbc.gridy = 3;
        painelForm.add(txtQuantidade, gbc);

        // 2. Painel de Botões do Formulário
        JPanel painelBotoesForm = new JPanel();
        btnSalvar = new JButton("Salvar");
        btnLimpar = new JButton("Limpar");
        painelBotoesForm.add(btnSalvar);
        painelBotoesForm.add(btnLimpar);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        painelForm.add(painelBotoesForm, gbc);

        add(painelForm, BorderLayout.NORTH);

        // 3. Painel da Tabela (Centro)
        String[] colunas = {"ID", "Nome", "Tipo", "Preço", "Qtd"};
        tableModel = new DefaultTableModel(colunas, 0) {
             @Override
             public boolean isCellEditable(int row, int column) {
                 return false; // Trava a edição direta na tabela
             }
        };
        tabelaRoupas = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaRoupas);
        add(scrollPane, BorderLayout.CENTER);

        // 4. Painel de Botões de Ação da Tabela (Sul)
        JPanel painelBotoesAcao = new JPanel();
        btnExcluir = new JButton("Excluir Selecionado");
        painelBotoesAcao.add(btnExcluir);
        add(painelBotoesAcao, BorderLayout.SOUTH);

        // --- LÓGICA E EVENTOS ---

        // Carregar dados iniciais
        carregarTabela();

        // Ação: Salvar (Cria ou Atualiza)
        btnSalvar.addActionListener(this::salvarRoupa);

        // Ação: Limpar Formulário
        btnLimpar.addActionListener(e -> limparFormulario());

        // Ação: Excluir
        btnExcluir.addActionListener(this::excluirRoupa);
        
        // Ação: Clicar na tabela para editar
        tabelaRoupas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelaRoupas.getSelectedRow() != -1) {
                preencherFormularioDaTabela();
            }
        });
    }

    private void carregarTabela() {
        // Limpa a tabela
        tableModel.setRowCount(0);
        
        List<Roupa> roupas = roupaService.readAll();
        for (Roupa r : roupas) {
            tableModel.addRow(new Object[]{
                r.getId(),
                r.getNome(),
                r.getTipo(),
                r.getPreco(),
                r.getQuantidade()
            });
        }
    }

    private void salvarRoupa(ActionEvent e) {
        try {
            // Coleta dados do formulário
            String nome = txtNome.getText();
            String tipo = txtTipo.getText();
            double preco = Double.parseDouble(txtPreco.getText());
            int qtd = Integer.parseInt(txtQuantidade.getText());
            String idStr = txtId.getText();

            if (nome.isEmpty() || tipo.isEmpty()) {
                 JOptionPane.showMessageDialog(this, "Nome e Tipo são obrigatórios.", "Erro", JOptionPane.WARNING_MESSAGE);
                 return;
            }

            if (idStr.isEmpty()) {
                // CREATE (Novo)
                Roupa novaRoupa = new Roupa(0, nome, tipo, preco, qtd);
                roupaService.create(novaRoupa);
                JOptionPane.showMessageDialog(this, "Roupa cadastrada com sucesso!");
            } else {
                // UPDATE (Existente)
                int id = Integer.parseInt(idStr);
                Roupa roupaAtualizada = new Roupa(id, nome, tipo, preco, qtd);
                roupaService.update(roupaAtualizada);
                JOptionPane.showMessageDialog(this, "Roupa atualizada com sucesso!");
            }

            // Atualiza a tabela e limpa o formulário
            carregarTabela();
            limparFormulario();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço e Quantidade devem ser números válidos.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirRoupa(ActionEvent e) {
        int linhaSelecionada = tabelaRoupas.getSelectedRow();
        
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma roupa na tabela para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(linhaSelecionada, 0); // Pega o ID da coluna 0

        // Variável 'confirm' declarada corretamente
        int confirm = JOptionPane.showConfirmDialog(this, // <-- CORREÇÃO AQUI
            "Tem certeza que deseja excluir esta roupa?", 
            "Confirmação de Exclusão", 
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) { // <-- CORREÇÃO AQUI
            roupaService.delete(id);
            carregarTabela();
            limparFormulario();
            JOptionPane.showMessageDialog(this, "Roupa excluída com sucesso!");
        }
    }

    private void preencherFormularioDaTabela() {
        int linhaSelecionada = tabelaRoupas.getSelectedRow();
        
        if (linhaSelecionada != -1) {
            txtId.setText(tableModel.getValueAt(linhaSelecionada, 0).toString());
            txtNome.setText(tableModel.getValueAt(linhaSelecionada, 1).toString());
            txtTipo.setText(tableModel.getValueAt(linhaSelecionada, 2).toString());
            txtPreco.setText(tableModel.getValueAt(linhaSelecionada, 3).toString());
            txtQuantidade.setText(tableModel.getValueAt(linhaSelecionada, 4).toString());
        }
    }

    private void limparFormulario() {
        txtId.setText("");
        txtNome.setText("");
        txtTipo.setText("");
        txtPreco.setText("");
        txtQuantidade.setText("");
        tabelaRoupas.clearSelection(); // Limpa a seleção da tabela
    }
}