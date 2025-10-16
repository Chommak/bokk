package UI; // แพ็กเกจเก็บไฟล์ในโฟลเดอร์ UI

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

// คลาส Register สำหรับสร้างหน้าสมัครสมาชิก
public class Register extends JFrame implements ActionListener {
    // ประกาศตัวแปรสำหรับองค์ประกอบ (Component) บนหน้าจอ
    Container cp;
    JLabel register, email, username, password1, password2;
    JTextField t1, t4;
    JPasswordField t2, t3;
    JButton b1, b2;

    // ------------------------- Constructor -------------------------
    public Register() {
        Initial();      // ตั้งค่าเริ่มต้นของหน้าจอ
        setComponent(); // เพิ่มและจัดวางองค์ประกอบทั้งหมด
        Finally();      // ตั้งค่าขั้นสุดท้าย เช่น ขนาดหน้าจอและการปิดโปรแกรม
    }

    // ------------------------- ส่วนที่ 1: ตั้งค่าพื้นฐาน -------------------------
    private void Initial() {
        cp = this.getContentPane(); // ดึง Container หลักจาก JFrame
        cp.setLayout(null);         // ปิดการจัดการ Layout (กำหนดตำแหน่งเอง)
        cp.setBackground(Color.white); // กำหนดพื้นหลังเป็นสีขาว
    }

    // ------------------------- ส่วนที่ 2: เพิ่ม Component -------------------------
    private void setComponent() {
        // สร้าง Label, TextField, PasswordField และ Button
        register = new JLabel("Register");                  // หัวข้อใหญ่
        email = new JLabel("email (for contact)");          // ป้ายอีเมล
        t4 = new JTextField();                              // ช่องกรอกอีเมล
        username = new JLabel("Username");                  // ป้ายชื่อผู้ใช้
        t1 = new JTextField();                              // ช่องกรอกชื่อผู้ใช้
        password1 = new JLabel("Password");                 // ป้ายรหัสผ่าน
        t2 = new JPasswordField();                          // ช่องกรอกรหัสผ่าน
        password2 = new JLabel("Confirm Password");         // ป้ายยืนยันรหัสผ่าน
        t3 = new JPasswordField();                          // ช่องกรอกยืนยันรหัสผ่าน
        b1 = new JButton("Submit");                         // ปุ่มสมัครสมาชิก
        b2 = new JButton("Back");                           // ปุ่มกลับ

        // ------------------ กำหนดขนาดและตำแหน่งขององค์ประกอบ ------------------
        register.setBounds(140, 20, 150, 40);
        register.setFont(new Font("Arial", Font.BOLD, 30));

        // Email
        email.setBounds(50, 90, 200, 30);
        email.setFont(new Font(null, Font.BOLD, 15));
        t4.setBounds(45, 120, 300, 30);

        // Username
        username.setBounds(50, 170, 200, 30);
        username.setFont(new Font("Arial", Font.BOLD, 15));
        t1.setBounds(45, 200, 300, 30);

        // Password
        password1.setBounds(50, 250, 300, 30);
        password1.setFont(new Font(null, Font.BOLD, 15));
        t2.setBounds(45, 280, 300, 30);

        // Confirm Password
        password2.setBounds(50, 330, 200, 30);
        password2.setFont(new Font(null, Font.BOLD, 15));
        t3.setBounds(45, 360, 300, 30);

        // Submit
        b1.setFont(new Font(null, Font.BOLD, 15));
        b1.setBounds(203, 430, 140, 40);
        b1.setBackground(Color.pink);

        // Back
        b2.setFont(new Font(null, Font.BOLD, 15));
        b2.setBounds(43, 430, 140, 40);
        b2.setBackground(Color.pink);

        // เพิ่ม Event Listener ให้ปุ่มทั้งสอง
        b1.addActionListener(this);
        b2.addActionListener(this);

        // ------------------ เพิ่ม Component ทั้งหมดลงใน Container ------------------
        cp.add(register);
        cp.add(email); cp.add(t4);
        cp.add(username); cp.add(t1);
        cp.add(password1); cp.add(t2);
        cp.add(password2); cp.add(t3);
        cp.add(b1); cp.add(b2);
    }

    // ------------------------- ส่วนที่ 3: ตั้งค่าหน้าต่าง -------------------------
    private void Finally() {
        this.setTitle("Register"); // ตั้งชื่อหน้าต่าง
        this.setSize(400, 600);    // กำหนดขนาดหน้าต่าง
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ปิดโปรแกรมเมื่อกด X
        this.setVisible(true);     // แสดงหน้าต่าง
        this.setLocationRelativeTo(null);  // แสดงตรงกลางจอ
        this.setResizable(false);  // ไม่ให้ขยายขนาดหน้าต่าง
    }

    // ------------------------- ส่วนที่ 4: การทำงานของปุ่ม -------------------------
    @Override
    public void actionPerformed(ActionEvent e) {
        // เมื่อกดปุ่ม Submit
        if (e.getSource() == b1) {
            String emailText = t4.getText().trim();             // อ่านอีเมลจากช่องกรอก
            String usernameText = t1.getText().trim();          // อ่านชื่อผู้ใช้
            String passwordText = new String(t2.getPassword()); // อ่านรหัสผ่าน
            String confirmPasswordText = new String(t3.getPassword()); // อ่านรหัสผ่านยืนยัน

            // ตรวจสอบว่ากรอกครบทุกช่องหรือไม่
            if (usernameText.isEmpty() || emailText.isEmpty() ||
                passwordText.isEmpty() || confirmPasswordText.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please fill in all fields.", 
                    "Validation", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // ตรวจสอบความยาวรหัสผ่านอย่างน้อย 8 ตัวอักษร
            if (passwordText.length() < 8) {
                JOptionPane.showMessageDialog(this, 
                    "Password must be at least 8 characters.", 
                    "Validation", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // ตรวจสอบว่ารหัสผ่านทั้งสองช่องตรงกันหรือไม่
            if (!passwordText.equals(confirmPasswordText)) {
                JOptionPane.showMessageDialog(this, 
                    "Passwords do not match.", 
                    "Validation", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // บันทึกข้อมูลผู้ใช้ลงไฟล์ CSV
            boolean saved = saveUserToCsv(usernameText, passwordText, emailText);
            if (saved) {
                JOptionPane.showMessageDialog(this, "Registration successful."); // สมัครสำเร็จ
                dispose(); // ปิดหน้าต่างนี้
                new Login(); // ไปหน้า Login
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to save user. Please try again.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } 
        // เมื่อกดปุ่ม Back
        else if (e.getSource() == b2) {
            dispose(); // ปิดหน้าต่างนี้
            new select(); // กลับไปหน้า select
        }
    }

    // ------------------------- ส่วนที่ 5: ฟังก์ชันบันทึกข้อมูลลงไฟล์ CSV -------------------------
    private boolean saveUserToCsv(String username, String password, String email) {
        // ฟังก์ชันนี้ใช้บันทึกข้อมูลผู้ใช้ลงในไฟล์ "File/User.csv"
        // รูปแบบข้อมูล: username,password,email

        try {
            Path csvPath = Paths.get("File", "User.csv"); // ระบุพาธของไฟล์

            // ถ้าโฟลเดอร์ File ยังไม่มี ให้สร้างขึ้นมา
            if (csvPath.getParent() != null) {
                Files.createDirectories(csvPath.getParent());
            }

            // เตรียมข้อมูลบรรทัดใหม่ที่จะบันทึก
            String record = username + "," + password + "," + email + System.lineSeparator();

            // เขียนข้อมูลลงไฟล์ (ถ้าไม่มีให้สร้างใหม่, ถ้ามีแล้วให้ต่อท้าย)
            Files.write(csvPath,
                record.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

            return true; // บันทึกสำเร็จ
        } catch (IOException ex) {
            ex.printStackTrace(); // แสดงข้อผิดพลาดใน Console
            return false;         // บันทึกล้มเหลว
        }
    }
}

    
    

