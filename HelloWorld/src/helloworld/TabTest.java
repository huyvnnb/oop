/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helloworld;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author ASUS
 */
public class TabTest {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TabTest().createUI();
        });
    }

    private void createUI() {
        // Tạo JFrame
        JFrame frame = new JFrame("Vi du JTabbedPane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Tạo JTabbedPane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Tab 1
        JPanel tab1 = new JPanel();
        tab1.add(new JLabel("Noi dung tab 1"));
        tabbedPane.addTab("Tab 1", tab1);

        // Tab 2
        JPanel tab2 = new JPanel();
        tab2.add(new JLabel("Noi dung tab 2"));
        tabbedPane.addTab("Tab 2", tab2);

        // Tab 3
        JPanel tab3 = new JPanel();
        tab3.add(new JLabel("Noi dung tab 3"));
        tabbedPane.addTab("Tab 3", tab3);

        // Thêm vào frame
        frame.add(tabbedPane);
        frame.setLocationRelativeTo(null); // căn giữa màn hình
        frame.setVisible(true);
    }
}
