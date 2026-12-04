package Dashboards;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class Login extends JFrame {
    private final JButton signIn;
    private final JTextField userTf = new JTextField();
    private final JPasswordField passTf = new JPasswordField();

    public Login() {
        super("Hogwarts | Login");
        JLabel bg = AuthUI.background(this, "image/loginbg-01.jpg");
        AuthUI.field(bg, "Student ID", userTf, 728, 205, 270);
        AuthUI.field(bg, "Password", passTf, 728, 290, 270);
        signIn = AuthUI.button(bg, "Login", 728, 382, 270, 44, true);
        JButton signUp = AuthUI.button(bg, "Create an account", 728, 442, 270, 30, false);
        JButton forgot = AuthUI.button(bg, "Forgot password?", 728, 480, 270, 30, false);
        signUp.addActionListener(e -> { new Registration().setVisible(true); dispose(); });
        forgot.addActionListener(e -> JOptionPane.showMessageDialog(this, "Contact the administrator to reset your password."));
        getRootPane().setDefaultButton(signIn);
        // sign in process
        signIn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == signIn) {
                    String username = userTf.getText().trim();
                    String password = new String(passTf.getPassword());

                    String validationMessage = validateLogin(username, password);
                    if (validationMessage.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Login Successful!");
                        // Set the current user in the session
                        UserSession.setCurrentUser(username);
                        HomePage h1 = new HomePage();
                        h1.setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, validationMessage);
                    }
                }
            }

            private String validateLogin(String username, String password) {
                if (!Records.id(username)) return "Invalid user ID.";
                String message = ""; // Variable to store the message

                String txtFilename = "data/" + username + ".txt";
                File txtFile = new File(txtFilename);

                if (txtFile.exists()) { // Check if the file exists for the user
                    try (BufferedReader reader = new BufferedReader(new FileReader(txtFile))) {
                        String line;
                        boolean passwordMatch = false; // Flag to check if password matches
                        while ((line = reader.readLine()) != null) {
                            if (line.startsWith("Info:")) {
                                String[] data = line.split(",");
                                if (data.length >= 4 && data[2].equals(username) && Records.verify(password,data[3])) {
                                    passwordMatch = true;
                                    break;
                                }
                            }
                        }
                        if (!passwordMatch) {
                            message = "Invalid userID or password.";
                        }
                    } catch (IOException ex) {
                        message = "Unable to read user account.";
                    }
                } else {

                    message = "User not found.";
                }

                return message;
            }
        });
    }

}
