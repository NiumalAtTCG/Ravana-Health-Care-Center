/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import static GUI.Main.jLabel8;
import Model.Admin_Beans;
import Model.MySQL;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import static java.lang.Thread.sleep;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Vector;
import javax.swing.ImageIcon;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author User
 */
public class Admin_Dashboard extends javax.swing.JFrame {

    private Admin_Beans admin_Beans;
    private Doct_Table doc_Table;
    private Phar_Tabel phar_Table;
    private Staff_Table staff_Table;

    public void setAdminBean(Admin_Beans adminUserBean) {
        this.admin_Beans = adminUserBean;

     jLabel3.setText("<html>MR : &nbsp;&nbsp " + admin_Beans.getUsername() + "</html>");


    }

    JLabel animateJlabel, month, year, date, time, time2;

    /**
     * Creates new form Admin_Dashboard
     */
    public Admin_Dashboard() {

        //-_-_-_-_-_* Time Code *_-_-_-_-_-_-_
        month = new JLabel();
        month.setBounds(30, 120, 150, 18);
        Font mont = new Font("Calibri", Font.PLAIN, 10);
        month.setFont(mont);
        month.setForeground(Color.CYAN);
        add(month);

        date = new JLabel();
        date.setBounds(30, 95, 120, 20);
        Font dat = new Font("Calibri", Font.PLAIN, 18);
        month.setFont(dat);
        date.setForeground(Color.CYAN);
        add(date);

        year = new JLabel();
        year.setBounds(890, 10, 50, 30);
        year.setForeground(Color.CYAN);
        add(year);

        String dayNames[] = new DateFormatSymbols().getWeekdays();
        Calendar da2 = Calendar.getInstance();
        date.setText(dayNames[da2.get(Calendar.DAY_OF_WEEK)]);

        Calendar cac = Calendar.getInstance();

        int day1 = cac.get(Calendar.DATE);
        int month1 = cac.get(Calendar.MONTH) + 1;
        int year1 = cac.get(Calendar.YEAR);
        //year.setText(String.valueOf(year1)); 
        month.setText(String.valueOf(month1 + "/" + day1 + "/" + year1));

        final DateFormat df = new SimpleDateFormat("hh:mm:ss");
        final DateFormat dfd1 = new SimpleDateFormat(" a");

        time = new JLabel();
        time.setBounds(25, 55, 170, 35);
        Font tif = new Font("DS-digital", Font.PLAIN, 48);
        time.setFont(tif);
        time.setForeground(Color.CYAN);
        add(time);

        time2 = new JLabel();
        time2.setBounds(180, 75, 60, 20);
        Font tif2 = new Font("Calibri", Font.PLAIN, 20);
        time2.setFont(tif2);
        time2.setForeground(Color.CYAN);
        add(time2);

        javax.swing.Timer timer = new javax.swing.Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Calendar now = Calendar.getInstance();

                time.setText(df.format(now.getTime()));
                time2.setText(dfd1.format(now.getTime()));

            }
        });
        timer.start();
        initComponents();

        //-_-_-_-_ * LEFT ANIMATION * _-_-_-_-_-_-_
        Thread ani1 = new Thread() {
            @Override
            public void run() {
                for (int j = 1; j <= 2; j++) {
                    for (int lk = 1; lk <= 72; lk++) {
                        jLabel1.setIcon(new ImageIcon(getClass().getResource("/resources/adminAnima/" + lk + ".png")));
                        // anima1.setIcon(new ImageIcon(getClass().getResource("images/anima/"+lk+".png")));
                        try {
                            sleep(20);
                        } catch (InterruptedException ex) {
                        }
                        try {

                            Thread.sleep(20);
                            if (j == 2) {
                                j = 0;
                            }
                            //  down();

                        } catch (InterruptedException ie) {
                            System.out.println(ie.getMessage());
                        }
                    }
                }
            }
        };
        ani1.start();

//-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
        jPanel1.setBackground(new Color(0, 0, 0, 125));

        //-_-_-_-_ * LEFT ANIMATION * _-_-_-_-_-_-_
//-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
    }

    public void addDoc_Table() {
        if (doc_Table == null) {
            this.setDoc_Table(new Doct_Table(this));
            jPanel2.add(doc_Table, BorderLayout.CENTER);
            SwingUtilities.updateComponentTreeUI(jPanel2);

        }

    }

    public void remove_addDoc_Table() {
        jPanel2.remove(this.doc_Table);
        this.doc_Table = null;
        SwingUtilities.updateComponentTreeUI(jPanel2);
    }

    public void addPhar_Table() {
        if (phar_Table == null) {
            this.setPhar_Table(new Phar_Tabel(this));
            jPanel2.add(phar_Table, BorderLayout.CENTER);
            SwingUtilities.updateComponentTreeUI(jPanel2);

        }

    }

    public void remove_addPhar_Table() {
        jPanel2.remove(this.phar_Table);
        this.phar_Table = null;
        SwingUtilities.updateComponentTreeUI(jPanel2);
    }

    public void addStaff_Table() {
        if (staff_Table == null) {
            this.setStaff_Table(new Staff_Table(this));
            jPanel2.add(staff_Table, BorderLayout.CENTER);
            SwingUtilities.updateComponentTreeUI(jPanel2);

        }

    }

    public void remove_addStaff_Table() {
        jPanel2.remove(this.staff_Table);
        this.staff_Table = null;
        SwingUtilities.updateComponentTreeUI(jPanel2);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        doc_btn = new javax.swing.JLabel();
        pharm_btn = new javax.swing.JLabel();
        staff_btn = new javax.swing.JLabel();
        text_AdminDashboard = new javax.swing.JLabel();
        frame = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        titlebar = new javax.swing.JLabel();
        bg_img = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        close_btn = new javax.swing.JLabel();
        Minimize_btn = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 0, 0));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("0KDBOLIDDA", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 170, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/DocRegisterProcess_Resources/displaynameframe.png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 145, -1, -1));

        jLabel1.setPreferredSize(new java.awt.Dimension(205, 159));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(737, 47, 180, 140));

        doc_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/doc_btn_after.png"))); // NOI18N
        doc_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        doc_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                doc_btnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                doc_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                doc_btnMouseExited(evt);
            }
        });
        getContentPane().add(doc_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 159, -1, -1));

        pharm_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/pharm_btn_after.png"))); // NOI18N
        pharm_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pharm_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pharm_btnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pharm_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pharm_btnMouseExited(evt);
            }
        });
        getContentPane().add(pharm_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(387, 158, -1, -1));

        staff_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/staff_btn_after.png"))); // NOI18N
        staff_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        staff_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                staff_btnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                staff_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                staff_btnMouseExited(evt);
            }
        });
        getContentPane().add(staff_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(549, 158, 110, -1));

        text_AdminDashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/ADMIN DASHBOARD_1.png"))); // NOI18N
        getContentPane().add(text_AdminDashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 90, -1, -1));

        frame.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/frame_1.png"))); // NOI18N
        getContentPane().add(frame, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 30, 940, 570));

        jPanel2.setOpaque(false);
        jPanel2.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 240, 920, 340));

        titlebar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/Group 85.png"))); // NOI18N
        getContentPane().add(titlebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 100, -1, -1));

        bg_img.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/bg_1.png"))); // NOI18N
        bg_img.setText("jLabel1");
        getContentPane().add(bg_img, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 951, 600));

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setOpaque(false);
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        close_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/exitb.png"))); // NOI18N
        close_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                close_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                close_btnMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                close_btnMousePressed(evt);
            }
        });
        jPanel1.add(close_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(918, 10, 20, 18));

        Minimize_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/minimise.png"))); // NOI18N
        Minimize_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Minimize_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Minimize_btnMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                Minimize_btnMousePressed(evt);
            }
        });
        jPanel1.add(Minimize_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 10, 18, 18));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 40));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void doc_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_doc_btnMouseEntered
        doc_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/doc_btn.png")));
    }//GEN-LAST:event_doc_btnMouseEntered

    private void doc_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_doc_btnMouseExited
        doc_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/doc_btn_after.png")));
    }//GEN-LAST:event_doc_btnMouseExited

    private void pharm_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pharm_btnMouseEntered
        pharm_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/phamar_btn.png")));
    }//GEN-LAST:event_pharm_btnMouseEntered

    private void pharm_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pharm_btnMouseExited
        pharm_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/pharm_btn_after.png")));
    }//GEN-LAST:event_pharm_btnMouseExited

    private void staff_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_staff_btnMouseEntered
        staff_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/staff_btn.png")));
    }//GEN-LAST:event_staff_btnMouseEntered

    private void staff_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_staff_btnMouseExited
        staff_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/staff_btn_after.png")));
    }//GEN-LAST:event_staff_btnMouseExited

    private void doc_btnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_doc_btnMouseClicked
        // TODO add your handling code here:

        addDoc_Table();

        if (phar_Table != null) {
            remove_addPhar_Table();
        }
        if (staff_Table != null) {
            this.remove_addStaff_Table();
        }


    }//GEN-LAST:event_doc_btnMouseClicked

    private void close_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close_btnMouseEntered
        close_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/exitb_active.png")));
    }//GEN-LAST:event_close_btnMouseEntered

    private void close_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close_btnMouseExited
        close_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/exitb.png")));
    }//GEN-LAST:event_close_btnMouseExited

    private void close_btnMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close_btnMousePressed
        CloseWindow close = new CloseWindow();
    }//GEN-LAST:event_close_btnMousePressed

    private void Minimize_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Minimize_btnMouseEntered
        Minimize_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/minimise_ACTIVE.png")));
    }//GEN-LAST:event_Minimize_btnMouseEntered

    private void Minimize_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Minimize_btnMouseExited
        Minimize_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/minimise.png")));
    }//GEN-LAST:event_Minimize_btnMouseExited

    private void Minimize_btnMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Minimize_btnMousePressed
        setState(Main.ICONIFIED);
    }//GEN-LAST:event_Minimize_btnMousePressed

    private void pharm_btnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pharm_btnMouseClicked
        // TODO add your handling code here:

        addPhar_Table();

        if (staff_Table != null) {
            this.remove_addStaff_Table();
        }
        if (doc_Table != null) {
            this.remove_addDoc_Table();
        }


    }//GEN-LAST:event_pharm_btnMouseClicked

    private void staff_btnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_staff_btnMouseClicked
        // TODO add your handling code here:

        addStaff_Table();
        if (phar_Table != null) {
            remove_addPhar_Table();
        }
        if (doc_Table != null) {
            remove_addDoc_Table();
        }


    }//GEN-LAST:event_staff_btnMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        FlatDarkLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Admin_Dashboard frame = new Admin_Dashboard();
                frame.setVisible(true);
                frame.setBackground(new Color(6, 6, 6, 245));

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Minimize_btn;
    private javax.swing.JLabel bg_img;
    private javax.swing.JLabel close_btn;
    private javax.swing.JLabel doc_btn;
    private javax.swing.JLabel frame;
    public static javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel pharm_btn;
    private javax.swing.JLabel staff_btn;
    private javax.swing.JLabel text_AdminDashboard;
    private javax.swing.JLabel titlebar;
    // End of variables declaration//GEN-END:variables
  /**
     * @param doc_Table the doc_Table to set
     */
    private void setDoc_Table(Doct_Table doc_Table) {
        this.doc_Table = doc_Table;
    }

    private void setPhar_Table(Phar_Tabel phar_Table) {
        this.phar_Table = phar_Table;
    }

    private void setStaff_Table(Staff_Table staff_Table) {
        this.staff_Table = staff_Table;
    }

    
}
