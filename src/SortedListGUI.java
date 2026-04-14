import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SortedListGUI extends JFrame {

    private final SortedList sortedList = new SortedList();

    // Input
    private JTextField addField;
    private JTextField searchField;

    // Output
    private JTextArea  outputArea;
    public SortedListGUI() {
        super("Sorted Array List – Lab 10");
        buildUI();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void buildUI() {
        setLayout(new BorderLayout(8, 8));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        addPanel.add(new JLabel("Add String:"));
        addField = new JTextField(18);
        addPanel.add(addField);
        JButton addBtn = new JButton("Add");
        addPanel.add(addBtn);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        searchPanel.add(new JLabel("Search:   "));
        searchField = new JTextField(18);
        searchPanel.add(searchField);
        JButton searchBtn = new JButton("Search");
        searchPanel.add(searchBtn);

        JPanel inputArea = new JPanel(new GridLayout(2, 1, 4, 8));
        inputArea.add(addPanel);
        inputArea.add(searchPanel);
        add(inputArea, BorderLayout.NORTH);

        outputArea = new JTextArea(18, 40);
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        outputArea.setLineWrap(false);
        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Operations Log"));
        add(scroll, BorderLayout.CENTER);

        JButton clearBtn = new JButton("Clear List");
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        southPanel.add(clearBtn);
        add(southPanel, BorderLayout.SOUTH);

        ActionListener addAction = e -> handleAdd();
        addBtn.addActionListener(addAction);
        addField.addActionListener(addAction);

        ActionListener searchAction = e -> handleSearch();
        searchBtn.addActionListener(searchAction);
        searchField.addActionListener(searchAction);

        clearBtn.addActionListener(e -> handleClear());
    }

    private void handleAdd() {
        String text = addField.getText().trim();
        if (text.isEmpty()) {
            showMessage("Please enter a string to add.");
            return;
        }
        sortedList.add(text);
        addField.setText("");
        appendLine("Added: \"" + text + "\"");
        appendLine("List (" + sortedList.size() + " element"
                + (sortedList.size() == 1 ? "" : "s") + "):");
        appendLine(sortedList.toString());
        addField.requestFocus();
    }

    private void handleSearch() {
        if (sortedList.size() == 0) {
            showMessage("The list is empty. Add some strings first.");
            return;
        }
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            showMessage("Please enter a string to search for.");
            return;
        }
        SortedList.SearchResult result = sortedList.search(text);
        appendLine("--- Search for \"" + text + "\" ---");
        appendLine(result.toString());
        appendLine("");
        searchField.setText("");
        searchField.requestFocus();
    }

    private void handleClear() {
        sortedList.clear();
        outputArea.setText("List cleared. Ready for new input.\n");
    }

    private void appendLine(String text) {
        outputArea.append(text + "\n");
        outputArea.setCaretPosition(outputArea.getDocument().getLength());
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SortedListGUI::new);
    }
}