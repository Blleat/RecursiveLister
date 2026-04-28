import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea displayArea;
    private JButton startBtn;
    private JButton quitBtn;

    public RecursiveLister() {
        // Setup the Main Frame
        setTitle("Recursive File Lister");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // TITLE PANEL (North)
        JLabel titleLabel = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // DISPLAY PANEL (Center)
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Directory Contents"));
        add(scrollPane, BorderLayout.CENTER);

        // CONTROL PANEL (South)
        JPanel controlPanel = new JPanel(new FlowLayout());

        startBtn = new JButton("Start (Select Directory)");
        quitBtn = new JButton("Quit");

        startBtn.addActionListener(e -> chooseDirectoryAndList());
        quitBtn.addActionListener(e -> System.exit(0));

        controlPanel.add(startBtn);
        controlPanel.add(quitBtn);
        add(controlPanel, BorderLayout.SOUTH);
    }

    private void chooseDirectoryAndList() {
        JFileChooser chooser = new JFileChooser();
        // Restrict the user to selecting directories only
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        // Start the chooser in the current project directory to prevent massive scans
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDirectory = chooser.getSelectedFile();
            displayArea.setText(""); // Clear previous results
            displayArea.append("Scanning Directory: " + selectedDirectory.getAbsolutePath() + "\n\n");

            // Kick off the recursive method
            listFilesRecursive(selectedDirectory);

            displayArea.append("\n--- Scan Complete ---");
        }
    }


    private void listFilesRecursive(File dir) {
        // Get all items in the current directory
        File[] files = dir.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    // It's a directory: Print it and recurse deeper
                    displayArea.append("[DIR]  " + file.getAbsolutePath() + "\n");
                    listFilesRecursive(file);
                } else {
                    // It's a file: Terminal condition, just print it
                    displayArea.append("       " + file.getAbsolutePath() + "\n");
                }
            }
        }
    }

    public static void main(String[] args) {
        // Run the GUI thread safely
        SwingUtilities.invokeLater(() -> {
            RecursiveLister app = new RecursiveLister();
            app.setVisible(true);
        });
    }
}