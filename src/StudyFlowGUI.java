
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;

public class StudyFlowGUI extends JFrame {

    private final Color BG = new Color(255, 248, 205); // buttery pastel yellow
    private final Color PANEL = new Color(255, 255, 247); // warm white cards
    private final Color PANEL2 = new Color(255, 224, 235); // soft pink selection
    private final Color TEAL = new Color(232, 184, 91); // lavender accent
    private final Color PURPLE = new Color(244, 166, 198); // pastel pink
    private final Color WHITE = new Color(69, 57, 82);
    private final Color MUTED = new Color(132, 119, 145);

    private final TaskManager manager = new TaskManager();

    private CardLayout cardLayout;
    private JPanel content;
    private DefaultTableModel model;
    private JTable table;

    private JTextField nameField, subjectField, deadlineField, searchField;
    private JComboBox<String> priorityBox, filterBox;

    private JLabel totalValue, completedValue, pendingValue, overdueValue;
    private JLabel welcomeLabel;
    private JProgressBar dashboardProgress;
    private JPanel upcomingTasksPanel;

    private ArrayList<Integer> visibleTaskIndices = new ArrayList<>();

    public StudyFlowGUI() {
        setTitle("StudyFlow | Premium Student Workspace");
        setSize(1200, 780);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);

        root.add(createSidebar(), BorderLayout.WEST);

        content = new JPanel();
        cardLayout = new CardLayout();
        content.setLayout(cardLayout);
        content.setBackground(BG);

        content.add(createDashboard(), "Dashboard");
        content.add(createTasksPage(), "My Tasks");
        content.add(createCalendarPage(), "Calendar");
        content.add(createAnalyticsPage(), "Analytics");
        content.add(createSettingsPage(), "Settings");

        root.add(content, BorderLayout.CENTER);
        setContentPane(root);

        refreshAll();
        showPage("Dashboard");
    }

    // SIDEBAR
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(255, 235, 153));
        sidebar.setBorder(
            BorderFactory.createEmptyBorder(28, 16, 20, 16)
        );
        sidebar.setPreferredSize(new Dimension(225, 0));

        JLabel logo = new JLabel("✦ StudyFlow");
        logo.setForeground(TEAL);
        logo.setFont(new Font("SansSerif", Font.BOLD, 25));
        sidebar.add(logo);

        JLabel version = new JLabel("PREMIUM WORKSPACE");
        version.setForeground(MUTED);
        version.setFont(new Font("SansSerif", Font.BOLD, 9));
        sidebar.add(version);

        sidebar.add(Box.createVerticalStrut(40));

        addNavButton(sidebar, "⌂   Dashboard");
        addNavButton(sidebar, "▤   My Tasks");
        addNavButton(sidebar, "▦   Calendar");
        addNavButton(sidebar, "◈   Analytics");

        sidebar.add(Box.createVerticalGlue());

        addNavButton(sidebar, "⚙   Settings");

        JLabel footer = new JLabel("STUDYFLOW V4.2");
        footer.setForeground(MUTED);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 10));
        sidebar.add(footer);

        return sidebar;
    }

    private void addNavButton(JPanel sidebar, String text) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(195, 46));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBackground(new Color(255, 235, 153));
        button.setForeground(WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(10, 12, 10, 8)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            String page = text.substring(4).trim();
            showPage(page);
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(8));
    }

    private void showPage(String page) {
        cardLayout.show(content, page);
        refreshAll();
    }

    // GENERAL PAGE BUILDER
    private JPanel createPage(String title, String subtitle) {
        JPanel page = new JPanel(new BorderLayout(18, 18));
        page.setBackground(BG);
        page.setBorder(
            BorderFactory.createEmptyBorder(28, 28, 25, 28)
        );

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 29));

        JLabel subLabel = new JLabel(subtitle);
        subLabel.setForeground(MUTED);
        subLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        heading.add(titleLabel);
        heading.add(Box.createVerticalStrut(5));
        heading.add(subLabel);

        page.add(heading, BorderLayout.NORTH);
        return page;
    }

    // DASHBOARD
    private JPanel createDashboard() {
        JPanel page = createPage(
            "Your workspace",
            "A clearer view of your academic progress."
        );

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);

        JPanel welcome = new JPanel(new BorderLayout());
        welcome.setBackground(new Color(255, 229, 238));
        welcome.setBorder(
            BorderFactory.createEmptyBorder(22, 24, 22, 24)
        );

        JPanel welcomeText = new JPanel();
        welcomeText.setOpaque(false);
        welcomeText.setLayout(new BoxLayout(welcomeText, BoxLayout.Y_AXIS));

        welcomeLabel = new JLabel("Welcome back!");
        welcomeLabel.setForeground(TEAL);
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 23));

        JLabel welcomeSub = new JLabel(
            "Make today count. One task at a time."
        );
        welcomeSub.setForeground(MUTED);

        welcomeText.add(welcomeLabel);
        welcomeText.add(Box.createVerticalStrut(8));
        welcomeText.add(welcomeSub);

        JButton goTasks = createButton("Open My Tasks", new Color(244, 166, 198), new Color(69, 57, 82));
        goTasks.setPreferredSize(new Dimension(150, 42));
        goTasks.setMinimumSize(new Dimension(150, 42));
        goTasks.addActionListener(e -> showPage("My Tasks"));

        JPanel buttonHolder = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttonHolder.setOpaque(false);
        buttonHolder.add(goTasks);

        welcome.add(welcomeText, BorderLayout.WEST);
        welcome.add(buttonHolder, BorderLayout.EAST);

        body.add(welcome);
        body.add(Box.createVerticalStrut(20));

        JPanel stats = new JPanel(new GridLayout(1, 4, 12, 0));
        stats.setOpaque(false);

        totalValue = addStat(stats, "TOTAL TASKS", TEAL);
        completedValue = addStat(stats, "COMPLETED", new Color(91, 190, 139));
        pendingValue = addStat(stats, "PENDING", new Color(224, 166, 91));
        overdueValue = addStat(stats, "OVERDUE", new Color(239, 139, 174));

        body.add(stats);
        body.add(Box.createVerticalStrut(20));

        JPanel lower = new JPanel(new GridLayout(1, 2, 15, 0));
        lower.setOpaque(false);

        JPanel progress = createInfoPanel("Your progress");
        progress.setLayout(new BoxLayout(progress, BoxLayout.Y_AXIS));

        JLabel progressText = new JLabel("Task completion rate");
        progressText.setForeground(MUTED);
        progress.add(progressText);
        progress.add(Box.createVerticalStrut(14));

        dashboardProgress = new JProgressBar(0, 100);
        dashboardProgress.setStringPainted(true);
        dashboardProgress.setForeground(new Color(232, 184, 91));
        dashboardProgress.setBackground(new Color(255, 239, 177));
        dashboardProgress.setPreferredSize(new Dimension(300, 24));
        dashboardProgress.setBorder(BorderFactory.createEmptyBorder());
        progress.add(dashboardProgress);

        JPanel upcoming = createInfoPanel("Upcoming deadlines");
        upcoming.setLayout(new BoxLayout(upcoming, BoxLayout.Y_AXIS));
        upcomingTasksPanel = upcoming;
        JLabel upcomingText = new JLabel("Your next pending tasks");
        upcomingText.setForeground(MUTED);
        upcoming.add(upcomingText);
        upcoming.add(Box.createVerticalStrut(8));

        lower.add(progress);
        lower.add(upcoming);

        body.add(lower);

        page.add(body, BorderLayout.CENTER);

        // Store references for refreshing
        page.putClientProperty("progressBar", dashboardProgress);
        page.putClientProperty("upcomingPanel", upcomingTasksPanel);

        return page;
    }

    private JLabel addStat(JPanel parent, String title, Color color) {
        JPanel card = createInfoPanel(title);
        JLabel value = new JLabel("0");
        value.setFont(new Font("SansSerif", Font.BOLD, 30));
        value.setForeground(color);
        card.add(value);
        parent.add(card);
        return value;
    }

    private JPanel createInfoPanel(String title) {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL);
        panel.setBorder(
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        );
        panel.setLayout(new BorderLayout(5, 12));

        JLabel label = new JLabel(title);
        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));

        panel.add(label, BorderLayout.NORTH);
        return panel;
    }

    // TASK PAGE
    private JPanel createTasksPage() {
        JPanel page = createPage(
            "My Tasks",
            "Organise your assignments, projects and study goals."
        );

        JPanel body = new JPanel(new BorderLayout(12, 12));
        body.setOpaque(false);

        JPanel form = new JPanel(new GridLayout(2, 4, 10, 8));
        form.setBackground(PANEL);
        form.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        nameField = new JTextField();
        subjectField = new JTextField();
        deadlineField = new JTextField();

        priorityBox = new JComboBox<>(
            new String[]{"High", "Medium", "Low"}
        );

        styleInput(nameField);
        styleInput(subjectField);
        styleInput(deadlineField);
        styleCombo(priorityBox);

        form.add(createFieldPanel("Task name", nameField));
        form.add(createFieldPanel("Subject", subjectField));
        form.add(createFieldPanel("Deadline (YYYY-MM-DD)", deadlineField));
        form.add(createFieldPanel("Priority", priorityBox));

        JButton add = createButton("+ Add Task", new Color(244, 166, 198), WHITE);
        add.addActionListener(e -> addTask());

        form.add(add);
        form.add(new JLabel());
        form.add(new JLabel());
        form.add(new JLabel());

        body.add(form, BorderLayout.NORTH);

        JPanel tableArea = new JPanel(new BorderLayout(10, 10));
        tableArea.setOpaque(false);

        JPanel toolbar = new JPanel(new BorderLayout(10, 0));
        toolbar.setOpaque(false);

        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(240, 36));
        searchField.setToolTipText("Search tasks");
        styleInput(searchField);

        filterBox = new JComboBox<>(
            new String[]{"All Tasks", "Pending", "Completed", "Overdue"}
        );
        styleCombo(filterBox);

        toolbar.add(searchField, BorderLayout.CENTER);
        toolbar.add(filterBox, BorderLayout.EAST);

        tableArea.add(toolbar, BorderLayout.NORTH);

        model = new DefaultTableModel(
            new String[]{"TASK", "SUBJECT", "DEADLINE", "PRIORITY", "STATUS"}, 0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(39);
        table.setBackground(PANEL);
        table.setForeground(WHITE);
        table.setSelectionBackground(PANEL2);
        table.setSelectionForeground(TEAL);
        table.setGridColor(new Color(246, 202, 218));
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));

        table.getTableHeader().setBackground(new Color(255, 239, 177));
        table.getTableHeader().setForeground(TEAL);
        table.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 12)
        );

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(PANEL);

        tableArea.add(scroll, BorderLayout.CENTER);

        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 8, 0)
        );
        actions.setOpaque(false);

        JButton complete = createButton("Complete", new Color(139, 205, 166), new Color(48, 83, 65));
        JButton delete = createButton(
            "Delete", new Color(239, 139, 174), WHITE
        );

        complete.addActionListener(e -> completeTask());
        delete.addActionListener(e -> deleteTask());

        actions.add(complete);
        actions.add(delete);

        tableArea.add(actions, BorderLayout.SOUTH);
        body.add(tableArea, BorderLayout.CENTER);

        page.add(body, BorderLayout.CENTER);

        searchField.getDocument().addDocumentListener(
            new DocumentListener() {
                public void insertUpdate(DocumentEvent e) {
                    refreshTaskTable();
                }
                public void removeUpdate(DocumentEvent e) {
                    refreshTaskTable();
                }
                public void changedUpdate(DocumentEvent e) {
                    refreshTaskTable();
                }
            }
        );

        filterBox.addActionListener(e -> refreshTaskTable());

        return page;
    }

    private JPanel createFieldPanel(String title, JComponent field) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);

        JLabel label = new JLabel(title);
        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.BOLD, 11));

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private void styleInput(JTextField field) {
        field.setBackground(Color.WHITE);
        field.setForeground(WHITE);
        field.setCaretColor(TEAL);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(244, 190, 210)),
                BorderFactory.createEmptyBorder(7, 9, 7, 9)
            )
        );
    }

    private void styleCombo(JComboBox<String> box) {
        box.setBackground(Color.WHITE);
        box.setForeground(WHITE);
        box.setFont(new Font("SansSerif", Font.PLAIN, 13));
    }

    // CALENDAR
    private JPanel createCalendarPage() {
        JPanel page = createPage(
            "Calendar",
            "See your upcoming academic deadlines."
        );

        JPanel calendar = createInfoPanel("Upcoming tasks");
        calendar.setLayout(new BoxLayout(calendar, BoxLayout.Y_AXIS));

        page.add(calendar, BorderLayout.CENTER);
        page.putClientProperty("calendarPanel", calendar);

        return page;
    }

    // ANALYTICS
    private JPanel createAnalyticsPage() {
        JPanel page = createPage(
            "Analytics",
            "Understand your progress and productivity."
        );

        JPanel body = new JPanel(new GridLayout(2, 2, 15, 15));
        body.setOpaque(false);

        body.add(createInfoPanel("Total tasks"));
        body.add(createInfoPanel("Completed tasks"));
        body.add(createInfoPanel("Pending tasks"));
        body.add(createInfoPanel("Overdue tasks"));

        page.add(body, BorderLayout.CENTER);
        page.putClientProperty("analyticsPanel", body);

        return page;
    }

    // SETTINGS
    private JPanel createSettingsPage() {
        JPanel page = createPage(
            "Settings",
            "StudyFlow application information."
        );

        JPanel info = createInfoPanel("About StudyFlow");
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        JLabel app = new JLabel("StudyFlow Premium Edition");
        app.setForeground(TEAL);
        app.setFont(new Font("SansSerif", Font.BOLD, 22));

        JLabel description = new JLabel(
            "A Java desktop productivity application for students."
        );
        description.setForeground(WHITE);

        JLabel technology = new JLabel(
            "Built with Java, Swing, OOP and file serialization."
        );
        technology.setForeground(MUTED);

        info.add(app);
        info.add(Box.createVerticalStrut(15));
        info.add(description);
        info.add(Box.createVerticalStrut(10));
        info.add(technology);

        page.add(info, BorderLayout.CENTER);
        return page;
    }

    // BUTTON
    private JButton createButton(String text, Color bg, Color fg) {
        JButton button = new JButton(text);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(125, 38));
        return button;
    }

    // ADD TASK
    private void addTask() {
        String name = nameField.getText().trim();
        String subject = subjectField.getText().trim();
        String date = deadlineField.getText().trim();
        String priority = (String) priorityBox.getSelectedItem();

        if (name.isEmpty() || subject.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please complete all task fields."
            );
            return;
        }

        try {
            LocalDate.parse(date);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid date in YYYY-MM-DD format."
            );
            return;
        }

        manager.addTask(name, subject, date, priority);

        nameField.setText("");
        subjectField.setText("");
        deadlineField.setText("");

        refreshAll();
        JOptionPane.showMessageDialog(this, "Task added successfully!");
    }

    // TASK FILTERING AND SEARCH
    private void refreshTaskTable() {
        if (model == null) return;

        model.setRowCount(0);
        visibleTaskIndices.clear();

        String search = searchField.getText().trim().toLowerCase();
        String filter = (String) filterBox.getSelectedItem();

        for (int i = 0; i < manager.getTasks().size(); i++) {
            StudyTask task = manager.getTasks().get(i);

            boolean overdue = isOverdue(task);
            String status = task.isCompleted()
                ? "Completed"
                : overdue ? "OVERDUE" : "Pending";

            boolean filterMatch =
                filter.equals("All Tasks")
                || (filter.equals("Completed") && task.isCompleted())
                || (filter.equals("Pending")
                    && !task.isCompleted() && !overdue)
                || (filter.equals("Overdue") && overdue);

            boolean searchMatch =
                task.getTaskName().toLowerCase().contains(search)
                || task.getSubject().toLowerCase().contains(search);

            if (filterMatch && searchMatch) {
                visibleTaskIndices.add(i);

                model.addRow(new Object[]{
                    task.getTaskName(),
                    task.getSubject(),
                    task.getDeadline(),
                    task.getPriority(),
                    status
                });
            }
        }
    }

    private boolean isOverdue(StudyTask task) {
        if (task.isCompleted()) return false;

        try {
            return LocalDate.parse(task.getDeadline())
                .isBefore(LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }

    private int selectedBackendIndex() {
        int row = table.getSelectedRow();
        if (row < 0) return -1;

        int modelRow = table.convertRowIndexToModel(row);
        return visibleTaskIndices.get(modelRow);
    }

    // COMPLETE TASK
    private void completeTask() {
        int index = selectedBackendIndex();

        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Select a task first.");
            return;
        }

        if (manager.getTasks().get(index).isCompleted()) {
            JOptionPane.showMessageDialog(this, "Already completed.");
            return;
        }

        manager.completeTask(index + 1);
        refreshAll();
    }

    // DELETE TASK
    private void deleteTask() {
        int index = selectedBackendIndex();

        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Select a task first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Delete this task permanently?",
            "Confirm deletion",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            manager.deleteTask(index + 1);
            refreshAll();
        }
    }

    // REFRESH EVERYTHING
    private void refreshAll() {
        refreshTaskTable();
        refreshStatistics();
        refreshCalendar();
    }

    private void refreshStatistics() {
        if (totalValue == null) return;

        int total = manager.getTasks().size();
        int completed = 0;
        int pending = 0;
        int overdue = 0;

        for (StudyTask task : manager.getTasks()) {
            if (task.isCompleted()) completed++;
            else if (isOverdue(task)) overdue++;
            else pending++;
        }

        totalValue.setText(String.valueOf(total));
        completedValue.setText(String.valueOf(completed));
        pendingValue.setText(String.valueOf(pending));
        overdueValue.setText(String.valueOf(overdue));

        if (dashboardProgress != null) {
            int rate = total == 0 ? 0 : (int) Math.round(completed * 100.0 / total);
            dashboardProgress.setValue(rate);
            dashboardProgress.setString(rate + "% completed");
        }
        refreshUpcomingTasks();
    }

    private void refreshUpcomingTasks() {
        if (upcomingTasksPanel == null) return;

        // Keep the heading and replace only the task entries.
        while (upcomingTasksPanel.getComponentCount() > 2) {
            upcomingTasksPanel.remove(2);
        }

        ArrayList<StudyTask> upcoming = new ArrayList<>();
        for (StudyTask task : manager.getTasks()) {
            if (!task.isCompleted()) upcoming.add(task);
        }
        upcoming.sort((a, b) -> a.getDeadline().compareTo(b.getDeadline()));

        if (upcoming.isEmpty()) {
            JLabel empty = new JLabel("No upcoming tasks yet.");
            empty.setForeground(MUTED);
            upcomingTasksPanel.add(empty);
        } else {
            int count = Math.min(3, upcoming.size());
            for (int i = 0; i < count; i++) {
                StudyTask task = upcoming.get(i);
                JLabel item = new JLabel("•  " + task.getDeadline() + "   " + task.getTaskName());
                item.setForeground(WHITE);
                item.setFont(new Font("SansSerif", Font.PLAIN, 12));
                item.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
                upcomingTasksPanel.add(item);
            }
        }
        upcomingTasksPanel.revalidate();
        upcomingTasksPanel.repaint();
    }

    private void refreshCalendar() {
        // Calendar page is refreshed when opened.
        Component[] pages = content.getComponents();

        for (Component component : pages) {
            if (component instanceof JPanel page
                && page.getClientProperty("calendarPanel") instanceof JPanel panel) {

                panel.removeAll();

                ArrayList<StudyTask> upcoming = new ArrayList<>();

                for (StudyTask task : manager.getTasks()) {
                    if (!task.isCompleted()) upcoming.add(task);
                }

                upcoming.sort((a, b) ->
                    a.getDeadline().compareTo(b.getDeadline())
                );

                if (upcoming.isEmpty()) {
                    addCalendarLabel(panel, "No pending deadlines.");
                } else {
                    for (StudyTask task : upcoming) {
                        addCalendarLabel(
                            panel,
                            task.getDeadline() + "   |   "
                            + task.getTaskName() + "   |   "
                            + task.getPriority()
                        );
                    }
                }

                panel.revalidate();
                panel.repaint();
            }
        }
    }

    private void addCalendarLabel(JPanel panel, String text) {
        JLabel label = new JLabel(text);
        label.setForeground(WHITE);
        label.setBorder(
            BorderFactory.createEmptyBorder(8, 0, 8, 0)
        );
        panel.add(label);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudyFlowGUI app = new StudyFlowGUI();
            app.setVisible(true);
        });
    }
}
