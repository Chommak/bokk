package UI;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class select extends JFrame implements ActionListener {
    Container cp;
    JLabel Booking;
    JButton b1, b2, b3;

    public select() {
        Initial();      //  ตั้งค่าพื้นฐานเริ่มต้น เช่น Layout และสีพื้นหลัง
        setComponent(); //  เพิ่มและจัดวาง Component ต่าง ๆ บนหน้าต่าง
        Finally();      //  ตั้งค่าขั้นสุดท้าย เช่น ขนาดหน้าจอ และให้แสดงผล
    }

    private void Initial() {
        cp = this.getContentPane();     // สร้าง Container สำหรับเก็บ Component ทั้งหมดใน Frame
        cp.setLayout(null);             // ปิดการจัดการ Layout (ใช้ตำแหน่งแบบกำหนดเอง)
        cp.setBackground(Color.white);  // ตั้งค่าสีพื้นหลังเป็นสีขาว
    }

    private void setComponent() {
        // 🧱 สร้าง Component ต่าง ๆ บนหน้าเลือก (Select Page)
        Booking = new JLabel("Booking Application"); // หัวข้อหลักของหน้า
        b1 = new JButton("Log-in (User)");           // ปุ่มเข้าสู่ระบบของผู้ใช้
        b2 = new JButton("Register");                // ปุ่มสมัครสมาชิก
        b3 = new JButton("Admin");                   // ปุ่มเข้าสู่ระบบของผู้ดูแลระบบ

        // 🎯 กำหนดตำแหน่งและรูปแบบของ Label
        Booking.setBounds(45, 30, 500, 40);
        Booking.setFont(new Font(null, Font.BOLD, 30));

        // ⚙️ กำหนดรูปแบบปุ่ม Admin
        b3.setFont(new Font(null, Font.BOLD, 15));
        b3.setBounds(67, 110, 250, 50);
        b3.setBackground(Color.pink);

        // ⚙️ กำหนดรูปแบบปุ่ม Log-in (User)
        b1.setFont(new Font("Arial", Font.BOLD, 15));
        b1.setBounds(67, 185, 250, 50);
        b1.setBackground(Color.pink);

        // ⚙️ กำหนดรูปแบบปุ่ม Register
        b2.setFont(new Font("Arial", Font.BOLD, 15));
        b2.setBounds(67, 255, 250, 50);
        b2.setBackground(Color.pink);

        // 🖱️ เพิ่ม ActionListener ให้ปุ่มทั้ง 3 ปุ่มสามารถทำงานได้เมื่อถูกคลิก
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        // ➕ เพิ่ม Component ทั้งหมดลงใน Container (cp)
        cp.add(Booking);
        cp.add(b3);
        cp.add(b1);
        cp.add(b2);
    }

    private void Finally() {
        this.setTitle("Booking Application");           //  ชื่อของหน้าต่าง
        this.setSize(400, 400);                         //  กำหนดขนาดหน้าต่าง
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //  ปิดโปรแกรมเมื่อกด X
        this.setVisible(true);                          //  แสดงผลหน้าต่าง
        this.setLocationRelativeTo(null);               //  แสดงตรงกลางหน้าจอ
        this.setResizable(false);                       //  ป้องกันการขยายขนาดหน้าต่าง
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // 🧠 เมื่อผู้ใช้กดปุ่มใดปุ่มหนึ่ง ให้ตรวจสอบว่าเป็นปุ่มไหน แล้วทำงานตามนั้น
        if (e.getSource() == b1) { // ถ้ากดปุ่ม "Log-in (User)"
            dispose();              // ปิดหน้าปัจจุบัน
            new Login();            // เปิดหน้า Login ของผู้ใช้
        } else if (e.getSource() == b2) { // ถ้ากดปุ่ม "Register"
            dispose();                      // ปิดหน้าปัจจุบัน
            new Register();                 // เปิดหน้าสมัครสมาชิก
        } else if (e.getSource() == b3) {  // ถ้ากดปุ่ม "Admin"
            dispose();                      // ปิดหน้าปัจจุบัน
            new Admin();                    // เปิดหน้าเข้าสู่ระบบของแอดมิน
        }
    }
}

    

