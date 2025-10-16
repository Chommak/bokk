package UI;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import Lib.Room;

/**
 * 🏠 คลาส User2
 * หน้านี้คือหน้าสำหรับ "ผู้ใช้ทั่วไป" หลังจากล็อกอินสำเร็จ
 * ผู้ใช้สามารถเลือกหอพัก (Dorm) และจองห้องพักที่ต้องการได้
 * ระบบจะเชื่อมกับคลาส Room เพื่อเช็กสถานะห้องและอัปเดตข้อมูลการจอง
 */
public class User2 extends JFrame implements ActionListener {
    Container cp;
    JLabel name, id, dormLabel, dormSelectorLabel;
    JTextField t1, t2;
    JButton b1;
    JComboBox<String> dormCombo, dormSelectorCombo; // ช่องเลือกห้องและหอพัก
    JPanel imagePanel;
    private String selectedDorm; // ตัวแปรเก็บชื่อหอพักที่ถูกเลือกในปัจจุบัน

    public User2() {
        this.selectedDorm = "Dorm A"; // กำหนดค่าเริ่มต้นของหอพัก
        Initial();   // ตั้งค่าเริ่มต้น
        setComponent(); // เพิ่มและจัดตำแหน่ง Component
        Finally();   // ตั้งค่าหน้าจอขั้นสุดท้าย
    }

    /**
     * 🔧 ตั้งค่าเริ่มต้นของหน้าจอ
     * เช่น การสร้าง Container, Layout, และค่าพื้นฐานของตัวเลือก
     */
    public void Initial() {
        cp = this.getContentPane();
        cp.setLayout(null);

        // 🔽 สร้าง ComboBox สำหรับเลือกหอพัก
        dormSelectorCombo = new JComboBox<>();
        dormSelectorCombo.addItem("Dorm A");
        dormSelectorCombo.addItem("Dorm B");
        dormSelectorCombo.addItem("Dorm C");
        dormSelectorCombo.addItem("Dorm D");
        dormSelectorCombo.setSelectedItem(selectedDorm);

        // 🏢 โหลดรายชื่อห้องจากหอพักที่เลือก (เรียกจากคลาส Room)
        dormCombo = loadRoomsFromRoomClass(selectedDorm);
    }

    /**
     * ✅ ตรวจสอบว่าห้องที่เลือกว่างหรือไม่
     * ถ้าว่าง → ปุ่ม "reserve" จะกดได้
     * ถ้าไม่ว่าง → ปุ่มจะเป็นสีเทาและกดไม่ได้
     */
    private void checkRoomAvailability() {
        String selectedRoom = (String) dormCombo.getSelectedItem();
        if (selectedRoom != null) {
            boolean isAvailable = Room.isRoomAvailableStatic(selectedRoom); // ตรวจสอบสถานะห้อง

            b1.setEnabled(isAvailable); // เปิดหรือปิดปุ่มจอง

            if (!isAvailable) {
                b1.setBackground(Color.GRAY);
                b1.setForeground(Color.WHITE);
            } else {
                b1.setBackground(Color.pink);
                b1.setForeground(Color.black);
            }
        }
    }

    /**
     * 🎨 จัดวาง Component ทั้งหมดบนหน้าจอ
     */
    public void setComponent() {
        // ป้ายชื่อเลือกหอพัก
        dormSelectorLabel = new JLabel("Select Dorm");
        dormSelectorLabel.setBounds(140, 20, 100, 30);
        dormSelectorLabel.setFont(new Font("Bold", Font.BOLD, 16));
        dormSelectorLabel.setForeground(Color.black);
        cp.add(dormSelectorLabel);

        // ช่องเลือกหอพัก
        dormSelectorCombo.setBounds(100, 50, 200, 35);
        dormSelectorCombo.setFont(new Font("Arial", Font.BOLD, 14));
        cp.add(dormSelectorCombo);

        // ป้ายชื่อรายชื่อห้อง
        dormLabel = new JLabel("Room List");
        dormLabel.setBounds(140, 100, 100, 30);
        dormLabel.setFont(new Font("Bold", Font.BOLD, 16));
        dormLabel.setForeground(Color.black);
        cp.add(dormLabel);

        // ช่องเลือกห้องพัก
        dormCombo.setBounds(100, 140, 200, 35);
        dormCombo.setFont(new Font("Arial", Font.BOLD, 14));
        cp.add(dormCombo);

        // ปุ่มสำหรับจองห้อง
        b1 = new JButton("reserve");
        b1.setBounds(150, 200, 100, 30);
        b1.setFont(new Font("Arial", Font.BOLD, 14));
        b1.setForeground(Color.black);
        b1.setBackground(Color.pink);
        b1.addActionListener(this);
        cp.add(b1);

        // เพิ่ม event ให้ ComboBox ทั้ง 2 ตัว
        dormCombo.addActionListener(this);
        dormSelectorCombo.addActionListener(this);

        // ตรวจสอบสถานะของห้องตั้งแต่เริ่มต้น
        checkRoomAvailability();
    }

    /**
     * 🖥️ ตั้งค่าหน้าจอสุดท้าย เช่น ขนาด, การแสดงผล, และตำแหน่ง
     */
    public void Finally() {
        this.setTitle("User");
        this.setSize(400, 300);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    /**
     * 🔄 เมื่อผู้ใช้เปลี่ยนหอพัก ระบบจะโหลดรายชื่อห้องใหม่จากคลาส Room
     */
    private void changeDorm() {
        String newDorm = (String) dormSelectorCombo.getSelectedItem();
        if (newDorm != null && !newDorm.equals(selectedDorm)) {
            selectedDorm = newDorm;

            // เคลียร์ห้องเก่าทั้งหมดแล้วเพิ่มห้องใหม่จากหอที่เลือก
            dormCombo.removeAllItems();
            List<String> rooms = Room.getRoomsByDormStatic(selectedDorm);
            for (String room : rooms) {
                dormCombo.addItem(room);
            }

            // ตรวจสอบสถานะของห้องใหม่
            checkRoomAvailability();
        }
    }

    /**
     * 📥 โหลดรายชื่อห้องทั้งหมดของหอพักจากคลาส Room
     * ใช้ตอนเริ่มต้นโปรแกรมหรือเปลี่ยนหอ
     */
    private JComboBox<String> loadRoomsFromRoomClass(String dormName) {
        JComboBox<String> tmp = new JComboBox<>();
        List<String> rooms = Room.getRoomsByDormStatic(dormName);

        for (String room : rooms) {
            tmp.addItem(room);
        }
        return tmp;
    }

    /**
     * 🏷️ ระบบจองห้อง
     * ตรวจสอบว่าห้องยังว่างหรือไม่ และจองห้องผ่าน Room.reserveRoomStatic()
     * หากจองสำเร็จ จะอัปเดตสถานะห้องและแจ้งผู้ใช้ผ่าน Pop-up
     */
    private void reserveRoom() {
        String selectedRoom = (String) dormCombo.getSelectedItem();
        if (selectedRoom != null && Room.isRoomAvailableStatic(selectedRoom)) {
            boolean success = Room.reserveRoomStatic(selectedDorm, selectedRoom);

            if (success) {
                // โหลดห้องใหม่จากไฟล์ (อัปเดตสถานะ)
                dormCombo.removeAllItems();
                List<String> rooms = Room.getRoomsByDormStatic(selectedDorm);
                for (String room : rooms) {
                    dormCombo.addItem(room);
                }

                // แสดงห้องที่ถูกจอง
                dormCombo.setSelectedItem(selectedRoom + " Currently booking");

                // ตรวจสอบสถานะใหม่อีกครั้ง
                checkRoomAvailability();

                JOptionPane.showMessageDialog(this,
                        "Booking " + selectedRoom + " is currently booking. Waiting to contact you.",
                        "Currently booking",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    /**
     * 🎯 การควบคุมเหตุการณ์เมื่อผู้ใช้คลิกปุ่มหรือเปลี่ยนค่าใน ComboBox
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            // ✅ ปุ่มจองห้อง
            String selectedRoom = (String) dormCombo.getSelectedItem();
            if (selectedRoom != null) {
                if (Room.isRoomAvailableStatic(selectedRoom)) {
                    reserveRoom();   // จองห้อง
                    new Userinfo();  // เปิดหน้ากรอกข้อมูลผู้จอง
                } else {
                    JOptionPane.showMessageDialog(this,
                            "This room is not available for booking!",
                            "Booking Not Available",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        } else if (e.getSource() == dormCombo) {
            // 🔄 เมื่อผู้ใช้เปลี่ยนห้องที่เลือก
            checkRoomAvailability();
        } else if (e.getSource() == dormSelectorCombo) {
            // 🏢 เมื่อผู้ใช้เปลี่ยนหอพัก
            changeDorm();
        }
    }
}

