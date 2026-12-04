package Dashboards;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

final class AuthUI {
    static final Color GOLD = new Color(211, 170, 110);
    static final Color IVORY = new Color(250, 241, 225);
    static JLabel background(JFrame frame, String path) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setIconImage(new ImageIcon("image/icon-01.png").getImage());
        JLabel bg = new JLabel(new ImageIcon(path));
        bg.setLayout(null);
        bg.setPreferredSize(new Dimension(1080, 650));
        frame.setContentPane(bg);
        frame.pack();
        frame.setLocationRelativeTo(null);
        return bg;
    }
    static void field(JLabel bg, String name, JTextField field, int x, int y, int width) {
        JLabel label = new JLabel(name);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(IVORY);
        label.setBounds(x,y,width,22);
        bg.add(label);
        field.setBounds(x,y+26,width,40);
        field.setFont(new Font("SansSerif", Font.PLAIN, 15));
        field.setForeground(IVORY);
        field.setCaretColor(IVORY);
        field.setSelectionColor(new Color(116,81,43));
        field.setOpaque(false);
        field.setBorder(new EmptyBorder(0,12,0,12));
        JPanel shell = new JPanel(null) {
            protected void paintComponent(Graphics g) {
                Graphics2D p = (Graphics2D)g.create();
                p.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                p.setColor(new Color(15,16,19,220));
                p.fillRoundRect(0,0,getWidth()-1,getHeight()-1,12,12);
                p.setColor(field.hasFocus()?GOLD:new Color(150,125,94));
                p.drawRoundRect(0,0,getWidth()-1,getHeight()-1,12,12);
                p.dispose();
            }
        };
        shell.setOpaque(false);
        shell.setBounds(x,y+26,width,40);
        field.setBounds(0,0,width,40);
        shell.add(field);
        bg.add(shell);
        field.addFocusListener(new java.awt.event.FocusAdapter(){
            public void focusGained(java.awt.event.FocusEvent e){shell.repaint();}
            public void focusLost(java.awt.event.FocusEvent e){shell.repaint();}
        });
        label.setLabelFor(field);
    }
    static JButton button(JLabel bg,String text,int x,int y,int w,int h,boolean primary) {
        JButton b = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D p=(Graphics2D)g.create();
                p.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                if(primary || getModel().isRollover() || hasFocus()) {
                    p.setColor(primary?(getModel().isPressed()?new Color(166,122,70):getModel().isRollover()?new Color(232,193,132):GOLD):new Color(25,20,16,180));
                    p.fillRoundRect(0,0,getWidth()-1,getHeight()-1,12,12);
                }
                if(hasFocus()){p.setColor(primary?Color.WHITE:GOLD);p.drawRoundRect(1,1,getWidth()-3,getHeight()-3,12,12);}
                p.dispose();
                super.paintComponent(g);
            }
        };
        b.setBounds(x,y,w,h);
        b.setFont(new Font("SansSerif",Font.BOLD,primary?17:13));
        b.setForeground(primary?new Color(32,23,15):IVORY);
        b.setOpaque(false); b.setContentAreaFilled(false); b.setBorderPainted(false); b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bg.add(b); return b;
    }
}
