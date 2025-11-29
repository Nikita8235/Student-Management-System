import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class StudentManagementGUI extends JFrame {

    private JTextField txtId, txtName, txtAge, txtPhone, txtEmail,
            txtCourse, txtBranch, txtSemester, txtMarks;
    private JTextArea txtAddress;
    private JComboBox<String> cmbGender;

    private JButton btnAdd, btnUpdate, btnDelete, btnSearch, btnLoadAll, btnClear;
    private JTable table;
    private DefaultTableModel tableModel;

    private StudentDAO dao = new StudentDAO();

    public StudentManagementGUI() {
        setTitle("Student Management System (Detailed) - JDBC + Swing");
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        // Form Panel (left)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        // ID
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("ID:"), gbc);
        txtId = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtId, gbc);

        // Name
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Name:"), gbc);
        txtName = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtName, gbc);

        // Age
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Age:"), gbc);
        txtAge = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtAge, gbc);

        // Gender
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Gender:"), gbc);
        cmbGender = new JComboBox<>(new String[]{"Male","Female","Other"});
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(cmbGender, gbc);

        // Phone
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Phone:"), gbc);
        txtPhone = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtPhone, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Email:"), gbc);
        txtEmail = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtEmail, gbc);

        // Course
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Course:"), gbc);
        txtCourse = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtCourse, gbc);

        // Branch
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Branch:"), gbc);
        txtBranch = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtBranch, gbc);

        // Semester
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Semester:"), gbc);
        txtSemester = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtSemester, gbc);

        // Marks
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Marks:"), gbc);
        txtMarks = new JTextField();
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(txtMarks, gbc);

        // Address
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Address:"), gbc);
        txtAddress = new JTextArea(3,20);
        JScrollPane addrScroll = new JScrollPane(txtAddress);
        gbc.gridx = 1; gbc.gridy = row++;
        formPanel.add(addrScroll, gbc);

        btnClear = new JButton("Clear Fields");
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(btnClear, gbc);

        add(formPanel, BorderLayout.WEST);

        // Table panel
        tableModel = new DefaultTableModel(new Object[]{
                "ID","Name","Age","Gender","Phone","Email","Address","Course","Branch","Semester","Marks"
        }, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student Records"));
        add(scrollPane, BorderLayout.CENTER);

        // Buttons bottom
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search by ID");
        btnLoadAll = new JButton("Load All");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnLoadAll);

        add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        btnAdd.addActionListener(e -> addStudent());
        btnLoadAll.addActionListener(e -> loadAllStudents());
        btnSearch.addActionListener(e -> searchStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnClear.addActionListener(e -> clearFields());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    txtId.setText(tableModel.getValueAt(r,0).toString());
                    txtName.setText(tableModel.getValueAt(r,1).toString());
                    txtAge.setText(tableModel.getValueAt(r,2).toString());
                    cmbGender.setSelectedItem(tableModel.getValueAt(r,3).toString());
                    txtPhone.setText(tableModel.getValueAt(r,4).toString());
                    txtEmail.setText(tableModel.getValueAt(r,5).toString());
                    txtAddress.setText(tableModel.getValueAt(r,6).toString());
                    txtCourse.setText(tableModel.getValueAt(r,7).toString());
                    txtBranch.setText(tableModel.getValueAt(r,8).toString());
                    txtSemester.setText(tableModel.getValueAt(r,9).toString());
                    txtMarks.setText(tableModel.getValueAt(r,10).toString());
                }
            }
        });

        loadAllStudents();
    }

    private Student readStudentFromForm() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name required");
                return null;
            }
            int age = Integer.parseInt(txtAge.getText().trim());
            String gender = cmbGender.getSelectedItem().toString();
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();
            String address = txtAddress.getText().trim();
            String course = txtCourse.getText().trim();
            String branch = txtBranch.getText().trim();
            int semester = Integer.parseInt(txtSemester.getText().trim());
            int marks = Integer.parseInt(txtMarks.getText().trim());

            return new Student(id, name, age, gender, phone, email,
                    address, course, branch, semester, marks);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID, Age, Semester, Marks must be numeric");
            return null;
        }
    }

    private void addStudent() {
        Student s = readStudentFromForm();
        if (s == null) return;
        dao.addStudent(s);
        loadAllStudents();
        clearFields();
        JOptionPane.showMessageDialog(this, "Student added.");
    }

    private void loadAllStudents() {
        List<Student> list = dao.getAllStudents();
        tableModel.setRowCount(0);
        for (Student s : list) {
            tableModel.addRow(new Object[]{
                    s.getId(), s.getName(), s.getAge(), s.getGender(),
                    s.getPhone(), s.getEmail(), s.getAddress(),
                    s.getCourse(), s.getBranch(), s.getSemester(), s.getMarks()
            });
        }
    }

    private void searchStudent() {
        String input = JOptionPane.showInputDialog(this, "Enter Student ID:");
        if (input == null) return;
        try {
            int id = Integer.parseInt(input.trim());
            Student s = dao.getStudentById(id);
            if (s != null) {
                tableModel.setRowCount(0);
                tableModel.addRow(new Object[]{
                        s.getId(), s.getName(), s.getAge(), s.getGender(),
                        s.getPhone(), s.getEmail(), s.getAddress(),
                        s.getCourse(), s.getBranch(), s.getSemester(), s.getMarks()
                });
                txtId.setText(String.valueOf(s.getId()));
                txtName.setText(s.getName());
                txtAge.setText(String.valueOf(s.getAge()));
                cmbGender.setSelectedItem(s.getGender());
                txtPhone.setText(s.getPhone());
                txtEmail.setText(s.getEmail());
                txtAddress.setText(s.getAddress());
                txtCourse.setText(s.getCourse());
                txtBranch.setText(s.getBranch());
                txtSemester.setText(String.valueOf(s.getSemester()));
                txtMarks.setText(String.valueOf(s.getMarks()));
            } else {
                JOptionPane.showMessageDialog(this, "Not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID!");
        }
    }

    private void deleteStudent() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            int ok = JOptionPane.showConfirmDialog(this, "Delete ID " + id + " ?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) {
                boolean del = dao.deleteStudent(id);
                if (del) {
                    JOptionPane.showMessageDialog(this, "Deleted.");
                    loadAllStudents();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Delete failed.");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid ID.");
        }
    }

    private void updateStudent() {
        Student s = readStudentFromForm();
        if (s == null) return;
        boolean updated = dao.updateStudent(s);
        if (updated) {
            JOptionPane.showMessageDialog(this, "Updated.");
            loadAllStudents();
        } else {
            JOptionPane.showMessageDialog(this, "Update failed or ID not present.");
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtAge.setText("");
        cmbGender.setSelectedIndex(0);
        txtPhone.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        txtCourse.setText("");
        txtBranch.setText("");
        txtSemester.setText("");
        txtMarks.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementGUI().setVisible(true));
    }
}