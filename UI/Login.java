package UI; // แพ็คเกจเก็บคลาส UI

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.*;

// คลาส Login สำหรับสร้างหน้าล็อกอินของผู้ใช้ทั่วไป
public class Login extends JFrame implements ActionListener {
    // ประกาศตัวแปรส่วนประกอบของหน้าจอ (Component)
    Container cp;
    JLabel register, username, password;
    JTextField t1;          // ช่องกรอกชื่อผู้ใช้
    JPasswordField t2;      // ช่องกรอกรหัสผ่าน
    JButton b1, b2;         // ปุ่ม Submit และ Back

    // ------------------------- Constructor -------------------------
    public Login() {
        Initial();      // ตั้งค่าพื้นฐานของหน้าจอ
        setComponent(); // เพิ่มและจัดวางองค์ประกอบต่าง ๆ
        Finally();      // ตั้งค่าขั้นสุดท้าย (ขนาดหน้าจอ, ปิดโปรแกรม, ฯลฯ)
    }

    // ------------------------- ส่วนที่ 1: ตั้งค่าพื้นฐาน -------------------------
    private void Initial() {
        cp = this.getContentPane();   // ดึง Container หลักจาก JFrame
        cp.setLayout(null);           // ปิด Layout Manager เพื่อกำหนดตำแหน่งเอง
        cp.setBackground(Color.white); // ตั้งสีพื้นหลังเป็นสีขาว
    }

    // ------------------------- ส่วนที่ 2: เพิ่ม Component -------------------------
    private void setComponent() {
        // สร้าง Label และช่องกรอกข้อมูล
        register = new JLabel("Log In");                // หัวข้อหลักของหน้า
        username = new JLabel("Username or email");     // ป้ายชื่อสำหรับ username
        t1 = new JTextField();                          // ช่องกรอก username/email
        password = new JLabel("Password");              // ป้ายชื่อรหัสผ่าน
        t2 = new JPasswordField();                      // ช่องกรอกรหัสผ่าน

        // ปุ่มกด
        b1 = new JButton("Submit"); // ปุ่มเข้าสู่ระบบ
        b2 = new JButton("back");   // ปุ่มย้อนกลับ

        // ------------------ จัดวางตำแหน่งและขนาดของ Component ------------------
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

        // ------------------ เพิ่ม Event Listener ให้ปุ่ม ------------------
        b1.addActionListener(this); // ให้ปุ่ม Submit ตอบสนองเมื่อกด
        b2.addActionListener(this); // ให้ปุ่ม Back ตอบสนองเมื่อกด

        // ------------------ เพิ่ม Component ทั้งหมดลงใน Container ------------------
        cp.add(register);
        cp.add(username); cp.add(t1);
        cp.add(password); cp.add(t2);
        cp.add(b1); cp.add(b2);
    }

    // ------------------------- ส่วนที่ 3: ตั้งค่าหน้าต่าง -------------------------
    private void Finally() {
        this.setTitle("Log In"); // ตั้งชื่อหน้าต่าง
        this.setSize(400, 400); // กำหนดขนาดหน้าต่าง
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ปิดโปรแกรมเมื่อกด X
        this.setVisible(true); // แสดงหน้าต่าง
        this.setLocationRelativeTo(null);  // แสดงตรงกลางจอ
        this.setResizable(false); // ไม่ให้ขยายหน้าต่างได้
    }

    // ------------------------- ส่วนที่ 4: กำหนดการทำงานเมื่อกดปุ่ม -------------------------
    @Override
    public void actionPerformed(ActionEvent e) {
        // เมื่อกดปุ่ม Submit
        if (e.getSource() == b1) {
            String usernameText = t1.getText().trim();          // อ่านค่าจากช่อง username
            String passwordText = new String(t2.getPassword()); // อ่านค่าจากช่อง password

            // ตรวจสอบว่าผู้ใช้กรอกครบไหม
            if (usernameText.isEmpty() || passwordText.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter username and password.", 
                    "Validation", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // ตรวจสอบข้อมูลผู้ใช้จากไฟล์ User.csv
            boolean ok = authenticateUser(usernameText, passwordText);
            if (ok == true) {
                // ถ้า username และ password ถูกต้อง
                JOptionPane.showMessageDialog(this, "Login successful."); 
                dispose(); // ปิดหน้าต่าง Login
                new User2(); // ไปหน้าผู้ใช้ (User2)
            } else {
                // ถ้า username/password ไม่ถูกต้อง
                JOptionPane.showMessageDialog(this, 
                    "Invalid username or password.", 
                    "Login Failed", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } 
        // เมื่อกดปุ่ม Back
        else if (e.getSource() == b2) {
            dispose(); // ปิดหน้าต่างนี้
            new select(); // กลับไปหน้าเลือกเมนูหลัก
        }
    }

    // ------------------------- ส่วนที่ 5: ตรวจสอบข้อมูลผู้ใช้ -------------------------
    public boolean authenticateUser(String username, String password) {
        Path csvPath = Paths.get("File", "User.csv"); // ระบุไฟล์ข้อมูลผู้ใช้

        // ถ้าไฟล์ไม่พบให้คืนค่า false
        if (!Files.exists(csvPath)) {
            return false;
        }

        try {
            // อ่านข้อมูลทุกบรรทัดจากไฟล์ User.csv
            for (String line : Files.readAllLines(csvPath, StandardCharsets.UTF_8)) {
                line = line.trim(); // ลบช่องว่างหัวท้าย

                if (line == null) continue;   // ถ้าบรรทัดเป็น null ให้ข้าม
                if (line.isEmpty()) continue; // ถ้าบรรทัดว่าง ให้ข้าม

                // แยกข้อมูลแต่ละบรรทัดด้วยเครื่องหมาย comma (,)
                String[] parts = line.split(",", 3);
                if (parts.length < 2) continue; // ถ้าข้อมูลไม่ครบ ให้ข้าม

                // อ่านค่า username และ password จากไฟล์
                String u = parts[0].trim();
                String p = parts[1].trim();

                // ตรวจสอบว่าตรงกับที่ผู้ใช้กรอกไหม
                if (u.equals(username) && p.equals(password)) {
                    return true; // ถ้าตรง คืนค่า true (ล็อกอินสำเร็จ)
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace(); // แสดงข้อผิดพลาดถ้าอ่านไฟล์ไม่ได้
            return false;
        }

        // ถ้าไม่มีข้อมูลที่ตรงกัน คืนค่า false
        return false;
    }
}

    
    

