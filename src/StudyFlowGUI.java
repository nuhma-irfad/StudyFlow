
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.time.LocalDate;

public class StudyFlowGUI extends JFrame {

    // Theme colours
    private final Color BACKGROUND = new Color(15, 23, 42);
    private final Color PANEL = new Color(30, 41, 59);
    private final Color ACCENT = new Color(45, 212, 191);
    private final Color WHITE = new Color(241, 245, 249);
    private final Color MUTED = new Color(148, 163, 184);

    // GUI components
    private JTextField nameField;
    private JTextField subjectField;
    private JTextField deadlineField;
    private JComboBox<String> priorityBox;

    private DefaultTableModel tableModel;
    private JLabel countLabel;

    // Connect to existing backend
    private TaskManager manager = new TaskManager();

    public StudyFlowGUI() {

        setTitle("StudyFlow | Student Dashboard");
        setSize(1050, 650);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(20, 20));
        root.setBackground(BACKGROUND);
        root.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("StudyFlow");
        title.setFont(new Font("SansSerif", Font.BOLD, 32));
        title.setForeground(ACCENT);

        JLabel subtitle = new JLabel("YOUR PERSONAL STUDY SPACE");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subtitle.setForeground(MUTED);

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        countLabel = new JLabel("0 TASKS");
        countLabel.setForeground(ACCENT);
        countLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        header.add(heading, BorderLayout.WEST);
        header.add(countLabel, BorderLayout.EAST);

        root.add(header, BorderLayout.NORTH);

        // LEFT INPUT PANEL
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(PANEL);
        form.setBorder(
            BorderFactory.createEmptyBorder(22, 20, 22, 20)
        );
        form.setPreferredSize(new Dimension(280, 0));

        JLabel formTitle = new JLabel("Create a task");
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 21));
        formTitle.setForeground(WHITE);
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(formTitle);
        form.add(Box.createVerticalStrut(25));

        nameField = createField(form, "Task name");
        subjectField = createField(form, "Subject");
        deadlineField = createField(form, "Deadline (YYYY-MM-DD)");

        addLabel(form, "Priority");

        priorityBox = new JComboBox<>(
            new String[]{"High", "Medium", "Low"}
        );

        priorityBox.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 42)
        );
        priorityBox.setBackground(BACKGROUND);
        priorityBox.setForeground(WHITE);
        priorityBox.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );

        form.add(priorityBox);
        form.add(Box.createVerticalStrut(25));

        JButton addButton = createButton(
            "+ Add Task", ACCENT, BACKGROUND
        );

        addButton.addActionListener(e -> addTask());
        form.add(addButton);

        // RIGHT TASK PANEL
        JPanel tablePanel = new JPanel(
            new BorderLayout(10, 15)
        );

        tablePanel.setBackground(PANEL);
        tablePanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel tableTitle = new JLabel("My Tasks");
        tableTitle.setFont(
            new Font("SansSerif", Font.BOLD, 21)
        );
        tableTitle.setForeground(WHITE);

        tablePanel.add(tableTitle, BorderLayout.NORTH);

        // TABLE MODEL
        tableModel = new DefaultTableModel(
            new String[]{
                "TASK", "SUBJECT", "DEADLINE", "PRIORITY", "STATUS"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Load saved tasks
        loadTasksIntoTable();

        JTable taskTable = new JTable(tableModel);

        taskTable.setRowHeight(42);
        taskTable.setFont(
            new Font("SansSerif", Font.PLAIN, 13)
        );
        taskTable.setForeground(WHITE);
        taskTable.setBackground(PANEL);
        taskTable.setGridColor(new Color(51, 65, 85));
        taskTable.setSelectionBackground(
            new Color(51, 65, 85)
        );
        taskTable.setSelectionForeground(ACCENT);
        taskTable.setShowVerticalLines(false);

        taskTable.getTableHeader().setBackground(BACKGROUND);
        taskTable.getTableHeader().setForeground(ACCENT);
        taskTable.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 12)
        );
        taskTable.getTableHeader().setPreferredSize(
            new Dimension(0, 40)
        );

        DefaultTableCellRenderer centerRenderer =
            new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 2; i < 5; i++) {
            taskTable.getColumnModel()
                .getColumn(i)
                .setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(PANEL);

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // ACTION BUTTONS
        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        actions.setOpaque(false);

        JButton completeButton = createButton(
            "Complete", ACCENT, BACKGROUND
        );

        JButton deleteButton = createButton(
            "Delete", new Color(248, 113, 113), BACKGROUND
        );

        // Complete selected task
        completeButton.addActionListener(e -> {

            int row = taskTable.getSelectedRow();

            if (row >= 0) {
                manager.completeTask(row + 1);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(
                    this, "Select a task first."
                );
            }
        });

        // Delete selected task
        deleteButton.addActionListener(e -> {

            int row = taskTable.getSelectedRow();

            if (row >= 0) {
                manager.deleteTask(row + 1);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(
                    this, "Select a task first."
                );
            }
        });

        actions.add(completeButton);
        actions.add(deleteButton);

        tablePanel.add(actions, BorderLayout.SOUTH);

        // COMBINE PANELS
        JPanel content = new JPanel(
            new BorderLayout(20, 0)
        );

        content.setOpaque(false);
        content.add(form, BorderLayout.WEST);
        content.add(tablePanel, BorderLayout.CENTER);

        root.add(content, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
            "Stay organised. Keep progressing."
        );

        footer.setForeground(MUTED);
        footer.setFont(
            new Font("SansSerif", Font.ITALIC, 12)
        );

        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
    }

    // CREATE INPUT FIELDS
    private JTextField createField(
        JPanel panel, String label
    ) {

        addLabel(panel, label);

        JTextField field = new JTextField();

        field.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 42)
        );

        field.setBackground(BACKGROUND);
        field.setForeground(WHITE);
        field.setCaretColor(ACCENT);
        field.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(71, 85, 105)
                ),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
            )
        );

        panel.add(field);
        panel.add(Box.createVerticalStrut(15));

        return field;
    }

    // CREATE LABELS
    private void addLabel(JPanel panel, String text) {

        JLabel label = new JLabel(text);

        label.setForeground(MUTED);
        label.setFont(
            new Font("SansSerif", Font.BOLD, 12)
        );
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(7));
    }

    // CREATE BUTTONS
    private JButton createButton(
        String text, Color bg, Color fg
    ) {

        JButton button = new JButton(text);

        button.setBackground(bg);
        button.setForeground(fg);
        button.setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
        button.setPreferredSize(
            new Dimension(130, 42)
        );

        return button;
    }

    // ADD TASK
    private void addTask() {

        String name = nameField.getText().trim();
        String subject = subjectField.getText().trim();
        String deadline = deadlineField.getText().trim();

        String priority =
            (String) priorityBox.getSelectedItem();

        if (name.isEmpty() ||
            subject.isEmpty() ||
            deadline.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please complete all fields."
            );
            return;
        }

        try {
            LocalDate.parse(deadline);
        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this, "Enter a valid date: YYYY-MM-DD"
            );
            return;
        }

        manager.addTask(
            name, subject, deadline, priority
        );

        refreshTable();

        nameField.setText("");
        subjectField.setText("");
        deadlineField.setText("");
    }

    // LOAD SAVED TASKS
    private void loadTasksIntoTable() {
        refreshTable();
    }

    // REFRESH TABLE
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (StudyTask task : manager.getTasks()) {

            String status = task.isCompleted()
                ? "Completed"
                : "Pending";

            if (!task.isCompleted()) {

                if (LocalDate.parse(task.getDeadline())
                    .isBefore(LocalDate.now())) {

                    status = "OVERDUE";
                }
            }

            tableModel.addRow(new Object[]{
                task.getTaskName(),
                task.getSubject(),
                task.getDeadline(),
                task.getPriority(),
                status
            });
        }

        updateCount();
    }

    // UPDATE TASK COUNTER
    private void updateCount() {

        countLabel.setText(
            tableModel.getRowCount() + " TASKS"
        );
    }

    // APPLICATION ENTRY POINT
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudyFlowGUI app = new StudyFlowGUI();
            app.setVisible(true);

        });
    }
}
