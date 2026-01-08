
import javax.swing.*;
import java.awt.*;
import java.sql.*;

class Welcome extends JFrame{
    Welcome(){
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("STUDENT MANAGEMENT");
        JLabel welcome=new JLabel("WELCOME!!");
        welcome.setFont(new Font("TIMES NEW ROMAN",Font.BOLD,30));
        welcome.setBounds(80,50,200,40);
        JLabel label=new JLabel("  CHOOSE YOUR LOGIN");

        JButton student=new JButton("STUDENT");
        JButton employee=new JButton("EMPLOYEE");
        student.setBounds(100,150,150,30);
        employee.setBounds(100,200,150,30);
        label.setBounds(100,100,200,40);
        student.addActionListener(e->new StudentLoginFrame());

        employee.addActionListener(e-> new EmployeeLogin());
        add(employee);
        add(student);
        add(label);
        add(welcome);
        setLocationRelativeTo(null);
        setLayout(null);
        setVisible(true);
    }
}

class StudentLoginFrame extends JFrame {
    final String DB_URL = "jdbc:mysql://localhost:3306/students";
    final String DB_USERNAME = "root";
    final String DB_PASSWORD = "Root";
    static JTextField userField;
    JPasswordField passField;

    void createTable() {
        try {
            Connection con = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            Statement stmt = con.createStatement();
            String sqlusers = "CREATE TABLE IF NOT EXISTS data (" +
                    "name VARCHAR(50) , " +
                    "rollnumber INT UNIQUE , " +
                    "email VARCHAR(50) UNIQUE PRIMARY KEY, " +
                    "password VARCHAR(50), " +
                    "mobile BIGINT , " +
                    "branch VARCHAR(50)," +
                    "stay VARCHAR(50), " +
                    "CONSTRAINT email_checkk CHECK (email LIKE '%@college.com'), " +
                    "CONSTRAINT mobile_checkkk CHECK (mobile BETWEEN 1000000000 AND 9999999999)" +
                    ");";
            stmt.execute(sqlusers);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error initializing database: " + e.getMessage());
        }
    }
    StudentLoginFrame() {
        setTitle("Student Management");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel loginlabel = new JLabel("STUDENT LOGIN");
        loginlabel.setBounds(100, 20, 150, 20);
        loginlabel.setFont(new Font("TIMES NEW ROMAN",Font.BOLD,15));
        JLabel userLabel = new JLabel("e-mail:");
        userLabel.setBounds(50, 50, 100, 30);
        userField = new JTextField();
        userField.setBounds(150, 50, 150, 30);
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 30);
        passField = new JPasswordField();
        passField.setBounds(150, 100, 150, 30);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100, 150, 150, 30);
        loginButton.addActionListener(e -> {
            String email = userField.getText();
            String password = new String(passField.getPassword());
            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled in.");
                clear();
                return;
            }
            if (validateCredentials(email, password)) {
                new Data();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials. Please try again.");
                clear();
            }
        });
        JButton registerButton = new JButton("New Student ?");
       registerButton.setBounds(100, 200, 150, 30);
        registerButton.addActionListener(e -> new RegisterFrame());
        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(loginButton);
        add(registerButton);
        createTable();
        add(loginlabel);
        setVisible(true);setLocationRelativeTo(null);

    }

    void clear() {
        userField.setText("");
        passField.setText("");
    }

    boolean validateCredentials(String username, String password) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM data WHERE email = ? AND password = ?")) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            return false;
        }
    }
}

class EmployeeLogin extends JFrame {
    final String DB_URL = "jdbc:mysql://localhost:3306/students";
    final String DB_USERNAME = "root";
    final String DB_PASSWORD = "Root";
    JTextField userField;
    JPasswordField passField;
    void createTable() {
        try {
            Connection con = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            Statement stmt = con.createStatement();
            String sqlusers= "CREATE TABLE IF NOT EXISTS employee (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(50) , " +
                    "mobile BIGINT UNIQUE, "+
                    "email VARCHAR(50) UNIQUE, " +
                    "Qualification VARCHAR(100), "+
                    "username VARCHAR(50) UNIQUE,"+
                    "password VARCHAR(50) ,"+
                    "CONSTRAINT email_checke CHECK (email LIKE '%@google.com'), " +
                    "CONSTRAINT mobile_checke CHECK (mobile BETWEEN 1000000000 AND 9999999999)" +
                    ");";
            stmt.execute(sqlusers);
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(this, "Error initializing database: " + e.getMessage());
        }
    }
    EmployeeLogin() {
        setTitle("Student Management System");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel loginlabel=new JLabel("EMPLOYEE LOGIN");
        loginlabel.setBounds(100,20,200,20);
        loginlabel.setFont(new Font("TIMES NEW ROMAN",Font.BOLD,15));
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50,50,100,30);
        userField = new JTextField();
        userField.setBounds(150,50,100,30);
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50,100,100,30);
        passField = new JPasswordField();
        passField.setBounds(150,100,100,30);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100,150,100,30);
        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            if (username.isEmpty() || password.isEmpty())
            {
                JOptionPane.showMessageDialog(this, "All fields must be filled in.");
                clear();
                return;
            }
            if (validateCredentials(username, password))
            {
                new StudentManagement();
                dispose();
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Invalid credentials. Please try again.");
                clear();
            }});
        add(userLabel);add(userField);add(passLabel);add(passField);add(loginButton);
        createTable();
        setLocationRelativeTo(null);
        add(loginlabel);
        setVisible(true);
    }
    void clear()
    {
        userField.setText("");
        passField.setText("");
    }

    boolean validateCredentials(String username, String password)
    {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM employee WHERE username = ? AND password = ?"))
        {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        }
        catch (SQLException e)
        {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            return false;
        }
    }
}

class RegisterFrame extends JFrame {
    final String DB_URL = "jdbc:mysql://localhost:3306/students";
    final String DB_USERNAME = "root";
    final String DB_PASSWORD = "Root";

    JPasswordField passField;
    JTextField nameField,rollField,mobileField, getEmailfield;
    Choice c, stayField;

    RegisterFrame() {
        setTitle("Student Management System");
        setSize(470, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);

        JLabel registerlabel = new JLabel("STUDENT FORM");
        registerlabel.setBounds(140, 50, 200, 20);
        registerlabel.setFont(new Font("TIMES NEW ROMAN",Font.BOLD,15));
        JLabel note2=new JLabel("Aready have an account?");
        note2.setBounds(80,510,180,30);
        note2.setFont(new Font("TIMES NEW ROMAN",Font.BOLD,15));
        JButton b=new JButton("Login");
        b.setBounds(255,518,70,15);
        b.addActionListener(e->new StudentLoginFrame());

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();
        nameLabel.setBounds(60, 110, 100, 30);
        nameField.setBounds(180, 110, 200, 30);
        rollField=new JTextField();

        JLabel courseLabel = new JLabel("Branch:");
        c = new Choice();
        c.add("");
        c.add("CSE");
        c.add("CSD");
        c.add("CSM");
        c.add("AIDS");
        c.add("CHEM");
        c.add("MECH");
        c.add("PHE");
        c.add("ECE");
        c.add("EEE");
        c.add("CSBS");
        courseLabel.setBounds(60, 160, 100, 40);
        c.setBounds(180, 160, 200, 30);

        JLabel mobileLabel = new JLabel("Mobile:");
        mobileField = new JTextField();
        mobileLabel.setBounds(60, 210, 100, 30);
        mobileField.setBounds(180, 210, 200, 30);

        JLabel staylabel = new JLabel("Stay type:");
        staylabel.setBounds(60, 260, 100, 30);
        stayField = new Choice();
        stayField.add("");
        stayField.add("HOSTELER");
        stayField.add("DAYSCHOLAR");
        stayField.setBounds(180, 260, 200, 30);

        JLabel emaillabel = new JLabel("E-mail:");
        getEmailfield = new JTextField();
        emaillabel.setBounds(60, 310, 100, 30);
        getEmailfield.setBounds(180, 310, 200, 30);

        JLabel passlabel = new JLabel("Password:");
        passField = new JPasswordField();
        passlabel.setBounds(60, 380, 100, 30);
        passField.setBounds(180, 380, 200, 30);

        Label note = new Label("click on down arrow for more");
        note.setFont(new Font("Arial", Font.PLAIN, 10));
        note.setBounds(240, 180, 300, 10);

        Label emailLab = new Label("should end with @college.com");
        emailLab.setFont(new Font("Arial", Font.PLAIN, 10));
        emailLab.setBounds(240, 340, 400, 15);

        Label note1 = new Label("click on down arrow for more");
        note1.setFont(new Font("Arial", Font.PLAIN, 10));
        note1.setBounds(240, 280, 300, 10);

        JButton addButton = new JButton("REGISTER");
        addButton.addActionListener(e -> addStudent());
        addButton.setBounds(200, 430, 150, 30);
        add(nameLabel);
        add(nameField);
        add(note);
        add(note1);add(note2);
        add(courseLabel);
        add(c);add(b);
        add(registerlabel);
        add(staylabel);
        add(stayField);
        add(passlabel);
        add(passField);
        add(mobileLabel);
        add(mobileField);
        add(emaillabel);
        add(getEmailfield);add(emailLab);
        add(addButton);
    }
    void addStudent() {
        String namestr = nameField.getText();
        String name = namestr.trim();
        String course = c.getSelectedItem();
        String mobilestr = mobileField.getText();
        String stay = stayField.getSelectedItem();
        String passstr = new String(passField.getPassword());
        String pass = passstr.trim();
        String email = getEmailfield.getText();

        if (name.isEmpty() || course.isEmpty() || mobilestr.isEmpty() || stay.isEmpty() || pass.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled in.");
            passField.setText("");
            return;
        }
        if (!isStrongPassword(passstr)) {
            JOptionPane.showMessageDialog(null, """
                        Password must be strong:
                        - At least 8 characters long
                        - Contain uppercase and lowercase letters
                        - Contain digits
                        - Contain special characters (e.g., @, #, $)
                        """);
            passField.setText("");
            return;
        }
        if (!isValidUsername(name)) {
            JOptionPane.showMessageDialog(this, "Name should contain only uppercase and lowercase letters.");
            return;
        }


        int rollNumber = (int) (Math.random() * 100000);

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(
                     "INSERT INTO data (name, rollnumber, branch, mobile, stay, password, email) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
            long mobile = Long.parseLong(mobilestr);

            pstmt.setString(1, name);
            pstmt.setInt(2, rollNumber);
            pstmt.setString(3, course);
            pstmt.setLong(4, mobile);
            pstmt.setString(5, stay);
            pstmt.setString(6, pass);
            pstmt.setString(7, email);
            pstmt.executeUpdate();

            clearFields();
            c.insert("", 0);
            stayField.insert("", 0);
            JOptionPane.showMessageDialog(this, "Student added successfully. Roll Number: " + rollNumber);
            dispose();
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Student already exists. Please use a different email or mobile.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Mobile must be a numeric value.");
        } catch (SQLException e) {
            String message = e.getMessage();
            if (message.contains("mobile_checkkk")) {
                JOptionPane.showMessageDialog(this, "Mobile must be 10 digits.");
            } else if (message.contains("email_checkk")) {
                JOptionPane.showMessageDialog(this, "Enter a valid email.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding student: " + e.getMessage());
        }
    }
    boolean isValidUsername(String username) {
        return username.matches("^[a-zA-Z]+$");
    }

    boolean isStrongPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUppercase = false, hasLowercase = false, hasDigit = false, hasSpecialChar = false;
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUppercase = true;
            else if (Character.isLowerCase(ch)) hasLowercase = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else if (!Character.isLetterOrDigit(ch)) hasSpecialChar = true;

            if (hasUppercase && hasLowercase && hasDigit && hasSpecialChar) {
                return true;
            }
        }

        return hasUppercase && hasLowercase && hasDigit && hasSpecialChar;
    }
    void clearFields(){
        nameField.setText("");
       rollField.setText("");
        mobileField.setText("");
        getEmailfield.setText("");
        passField.setText("");
    }
}

class Data extends JFrame {
    final String DB_URL = "jdbc:mysql://localhost:3306/students";
    final String DB_USERNAME = "root";
    final String DB_PASSWORD = "Root";
    JPasswordField passField;
    JTextField nameField, rollField, mobileField, emailField;
    Choice stayField, c;

    Data() {
        setTitle("STUDENT DETAILS");
        setSize(500, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("STUDENT DATA ");
        title.setBounds(130, 10, 200, 40);
        title.setFont(new Font("TIMES NEW ROMAN",Font.BOLD,15));

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();
        nameLabel.setBounds(40, 60, 100, 30);
        nameField.setBounds(180, 60, 200, 30);

        JLabel rollLabel = new JLabel("Roll Number:");
        rollField = new JTextField();
        rollLabel.setBounds(40, 110, 100, 30);
        rollField.setBounds(180, 110, 200, 30);

        JLabel courseLabel = new JLabel("Branch:");
        c = new Choice();
        c.add("");
        c.add("CSE");
        c.add("CSD");
        c.add("CSM");
        c.add("AIDS");
        c.add("CHEM");
        c.add("MECH");
        c.add("PHE");
        c.add("ECE");
        c.add("EEE");
        c.add("CSBS");
        courseLabel.setBounds(40, 160, 100, 40);
        c.setBounds(180, 160, 200, 30);

        JLabel mobileLabel = new JLabel("Mobile:");
        mobileField = new JTextField();
        mobileLabel.setBounds(40, 210, 100, 30);
        mobileField.setBounds(180, 210, 200, 30);

        JLabel staylabel = new JLabel("Stay type:");
        staylabel.setBounds(40, 260, 100, 30);

        JLabel passlabel = new JLabel("Password:");
        passField = new JPasswordField();
        passlabel.setBounds(40, 360, 100, 30);
        passField.setBounds(180, 360, 200, 30);

        JLabel emaillabel = new JLabel("E-mail:");
        emailField = new JTextField();
        emaillabel.setBounds(40, 310, 100, 30);
        emailField.setBounds(180, 310, 200, 30);
        Label emailLab = new Label("should end with @college.com");
        emailLab.setFont(new Font("Arial", Font.PLAIN, 10));
        emailLab.setBounds(240,340,200,15);

        stayField = new Choice();
        stayField.add("");
        stayField.add("HOSTELER");
        stayField.add("DAYSCHOLAR");
        stayField.setBounds(180, 260, 200, 30);
        JLabel upd=new JLabel("NOTE : For Other Queries Contact Admin");
        upd.setFont(new Font("TIMES NEW ROMAN",Font.BOLD,15));
        upd.setBounds(60,600,350,40);

        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> updateStudent());
        updateButton.setBounds(150, 510, 150, 30);

        JButton details = new JButton("show Details");
        details.addActionListener(e ->showdetail());
        details.setBounds(150, 460, 150, 30);

        Label note = new Label("click on down arrow for more");
        note.setFont(new Font("Arial", Font.PLAIN, 10));
        note.setBounds(240, 180, 300, 10);

        Label note1 = new Label("click on down arrow for more");
        note1.setFont(new Font("Arial", Font.PLAIN, 10));
        note1.setBounds(240, 280, 300, 10);

        add(title);
        add(nameLabel);
        add(rollLabel);
        add(details);
        add(courseLabel);
        add(mobileLabel);
        add(nameField);
        add(rollField);rollField.setEditable(false);
        add(c);
        add(mobileField);
        add(updateButton);
        add(staylabel);
        add(stayField);
        nameField.setEditable(false);
        c.setEnabled(false);
        stayField.setEnabled(false);
        add(note);
        add(note1);
        add(passlabel);
        add(passField);
        add(emaillabel);add(emailLab);
        add(upd);
        add(emailField);
        setLayout(null);setLocationRelativeTo(null);
        setVisible(true);
    }
    String email = StudentLoginFrame.userField.getText();


    void updateStudent() {
        String rollNumberStr = rollField.getText();
        String namestr = nameField.getText();
        String name=namestr.trim();
        String course = c.getSelectedItem();
        String mobileStr = mobileField.getText();
        String stay = stayField.getSelectedItem();
        String passstr = new String(passField.getPassword());
        String pass=passstr.trim();
        String emailad = emailField.getText();
        if (rollNumberStr.isEmpty() || name.isEmpty() || course.isEmpty() || mobileStr.isEmpty() ||
                stay.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled in.");
            passField.setText("");
            return;
        }
        if (!isStrongPassword(passstr)) {
            JOptionPane.showMessageDialog(null, """
                        Password must be strong:
                        - At least 8 characters long
                        - Contain uppercase and lowercase letters
                        - Contain digits
                        - Contain special characters (e.g., @, #, $)
                        """);
            passField.setText("");}
        if(!email.equals(emailad)){
            JOptionPane.showMessageDialog(this,"enter valid email");
        }
        else {
            try {
                int rollNumber = Integer.parseInt(rollNumberStr);
                if (mobileStr.length() != 10) {
                    JOptionPane.showMessageDialog(this, "Mobile number must be 10 digits.");
                    return;
                }
                long mobile = Long.parseLong(mobileStr);

                try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                     PreparedStatement pstmt = conn.prepareStatement(
                             "UPDATE data SET name = ?, branch = ?, mobile = ?, stay = ?, email = ?, password = ? WHERE rollnumber = ?")) {

                    pstmt.setString(1, name);
                    pstmt.setString(2, course);
                    pstmt.setLong(3, mobile);
                    pstmt.setString(4, stay);
                    pstmt.setString(5, emailad);
                    pstmt.setString(6, pass);
                    pstmt.setInt(7, rollNumber);

                    int updatedRows = pstmt.executeUpdate();

                    if (updatedRows > 0) {

                        JOptionPane.showMessageDialog(this, "Student updated successfully.");
                        clearFields();
                        c.insert("",0);
                        stayField.insert("",0);
                    } else {
                        JOptionPane.showMessageDialog(this, "Student not found.");
                    }
                }
            }
            catch (SQLException e) {
                String message = e.getMessage();
                if (message.contains("mobile_checkkk")) {
                    JOptionPane.showMessageDialog(this, "Mobile number must be 10 digits.");
                } else if (message.contains("email_checkk")) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid email.");
                } else {
                    JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
                }
            } catch (NumberFormatException ne) {
                JOptionPane.showMessageDialog(this, "Roll Number and Mobile must be numeric.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error updating student: " + e.getMessage());
            }
        }
    }
    void showdetail() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(
                     "SELECT * FROM data WHERE email = ?"))
        {
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String Name = rs.getString("name") ;
                nameField.setText(Name);
                int roll=rs.getInt("rollnumber") ;
                String rollnum=String.valueOf(roll);
                rollField.setText(rollnum);
                String branch=rs.getString("branch");
                c.insert(branch,0);
                String mobile=rs.getString("mobile");
                mobileField.setText(mobile);
                String stay=rs.getString("stay");
                stayField.insert(stay,0);
                String email=rs.getString("email");
                emailField.setText(email);
            }

        } catch (SQLException se) {
            JOptionPane.showMessageDialog(this, "Error in showing details:"+se.getMessage() );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error in showing details:"+e.getMessage());
        }
    }
    boolean isStrongPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUppercase = false, hasLowercase = false, hasDigit = false, hasSpecialChar = false;
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUppercase = true;
            else if (Character.isLowerCase(ch)) hasLowercase = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else if (!Character.isLetterOrDigit(ch)) hasSpecialChar = true;

            if (hasUppercase && hasLowercase && hasDigit && hasSpecialChar) {
                return true;
            }
        }

        return hasUppercase && hasLowercase && hasDigit && hasSpecialChar;
    }
    void clearFields()
    {
        nameField.setText("");
        rollField.setText("");
        mobileField.setText("");
        emailField.setText("");
        passField.setText("");
    }
}

class StudentManagement extends JFrame {
    final String DB_URL = "jdbc:mysql://localhost:3306/students";
    final String DB_USERNAME = "root";
    final String DB_PASSWORD = "Root";
    TextArea displayArea;
    JPasswordField passField;
    JTextField nameField, rollField, mobileField,emailField;
    Choice stayField,c;

    StudentManagement()
    {
        setTitle("Student Management System");
        setSize(500, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("STUDENT DATA MANAGEMENT");
        title.setBounds(150, 0, 200, 40);

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();
        nameLabel.setBounds(40, 60, 100, 30);
        nameField.setBounds(180, 60, 200, 30);

        JLabel rollLabel = new JLabel("Roll Number:");
        rollField = new JTextField();
        rollLabel.setBounds(40, 110, 100, 30);
        rollField.setBounds(180, 110, 200, 30);

        JLabel courseLabel = new JLabel("Branch:");
        c=new Choice();
        c.add("");c.add("CSE");c.add("CSD");c.add("CSM");c.add("AIDS");c.add("CHEM");
        c.add("MECH");c.add("PHE");c.add("ECE");c.add("EEE");c.add("CSBS");
        courseLabel.setBounds(40, 160, 100, 40);
        c.setBounds(180, 160, 200, 30);

        JLabel mobileLabel = new JLabel("Mobile:");
        mobileField = new JTextField();
        mobileLabel.setBounds(40, 210, 100, 30);
        mobileField.setBounds(180, 210, 200, 30);

        JLabel staylabel = new JLabel("Stay type:");
        staylabel.setBounds(40,260,100,30);

        JLabel passlabel=new JLabel("Password:");
        passField=new JPasswordField();
        passlabel.setBounds(40,360,100,30);
        passField.setBounds(180,360,200,30);

        JLabel emaillabel=new JLabel("E-mail:");
        emailField=new JTextField();
        emaillabel.setBounds(40,310,100,30);
        emailField.setBounds(180,310,200,30);

        Label emailLab = new Label("should end with @college.com");
        emailLab.setFont(new Font("Arial", Font.PLAIN, 10));
        emailLab.setBounds(240,340,200,15);

        stayField=new Choice();
        stayField.add("");stayField.add("HOSTELER");stayField.add("DAYSCHOLAR");
        stayField.setBounds(180,260,200,30);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> addStudent());
        addButton.setBounds(40, 410, 150, 30);

        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> updateStudent());
        updateButton.setBounds(240, 410, 150, 30);

        JButton removeButton = new JButton("Remove");
        removeButton.addActionListener(e -> removeStudent());
        removeButton.setBounds(40, 460, 150, 30);

        JButton viewButton = new JButton("View");
        viewButton.addActionListener(e -> new Display().viewStudents());
        viewButton.setBounds(150, 510, 150, 30);

        JButton details=new JButton("show");
        details.addActionListener(e->viewByNumber());
        details.setBounds(240, 460, 150, 30);

        Label note= new Label("click on down arrow for more");
        note.setFont(new Font("Arial", Font.PLAIN, 10));
        note.setBounds(240,180,300,10);

        Label note1= new Label("click on down arrow for more");
        note1.setFont(new Font("Arial", Font.PLAIN, 10));
        note1.setBounds(240,280,300,10);

        add(title);
        add(nameLabel);
        add(rollLabel);
        add(courseLabel);
        add(mobileLabel);
        add(nameField);
        add(rollField);
        add(c);
        add(mobileField);
        add(addButton);
        add(updateButton);
        add(removeButton);
        add(viewButton);
        add(details);
        add(staylabel);
        add(stayField);
        add(note);
        add(note1);
        add(emailLab);
        add(passlabel);
        add(passField);
        add(emaillabel);
        add(emailField);
        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
        createTableIfNotExists();
    }

    void createTableIfNotExists() {
        try {
            Connection con = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            Statement stmt = con.createStatement();
            String sqlusers= "CREATE TABLE IF NOT EXISTS data (" +
                    "name VARCHAR(50), " +
                    "rollnumber INT UNIQUE , " +
                    "email VARCHAR(50) UNIQUE PRIMARY KEY, " +
                    "password VARCHAR(50), "+
                    "mobile BIGINT, "+
                    "branch VARCHAR(50),"+
                    "stay VARCHAR(50), "+
                    "CONSTRAINT email_checkk CHECK (email LIKE '%@college.com'), " +
                    "CONSTRAINT mobile_checkkk CHECK (mobile BETWEEN 1000000000 AND 9999999999)" +
                    ");";
            stmt.execute(sqlusers);
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(this, "Error initializing database: " + e.getMessage());
        }
    }

    void addStudent() {
        String namestr = nameField.getText();
        String name=namestr.trim();
        String rollNumberStr = rollField.getText();
        String course = c.getSelectedItem();
        String mobilestr = mobileField.getText();
        String stay = stayField.getSelectedItem();
        String passstr = new String(passField.getPassword());
        String pass=passstr.trim();
        String email = emailField.getText();
        if (rollNumberStr.isEmpty() || name.isEmpty() || course.isEmpty() || mobilestr.isEmpty() || stay.isEmpty() || pass.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled in.");
            passField.setText("");
            return;
        }
        if (!isStrongPassword(pass)) {
            JOptionPane.showMessageDialog(null, """
                        Password must be strong:
                        - At least 8 characters long
                        - Contain uppercase and lowercase letters
                        - Contain digits
                        - Contain special characters (e.g., @, #, $)
                        """);
            passField.setText("");
            return;
        }
        if (!isValidUsername(name)) {
            JOptionPane.showMessageDialog(this, "Name should contain only uppercase and lowercase letters.");
            return;
        }
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(
                     "INSERT INTO data (name, rollnumber, branch, mobile, stay, password, email) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
            int rollNumber = Integer.parseInt(rollNumberStr);
            long mobile = Long.parseLong(mobilestr);
            pstmt.setString(1, name);
            pstmt.setInt(2, rollNumber);
            pstmt.setString(3, course);
            pstmt.setLong(4, mobile);
            pstmt.setString(5, stay);
            pstmt.setString(6, pass);
            pstmt.setString(7, email);
            pstmt.executeUpdate();

            clearFields();
            c.insert("",0);
            stayField.insert("",0);
            JOptionPane.showMessageDialog(this, "Student added successfully.");
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Student already exists." +"\nPlease use a different email or rollNo.");
        }  catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Roll Number & mobile must be a numeric value.");
        } catch (SQLException e) {
            String message = e.getMessage();
            if (message.contains("mobile_checkkk")) {
                JOptionPane.showMessageDialog(this, "mobile must be 10digits");
            } else if (message.contains("email_checkk")) {
                JOptionPane.showMessageDialog(this, "enter valid email");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding student: " + e.getMessage());
        }


    }
    boolean isValidUsername(String username) {
        return username.matches("^[a-zA-Z]+$");
    }

    boolean isStrongPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUppercase = false, hasLowercase = false, hasDigit = false, hasSpecialChar = false;
        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUppercase = true;
            else if (Character.isLowerCase(ch)) hasLowercase = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else if (!Character.isLetterOrDigit(ch)) hasSpecialChar = true;

            if (hasUppercase && hasLowercase && hasDigit && hasSpecialChar) {
                return true;
            }
        }

        return hasUppercase && hasLowercase && hasDigit && hasSpecialChar;
    }

    void updateStudent() {
        String rollNumberStr = rollField.getText();
        String namestr = nameField.getText();
        String name=namestr.trim();
        String course = c.getSelectedItem();
        String mobileStr = mobileField.getText();
        String stay = stayField.getSelectedItem();
        String passstr = new String(passField.getPassword());
        String pass=passstr.trim();
        String email = emailField.getText();
        if (rollNumberStr.isEmpty() || name.isEmpty() || course.isEmpty() || mobileStr.isEmpty() ||
                stay.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled in.");
            passField.setText("");
            return;
        }
        if (!isStrongPassword(passstr)) {
            JOptionPane.showMessageDialog(null, """
                        Password must be strong:
                        - At least 8 characters long
                        - Contain uppercase and lowercase letters
                        - Contain digits
                        - Contain special characters (e.g., @, #, $)
                        """);
            passField.setText("");
            return;
        }
        if (!isValidUsername(name)) {
            JOptionPane.showMessageDialog(this, "Name should contain only uppercase and lowercase letters.");
            return;
        }

        try {
            int rollNumber = Integer.parseInt(rollNumberStr);
            if (mobileStr.length() != 10) {
                JOptionPane.showMessageDialog(this, "Mobile number must be 10 digits.");
                return;
            }
            long mobile = Long.parseLong(mobileStr);

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                 PreparedStatement pstmt = conn.prepareStatement(
                         "UPDATE data SET name = ?, branch = ?, mobile = ?, stay = ?, email = ?, password = ? WHERE rollnumber = ?")) {

                pstmt.setString(1, name);
                pstmt.setString(2, course);
                pstmt.setLong(3, mobile);
                pstmt.setString(4, stay);
                pstmt.setString(5, email);
                pstmt.setString(6, pass);
                pstmt.setInt(7, rollNumber);

                int updatedRows = pstmt.executeUpdate();

                if (updatedRows > 0) {
                    clearFields();
                    JOptionPane.showMessageDialog(this, "Student updated successfully.");
                    c.insert("",0);;
                    stayField.insert("",0);
                } else {
                    JOptionPane.showMessageDialog(this, "Student not found.");
                    clearFields();
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Student already exists." +"\nPlease use a different email or rollNo.");
        }

        catch (SQLException e) {
            String message = e.getMessage();
            if (message.contains("mobile_checkkk")) {
                JOptionPane.showMessageDialog(this, "Mobile number must be 10 digits.");
            } else if (message.contains("email_checkk")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid email.");
            } else {
                JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
            }
        }
        catch (NumberFormatException ne) {
            JOptionPane.showMessageDialog(this, "Roll Number and Mobile must be numeric.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating student: " + e.getMessage());
        }
    }

    void removeStudent() {
        String rollNumberStr = rollField.getText();
        if (rollNumberStr.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "please enter roll number!!");
            return;
        }

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(
                     "DELETE FROM data WHERE rollnumber = ?"))
        {
            int rollNumber = Integer.parseInt(rollNumberStr);
            pstmt.setInt(1, rollNumber);
            int deletedRows = pstmt.executeUpdate();

            if (deletedRows > 0)
            {
                clearFields();
                JOptionPane.showMessageDialog(this, "Student removed successfully.");
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Student not found.");
                clearFields();
            }
        }
        catch (NumberFormatException ne)
        {
            JOptionPane.showMessageDialog(this, "Roll Number must be numeric.");
            clearFields();
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(this, "Error removing student: " + e.getMessage());
        }
    }

    void viewByNumber()
    {

        String rollNumberStr = rollField.getText();
        if (rollNumberStr.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Please enter a roll number.");
            return;
        }

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(
                     "SELECT * FROM data WHERE rollnumber = ?"))
        {
            int rollNumber = Integer.parseInt(rollNumberStr);
            pstmt.setInt(1, rollNumber);
            ResultSet rs = pstmt.executeQuery();
            if (!rs.isBeforeFirst())
            {
                JOptionPane.showMessageDialog(this,"No student found with the roll number");
            }
            else
            {
                while (rs.next())
                {
                    String Name = rs.getString("name") ;
                    nameField.setText(Name);
                    int roll=rs.getInt("rollnumber") ;
                    String rollnum=String.valueOf(roll);
                    rollField.setText(rollnum);
                    String branch=rs.getString("branch");
                    c.insert(branch,0);
                    String mobile=rs.getString("mobile");
                    mobileField.setText(mobile);
                    String stay=rs.getString("stay");
                    stayField.insert(stay,0);
                    String email=rs.getString("email");
                    emailField.setText(email);
                }
                setVisible(true);
            }
        }
        catch (NumberFormatException ne) {
            JOptionPane.showMessageDialog(this, "Roll number must be numeric.");
        }
        catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error viewing student: " + e.getMessage());
        }
    }

    void clearFields()
    {
        nameField.setText("");
        rollField.setText("");
        mobileField.setText("");
        emailField.setText("");
        passField.setText("");
    }
    class Display extends JFrame {
        Display() {
            setTitle("DISPLAY");
            JLabel label = new JLabel("DETAILS OF THE STUDENTS ");
            label.setBounds(150, 30, 200, 30);
            displayArea = new TextArea();
            displayArea.setEditable(false);
            displayArea.setBounds(40, 70, 400, 200);
            setLayout(null);
            setVisible(true);
            add(label);
            add(displayArea);
            setSize(500, 350);

        }
        void viewStudents() {
            displayArea.setText("");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM data")) {
                if (!rs.isBeforeFirst()) {
                    displayArea.setText("No students found.");
                } else {
                    while (rs.next()) {
                        String studentInfo = "Name: " + rs.getString("name") +
                                ", Roll Number: " + rs.getInt("rollnumber") +
                                ", Branch: " + rs.getString("branch") +
                                ", Mobile: " + rs.getString("mobile") +
                                ", Stay: " + rs.getString("stay") +
                                ", E-mail; " + rs.getString("email");
                        displayArea.append(studentInfo + "\n");
                    }
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error viewing students: " + e.getMessage());
            }
        }
    }
    public static void main(String[] args) {
        new Welcome();
    }
}
