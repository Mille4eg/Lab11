import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea output;

    public RecursiveLister() {

        setTitle("Pink Recursive File Lister ♡");
        setSize(700, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // main
        getContentPane().setBackground(new Color(255, 225, 235)); // soft pastel pink
        setLayout(new BorderLayout());

        JLabel title = new JLabel("♡ Recursive File Lister ♡", SwingConstants.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 26));
        title.setForeground(new Color(180, 70, 120)); // darker pink text
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(title, BorderLayout.NORTH);

        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Poppins", Font.PLAIN, 14));
        output.setBackground(new Color(255, 240, 245)); // cotton-candy pink
        output.setForeground(new Color(130, 60, 100));
        output.setBorder(BorderFactory.createLineBorder(new Color(255, 180, 200), 2, true));

        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(255, 180, 200), 3, true));
        add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 225, 235));

        JButton startButton = new JButton("Start ♡");
        JButton quitButton = new JButton("Quit");

        startButton.setBackground(new Color(255, 190, 210));
        startButton.setForeground(new Color(120, 40, 80));
        startButton.setFont(new Font("Poppins", Font.BOLD, 14));
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createLineBorder(new Color(255, 150, 180), 2, true));

        quitButton.setBackground(new Color(255, 190, 210));
        quitButton.setForeground(new Color(120, 40, 80));
        quitButton.setFont(new Font("Poppins", Font.BOLD, 14));
        quitButton.setFocusPainted(false);
        quitButton.setBorder(BorderFactory.createLineBorder(new Color(255, 150, 180), 2, true));

        panel.add(startButton);
        panel.add(quitButton);
        add(panel, BorderLayout.SOUTH);

        // BUTTTTTONNNNS
        startButton.addActionListener((ActionEvent e) -> openDirectoryChooser());
        quitButton.addActionListener((ActionEvent e) -> System.exit(0));
    }

    private void openDirectoryChooser() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File dir = chooser.getSelectedFile();
            output.setText("");
            listRecursive(dir);
        }
    }

    private void listRecursive(File dir) {
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }

        for (File f : files) {
            output.append(f.getAbsolutePath() + "\n");

            if (f.isDirectory()) {
                listRecursive(f);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RecursiveLister app = new RecursiveLister();
            app.setVisible(true);
        });
    }
}
