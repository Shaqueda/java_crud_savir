package com.sualoja.main;

import com.sualoja.view.LoginFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        // Garante que a interface gráfica seja executada na "Event Dispatch Thread" (EDT)
        // Isso é uma boa prática para evitar problemas de concorrência no Swing
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}