package UI;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import javax.swing.*;

// คลาส Admin ใช้สำหรับสร้างหน้าล็อกอินของผู้ดูแลระบบ (Admin Login)
public class Admin extends JFrame implements ActionListener {
    // ประกาศตัวแปรส่วนประกอบใน GUI
    Container cp;
    JLabel register, email, username, password;
    JTextField t1, t3;
    JPasswordField t2;
    JButton b1, b2;

    // Constructor (ถูกเรียกเมื่อมีการสร้างออบเจกต์ของ Admin)
    public Admin() {
        Initial();      // สร้างและตั้งค่า Container พื้นฐาน
        setComponent(); // เพิ่มและจัดวาง Component (ป้ายชื่อ ปุ่ม กล่องข้อความ)
        Finally();      // ตั้งค่าขั้นสุดท้าย (ขนาด หน้าต่าง ฯลฯ)
    }

    // ------------------------- ส่วนที่ 1: การตั้งค่าเริ่มต้น -------------------------
    private void Initial() {
        cp = this.getContentPane();  // ดึงพื้นที่หลักของ JFrame
        cp.setLayout(null);          // ปิดการจัด Layout (ใช้การกำหนดตำแหน่งแบบกำหนดเอง)
        cp.setBackground(Color.white); // กำหนดสีพื้นหลังเป็นสีขาว
    }

    // ------------------------- ส่วนที่ 2: เพิ่ม Component ต่าง ๆ -------------------------
    private void setComponent() {
        // สร้าง JLabel และ TextField
        register = new JLabel("ADMIN");             // หัวข้อหลัก
        username = new JLabel("Admin_Username");    // ป้ายชื่อ Username
        t1 = new JTextField();                      // ช่องกรอก Username
        password = new JLabel("Password");          // ป้ายชื่อ Password
        t2 = new JPasswordField();                  // ช่องกรอก Password (ซ่อนตัวอักษร)

        // ปุ่ม Submit และ Back
        b1 = new JButton("Submit");
        b2 = new JButton("back");

        // กำหนดตำแหน่งและรูปแบบตัวอักษรของแต่ละส่วน
        register.setBounds(140, 20, 150, 40);
        register.setFont(new Font("Arial", Font.BOLD, 30));

        // Username
        username.setBounds(50, 90, 200, 30);
        username.setFont(new Font("Arial", Font.BOLD, 15));
        t1.setBounds(45, 120, 300, 30);

        // Password
        password.setBounds(50, 170, 300, 30);
        password.setFont(new Font("Arial", Font.BOLD, 15));
        t2.setBounds(45, 200, 300, 30);

        // ปุ่ม Submit
        b1.setFont(new Font("Arial", Font.BOLD, 15));
        b1.setBounds(205, 275, 140, 40);
        b1.setBackground(Color.pink);

        // ปุ่ม Back
        b2.setFont(new Font("Arial", Font.BOLD, 15));
        b2.setBounds(45, 275, 140, 40);
        b2.setBackground(Color.pink);

        // เพิ่ม ActionListener ให้ปุ่มทั้งสอง (ตรวจจับการกด)
        b1.addActionListener(this);
        b2.addActionListener(this);

        // เพิ่ม Component ทั้งหมดลงใน Container
        cp.add(register);
        cp.add(username);
        cp.add(t1);
        cp.add(password);
        cp.add(t2);
        cp.add(b1);
        cp.add(b2);
    }

    // ------------------------- ส่วนที่ 3: การตั้งค่าหน้าต่าง -------------------------
    private void Finally() {
        this.setTitle("Admin");                       // ชื่อหน้าต่าง
        this.setSize(400, 400);                       // ขนาดหน้าต่าง
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ปิดโปรแกรมเมื่อกดปุ่ม X
        this.setVisible(true);                        // แสดงหน้าต่าง
        this.setLocationRelativeTo(null);             // จัดให้อยู่ตรงกลางจอ
        this.setResizable(false);                     // ไม่ให้ปรับขนาดได้
    }

    // ------------------------- ส่วนที่ 4: การทำงานของปุ่ม -------------------------
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {  // เมื่อกดปุ่ม Submit
            String usernameText = t1.getText().trim();
            String passwordText = new String(t2.getPassword());

            // ตรวจสอบว่าช่องว่างไหม
            if (usernameText.isEmpty() || passwordText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // ตรวจสอบข้อมูลผู้ดูแลระบบจากไฟล์ CSV
            boolean ok = authenticateAdmin(usernameText, passwordText);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Admin Login successful."); // ล็อกอินสำเร็จ
                dispose(); // ปิดหน้าต่างนี้
                new select(); // ไปหน้าถัดไป (select)
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == b2) { // เมื่อกดปุ่ม Back
            dispose(); // ปิดหน้าต่างนี้
            new select(); // กลับไปหน้า select
        }
    }

    // ------------------------- ส่วนที่ 5: ตรวจสอบข้อมูลผู้ดูแลระบบ -------------------------
    public boolean authenticateAdmin(String username, String password) {
        Path csvPath = Paths.get("File", "admin.csv"); // กำหนดตำแหน่งไฟล์เก็บข้อมูล admin

        // ถ้าไม่มีไฟล์ให้คืนค่า false
        if (!Files.exists(csvPath)) {
            return false;
        }

        try {
            // อ่านข้อมูลทุกบรรทัดจากไฟล์ admin.csv
            for (String line : Files.readAllLines(csvPath, StandardCharsets.UTF_8)) {
                if (line == null) continue;
                line = line.trim();
                if (line.isEmpty()) continue;

                // แยกข้อมูลด้วยเครื่องหมาย comma (,)
                String[] parts = line.split(",", 3);
                if (parts.length < 2) continue;

                String u = parts[0].trim(); // username จากไฟล์
                String p = parts[1].trim(); // password จากไฟล์

                // ตรวจสอบว่าตรงกับข้อมูลที่กรอกไหม
                if (u.equals(username) && p.equals(password)) {
                    return true; // ล็อกอินถูกต้อง
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
            return false;
        }
        return false; // ถ้าไม่พบข้อมูลที่ตรงกัน
    }
}

    

