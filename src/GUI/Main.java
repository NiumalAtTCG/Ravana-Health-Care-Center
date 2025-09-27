/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Model.Admin_Beans;
import Model.MySQL;
import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static java.lang.Thread.sleep;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;

/**
 *
 * @author umax
 */
public class Main extends javax.swing.JFrame {

    /**
     * Creates new form Main
     */
    JTextArea tax, bnk;
    JPanel animat1;
    JLabel animateJlabel, month, year, date, time, time2;
    public static JLabel anima;

    int j;

    JScrollPane scrollPane;
    private int currentLine = 0;
    final String newline = "\n";

    public static final String[] TEXT = new String[]{
        "Health Care",
        " System Pro v 1.0",
        "",
        "Rudevs Developers",
        "",
        "Hasindu Theekshana",
        "Tharusha Siriwardhana",
        "Hirusha Niumal Silva",
        "Kavishka Chathumal Kumaragama",
        "Gihan Pasindu",
        "Hariharan Varshaan",
        "Dileepa Rajapakshe",
        "Tharushi Wickramaarachchi ",
        "",
        "Kurunegala branch",
        "",
        "",
        "Software Application Development",
        "2024 Final Project",
        "Java Institute for Advanvced Technology",
        "Enjoy..."
    };

    public Main() {

        //-_-_-_-_-_-_* Text Animation *_-_-_-_-_-_-_-_-_-_-_-_
        animat1 = new JPanel();
        animat1.setBounds(650, 300, 150, 150);
        animat1.setOpaque(false);
        animat1.setLayout(null);
        add(animat1);

        tax = new JTextArea(40, 50);
        tax.setEditable(false);
        tax.setBackground(new Color(1, 1, 100, 0));
        tax.setForeground(Color.CYAN);
        tax.setBorder(null);
        Font fa2 = new Font("Calibri", Font.PLAIN, 14);
        tax.setFont(fa2);
        scrollPane = new JScrollPane(tax);
        scrollPane.setBounds(-2, -2, 180, 185);
        scrollPane.setOpaque(false);
        // scrollPane.getVerticalScrollBar().setBackground(new Color(192, 192, 128));      
        animat1.add(scrollPane);

        Timer timer3 = new Timer(400, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = TEXT[currentLine];
                tax.append(text + "\n");
                tax.setCaretPosition(tax.getText().length());
                currentLine++;
                if (currentLine >= TEXT.length) {
                    // ((Timer)e.getSource()).stop();

                    currentLine = 0;

                }
            }
        });

        timer3.start();

        //-_-_-_-_-_* Time Code *_-_-_-_-_-_-_
        month = new JLabel();
        month.setBounds(860, 127, 150, 18);
        Font mont = new Font("Calibri", Font.PLAIN, 20);
        month.setFont(mont);
        month.setForeground(Color.CYAN);
        add(month);

        date = new JLabel();
        date.setBounds(785, 127, 120, 17);
        Font dat = new Font("Calibri", Font.PLAIN, 18);
        month.setFont(dat);
        date.setForeground(Color.CYAN);
        add(date);

        year = new JLabel();
        year.setBounds(890, 90, 50, 30);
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
        time.setBounds(780, 50, 180, 40);
        Font tif = new Font("Ds-digital", Font.PLAIN, 48);
        time.setFont(tif);
        time.setForeground(Color.CYAN);
        add(time);

        time2 = new JLabel();
        time2.setBounds(888, 100, 60, 25);
        Font tif2 = new Font("Calibri", Font.PLAIN, 26);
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

//-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
        initComponents();

        jLabel15.setVisible(false);
        jLabel16.setVisible(false);
        jLabel17.setVisible(false);
        jLabel18.setVisible(false);

        jTextField2.setVisible(false);
        jPasswordField1.setVisible(false);

        jSeparator1.setVisible(false);
        jSeparator2.setVisible(false);

        setLayout(null);

        bnk = new JTextArea("+ | රාවණා Health Center | +");
        bnk.setForeground(Color.CYAN);
        bnk.setOpaque(false);
        bnk.setEditable(false);
        Font caw = new Font("Richardson Brand Revolution Blo", Font.BOLD, 18);
        bnk.setFont(caw);
        add(bnk);

        Thread snw = new Thread() {
            @Override
            public void run() {
                for (int j = 1; j <= 2; j++) {
                    for (int lk = 1; lk <= 10000; lk++) {
                        for (int i = -200; i < 360; i = i + 3) {
                            {
                                bnk.setBounds(i, 2, 950, 25);
                                //an.setIcon(new ImageIcon(getClass().getResource("images/"+lk+".png")));
                                try {

                                    sleep(100);
                                } catch (InterruptedException ex) {
                                }
                            }
                        }
                        //---------------
                        try {
                            Thread.sleep(4000);
                        } catch (InterruptedException ie) {
                            System.out.println(ie.getMessage());
                        }

                        //------------------------
                        for (int i = -140; i < 300; i = i + 6) {
                            {
                                bnk.setBounds(i, 2, 350, 25);
                                //an.setIcon(new ImageIcon(getClass().getResource("images/"+lk+".png")));
                                try {
                                    sleep(100);
                                } catch (InterruptedException ex) {
                                }
                            }
                        }
                        //-------------------------- 
                        try {
                            Thread.sleep(1200);
                        } catch (InterruptedException ie) {
                            System.out.println(ie.getMessage());
                        }

                    }
                }
            }
        };
        snw.start();

//-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel18 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jPasswordField1 = new javax.swing.JPasswordField();
        jSeparator1 = new javax.swing.JSeparator();
        jTextField2 = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        bg_imf = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 0, 0));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Group 13.png"))); // NOI18N
        jLabel18.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel18.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel18MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 400, 171, 110));

        jSeparator2.setBackground(new java.awt.Color(0, 102, 255));
        getContentPane().add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 368, 170, 2));

        jPasswordField1.setBackground(new java.awt.Color(51, 51, 51));
        jPasswordField1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPasswordField1.setForeground(new java.awt.Color(0, 204, 204));
        jPasswordField1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        getContentPane().add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 340, 170, 30));

        jSeparator1.setBackground(new java.awt.Color(0, 102, 255));
        getContentPane().add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 318, 170, 2));

        jTextField2.setBackground(new java.awt.Color(51, 51, 51));
        jTextField2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTextField2.setForeground(new java.awt.Color(0, 204, 204));
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        getContentPane().add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 290, 170, 30));

        jLabel17.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(0, 255, 255));
        jLabel17.setText("Password");
        getContentPane().add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 350, -1, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 255, 255));
        jLabel16.setText("User name");
        getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 300, -1, 20));

        jLabel15.setFont(new java.awt.Font("Tempus Sans ITC", 1, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 255, 255));
        jLabel15.setText("STAFF LOGIN");
        getContentPane().add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(415, 220, 120, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/right_side.png"))); // NOI18N
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 235, 331, 308));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/left_side.png"))); // NOI18N
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 235, 331, 308));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/pharmacy.png"))); // NOI18N
        jLabel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel12MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel12MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel12MouseExited(evt);
            }
        });
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 400, 191, 60));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/admin_Btn.png"))); // NOI18N
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel11MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel11MouseExited(evt);
            }
        });
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 345, 191, 60));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/staff.png"))); // NOI18N
        jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel10MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel10MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel10MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel10MousePressed(evt);
            }
        });
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 290, 191, 60));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Group 43.png"))); // NOI18N
        jLabel9.setToolTipText("");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 50, -1, -1));
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 121, 121));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Line 17.png"))); // NOI18N
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 50, 5, 120));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/Line 17.png"))); // NOI18N
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 50, 5, 120));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/login bar.png"))); // NOI18N
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 150, 463, 50));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/minimise.png"))); // NOI18N
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel3MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel3MousePressed(evt);
            }
        });
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(875, 7, 18, 18));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/exitb.png"))); // NOI18N
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel2MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jLabel2MousePressed(evt);
            }
        });
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 7, 18, 18));

        bg_imf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/bg_1.png"))); // NOI18N
        bg_imf.setText("jLabel1");
        getContentPane().add(bg_imf, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 951, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseEntered
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/exitb_active.png")));
    }//GEN-LAST:event_jLabel2MouseEntered

    private void jLabel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseExited
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/exitb.png")));
    }//GEN-LAST:event_jLabel2MouseExited

    private void jLabel2MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MousePressed
        CloseWindow close = new CloseWindow();
    }//GEN-LAST:event_jLabel2MousePressed

    private void jLabel3MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MousePressed
        setState(Main.ICONIFIED);
    }//GEN-LAST:event_jLabel3MousePressed

    private void jLabel3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseEntered
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/minimise_ACTIVE.png")));
    }//GEN-LAST:event_jLabel3MouseEntered

    private void jLabel3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseExited
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/minimise.png")));
    }//GEN-LAST:event_jLabel3MouseExited

    private void jLabel11MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseEntered
        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/admin hover.png")));
    }//GEN-LAST:event_jLabel11MouseEntered

    private void jLabel11MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseExited
        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AdminDashboard_Resources/admin_Btn.png")));
    }//GEN-LAST:event_jLabel11MouseExited

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        animat1.setVisible(false);

        // -_-_-_-_-_-_ * Left Animation *_-_-_-_-_-_
        Thread leftMove = new Thread() {
            @Override
            public void run() {
                for (int i = 19; i < 480; i = i + 3) {
                    jLabel13.setBounds(i, 235, 331, 308);
                    try {
                        sleep(10);
                    } catch (InterruptedException ex) {
                        System.out.println(ex.getMessage());
                    }

                }
            }
        };
        leftMove.start();

        //-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
        // -_-_-_-_-_-_ * Right Animation *_-_-_-_-_-_
        Thread RightMove = new Thread() {
            @Override
            public void run() {
                for (int i = 600; i >= 135; i = i - 3) {
                    jLabel14.setBounds(i, 235, 331, 308);
                    try {
                        sleep(10);
                    } catch (InterruptedException ex) {
                        System.out.println(ex.getMessage());
                    }
                }
            }
        };
        RightMove.start();

        //-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
        // -_-_-_-_-_-_ * BTN Hide Animation *_-_-_-_-_-_
        jLabel10.setVisible(false);
        jLabel11.setVisible(false);
        jLabel12.setVisible(false);

        jLabel15.setText("Doctor Login");
        jLabel15.setVisible(true);
        jLabel16.setVisible(true);
        jLabel17.setVisible(true);
        jTextField2.setVisible(true);
        jPasswordField1.setVisible(true);

        jSeparator1.setVisible(true);
        jSeparator2.setVisible(true);

        jLabel18.setVisible(true);

    }//GEN-LAST:event_jLabel11MouseClicked

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jLabel18MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel18MouseClicked

        String username = jTextField2.getText();
        String password = String.valueOf(jPasswordField1.getPassword());

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter your usernme", "Warning", JOptionPane.WARNING_MESSAGE);

        } else if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter your password", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                ResultSet resultSet = MySQL.execute("SELECT * FROM admin WHERE username='" + username + "' AND password='" + password + "'");

                if (resultSet.next()) {
                    String userName = resultSet.getString("username");
                    Admin_Beans admin_Beans= new Admin_Beans();
                    admin_Beans.setUsername(userName);

                    Admin_Dashboard ADB = new Admin_Dashboard();
                    ADB.setAdminBean(admin_Beans);

                    ADB.setVisible(true);
                    this.dispose();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

    }//GEN-LAST:event_jLabel18MouseClicked

    private void jLabel10MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MousePressed

    }//GEN-LAST:event_jLabel10MousePressed

    private void jLabel10MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseExited
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/staff.png")));
    }//GEN-LAST:event_jLabel10MouseExited

    private void jLabel10MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseEntered
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/staff_active.png")));
    }//GEN-LAST:event_jLabel10MouseEntered

    private void jLabel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseClicked
        animat1.setVisible(false);

        // -_-_-_-_-_-_ * Left Animation *_-_-_-_-_-_
        Thread leftMove = new Thread() {
            @Override
            public void run() {
                for (int i = 19; i < 480; i = i + 3) {
                    jLabel13.setBounds(i, 235, 331, 308);
                    try {
                        sleep(2);
                    } catch (InterruptedException ex) {
                        System.out.println(ex.getMessage());
                    }

                }
            }
        };
        leftMove.start();

        //-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
        // -_-_-_-_-_-_ * Right Animation *_-_-_-_-_-_
        Thread RightMove = new Thread() {
            @Override
            public void run() {
                for (int i = 600; i >= 135; i = i - 3) {
                    jLabel14.setBounds(i, 235, 331, 308);
                    try {
                        sleep(2);
                    } catch (InterruptedException ex) {
                        System.out.println(ex.getMessage());
                    }
                }
            }
        };
        RightMove.start();

        //-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
        // -_-_-_-_-_-_ * BTN Hide Animation *_-_-_-_-_-_
        jLabel10.setVisible(false);
        jLabel11.setVisible(false);
        jLabel12.setVisible(false);

        jLabel15.setVisible(true);
        jLabel16.setVisible(true);
        jLabel17.setVisible(true);
        jTextField2.setVisible(true);
        jPasswordField1.setVisible(true);

        jSeparator1.setVisible(true);
        jSeparator2.setVisible(true);

        jLabel18.setVisible(true);
    }//GEN-LAST:event_jLabel10MouseClicked

    private void jLabel12MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseExited
        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/pharmacy.png")));
    }//GEN-LAST:event_jLabel12MouseExited

    private void jLabel12MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseEntered
        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/pharmacy_active.png")));
    }//GEN-LAST:event_jLabel12MouseEntered

    private void jLabel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseClicked
        animat1.setVisible(false);

        // -_-_-_-_-_-_ * Left Animation *_-_-_-_-_-_
        Thread leftMove = new Thread() {
            @Override
            public void run() {
                for (int i = 19; i < 480; i = i + 3) {
                    jLabel13.setBounds(i, 235, 331, 308);
                    try {
                        sleep(10);
                    } catch (InterruptedException ex) {
                        System.out.println(ex.getMessage());
                    }

                }
            }
        };
        leftMove.start();

        //-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
        // -_-_-_-_-_-_ * Right Animation *_-_-_-_-_-_
        Thread RightMove = new Thread() {
            @Override
            public void run() {
                for (int i = 600; i >= 135; i = i - 3) {
                    jLabel14.setBounds(i, 235, 331, 308);
                    try {
                        sleep(10);
                    } catch (InterruptedException ex) {
                        System.out.println(ex.getMessage());
                    }
                }
            }
        };
        RightMove.start();

        //-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
        // -_-_-_-_-_-_ * BTN Hide Animation *_-_-_-_-_-_
        jLabel10.setVisible(false);
        jLabel11.setVisible(false);
        jLabel12.setVisible(false);

        jLabel15.setText("Pharmacist Login");
        jLabel15.setVisible(true);
        jLabel16.setVisible(true);
        jLabel17.setVisible(true);
        jTextField2.setVisible(true);
        jPasswordField1.setVisible(true);

        jSeparator1.setVisible(true);
        jSeparator2.setVisible(true);

        jLabel18.setVisible(true);
    }//GEN-LAST:event_jLabel12MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        FlatDarkLaf.setup();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Main frame = new Main();
                frame.setVisible(true);
                frame.setBackground(new Color(6, 6, 6, 245));

                //-_-_-_-_ * LEFT ANIMATION * _-_-_-_-_-_-_
                Thread ani1 = new Thread() {
                    @Override
                    public void run() {
                        for (int j = 1; j <= 2; j++) {
                            for (int lk = 1; lk <= 73; lk++) {
                                jLabel8.setIcon(new ImageIcon(getClass().getResource("/resources/anima/" + lk + ".png")));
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
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bg_imf;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    public static javax.swing.JLabel jLabel13;
    public static javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    public static javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
