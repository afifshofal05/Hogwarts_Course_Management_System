package Dashboards;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class Registration extends JFrame {
    private final JTextField userTf = new JTextField();
    private final JTextField userEmail = new JTextField();
    private final JTextField userID = new JTextField();
    private final JPasswordField confirmPasswordField = new JPasswordField();
    private final JButton registerButton;

    public Registration() {
        super("Hogwarts | Registration");
        JLabel bg = AuthUI.background(this, "image/regbg-01.jpg");
        JButton back = AuthUI.button(bg, "← Back", 76, 47, 85, 30, false);
        back.addActionListener(e -> { new Login().setVisible(true); dispose(); });
        AuthUI.field(bg, "Full Name", userTf, 115, 151, 370);
        AuthUI.field(bg, "Email Address", userEmail, 115, 235, 370);
        AuthUI.field(bg, "Student ID", userID, 115, 319, 370);
        AuthUI.field(bg, "Password", confirmPasswordField, 115, 403, 370);
        registerButton = AuthUI.button(bg, "Register", 115, 505, 370, 45, true);
        getRootPane().setDefaultButton(registerButton);
    // Action listener for the register button
    registerButton.addActionListener(new ActionListener() { 
      public void actionPerformed(ActionEvent e) {
         
        String username = userTf.getText().trim();
        String username2 = userEmail.getText().trim();
        String username3 = userID.getText().trim();
        String confirmPassword = new String(confirmPasswordField.getPassword());

         
        if (username.isEmpty() || username2.isEmpty() || username3.isEmpty() || confirmPassword.isEmpty()) {
          JOptionPane.showMessageDialog(Registration.this, "Please fill all the criteria");
        } 
        else if (!Records.id(username3) || !Records.field(username) || !Records.email(username2)) { JOptionPane.showMessageDialog(Registration.this,"Invalid ID, email or unsupported comma in input."); }
        else if (new File("data/"+username3+".txt").exists()) { JOptionPane.showMessageDialog(Registration.this,"User ID already exists."); }
        else if (confirmPassword.length() < 6) {
          JOptionPane.showMessageDialog(Registration.this, "Password must be at least 6 characters long.");
        }
        else {
          if (!saveUserData(username,username2,username3,confirmPassword)) return;
           
          //switching to login page when registration is done
          Login loginFrame = new Login();
          loginFrame.setVisible(true);
          dispose();
        }
      }
    });
  }

  private boolean saveUserData(String username, String username2, String username3, String confirmPassword) {
  try {
    java.nio.file.Files.write(java.nio.file.Paths.get("data",username3+".txt"), ("Info:"+username+","+username2+","+username3+","+Records.hash(confirmPassword)+"\n").getBytes(java.nio.charset.StandardCharsets.UTF_8), java.nio.file.StandardOpenOption.CREATE_NEW);

    JOptionPane.showMessageDialog(null, "Registration Successful"); return true;
  } catch (IOException e) {
    JOptionPane.showMessageDialog(null, "Error while saving user data!");
    e.printStackTrace(); return false;
  }
}

}
