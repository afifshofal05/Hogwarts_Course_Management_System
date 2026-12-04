package Dashboards;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
public final class Theme {
 public static final Color GOLD=new Color(218,185,119), IVORY=new Color(245,237,219), DARK=new Color(17,25,38);
 public static void button(JButton b, boolean active) {
  b.setForeground(active?GOLD:IVORY); b.setBackground(active?new Color(75,52,38):DARK);
  b.setOpaque(true); b.setContentAreaFilled(true); b.setBorderPainted(true); b.setFocusPainted(false);
  b.setBorder(new LineBorder(active?GOLD:new Color(100,83,60),1,true));
  b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  Color base=b.getBackground(); b.addMouseListener(new java.awt.event.MouseAdapter(){public void mouseEntered(java.awt.event.MouseEvent e){b.setBackground(new Color(66,53,43));} public void mouseExited(java.awt.event.MouseEvent e){b.setBackground(base);}});
 }
 public static void addLogout(JComponent parent, JFrame window) {
  JButton logout = new JButton("Logout");
  logout.setBounds(42,550,180,36);
  logout.setFont(new Font("SansSerif",Font.BOLD,20));
  button(logout,false);
  parent.add(logout);
  logout.addActionListener(e -> {
   if(JOptionPane.showConfirmDialog(window,"Are you sure you want to log out?","Logout Confirmation",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
    UserSession.setCurrentUser(null);
    new Login().setVisible(true);
    window.dispose();
   }
  });
 }
 public static void field(JTextField f){f.setForeground(IVORY);f.setCaretColor(GOLD);f.setBackground(DARK);f.setOpaque(true);f.setBorder(BorderFactory.createCompoundBorder(new LineBorder(GOLD),new EmptyBorder(3,8,3,8)));}
 public static JScrollPane scroll(JComponent c){JScrollPane s=new JScrollPane(c);s.setBorder(new LineBorder(GOLD));s.getViewport().setBackground(DARK);s.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);s.getVerticalScrollBar().setUnitIncrement(20);return s;}
 public static JTable table(java.util.List<String[]> rows){javax.swing.table.DefaultTableModel m=new javax.swing.table.DefaultTableModel(new String[]{"Course name","Code","Credits"},0){public boolean isCellEditable(int r,int c){return false;}};for(String[] r:rows)m.addRow(r);JTable t=new JTable(m);t.setBackground(DARK);t.setForeground(IVORY);t.setSelectionBackground(new Color(83,64,43));t.setSelectionForeground(IVORY);t.setGridColor(new Color(57,64,74));t.setRowHeight(36);t.setFont(new Font("SansSerif",0,14));t.getTableHeader().setBackground(DARK);t.getTableHeader().setForeground(GOLD);t.getTableHeader().setReorderingAllowed(false);t.setFillsViewportHeight(true);return t;}
}
