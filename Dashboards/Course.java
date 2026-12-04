package Dashboards;
import Dashboards.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.BufferedReader;

public class Course extends JFrame implements ActionListener{
  private JTextField search; 
  private JButton profile,course,home,sc;
  private JLabel title;
  private JLabel profilePictureLabel,courseBg;
  private String dpPath;
  Font infoFont = new Font("Helvetica", Font.PLAIN, 15);

  public Course() {
    super("Courses");

    ImageIcon icon = new ImageIcon("image/icon-01.png");
    setIconImage(icon.getImage());

    // Set the window size
    setSize(1080, 650);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setResizable(false);

    // Center the frame on the screen
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    setLocation((screenSize.width - getWidth()) / 2, (screenSize.height - getHeight()) / 2);

    // Panel for the HomePage form
    JPanel panel = new JPanel();
    panel.setLayout(null);
    this.add(panel);

    // Add background image
    ImageIcon homeImg = new ImageIcon("image/home.jpg");
    Image img = homeImg.getImage().getScaledInstance(getWidth(), getHeight(), Image.SCALE_SMOOTH);
    courseBg = new JLabel(new ImageIcon(img));
    courseBg.setBounds(0, 0, getWidth(), getHeight());
    panel.add(courseBg);

    home = new JButton("Home");
    home.setBounds(42, 330, 180, 36);
    home.setFont(new Font("Helvetica", Font.BOLD, 22));
    home.setOpaque(false);
    home.setForeground(Theme.IVORY);
    home.setContentAreaFilled(false);
    home.setBorderPainted(false);
    home.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    Theme.button(home, false);
    courseBg.add(home);

    home.addActionListener(new ActionListener() {
   
      public void actionPerformed(ActionEvent e){
        HomePage frame = new HomePage();
        frame.setVisible(true);
        dispose();
      }
    });


    course = new JButton("Course");
    course.setBounds(42, 385, 180, 36);
    course.setFont(new Font("Helvetica", Font.BOLD, 22));
    course.setOpaque(false);
    course.setForeground(Theme.IVORY);
    course.setContentAreaFilled(false);
    course.setBorderPainted(false);
    course.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    Theme.button(course, true);
    courseBg.add(course);


    readAndDisplayCoursesFromFile();

    JButton uploadImg = new JButton("Upload Image");
    uploadImg.setBounds(70,240,130,25);
    uploadImg.setOpaque(false);
    uploadImg.setBorderPainted(false);
    uploadImg.setFocusable(false);
    uploadImg.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    Theme.button(uploadImg, false);
    courseBg.add(uploadImg);

    uploadImg.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Images", "png", "jpg", "jpeg", "gif"));
                int returnValue = fileChooser.showOpenDialog(null);
                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    try { java.awt.image.BufferedImage pic=javax.imageio.ImageIO.read(selectedFile); if(pic==null) throw new IOException("Invalid image"); File folder=new File("data/photos"); folder.mkdirs(); File target=new File(folder,UserSession.getCurrentUser()+".png"); javax.imageio.ImageIO.write(pic,"png",target); dpPath=target.getPath(); } catch(IOException ex){JOptionPane.showMessageDialog(null,"Unable to read or save image.");return;} // Save the selected file path
                    JOptionPane.showMessageDialog(null, "Image Uploaded Successfully");

                    // Update profile picture label and save the path in the user's text file
                    updateProfilePicturePath(UserSession.getCurrentUser(), dpPath);
                    showProfilePicture(dpPath);
                }
            }
        });

    profilePictureLabel = new JLabel();
    profilePictureLabel.setBounds(58, 85, 150, 150);
    profilePictureLabel.setHorizontalAlignment(JLabel.CENTER);
    profilePictureLabel.setVerticalAlignment(JLabel.CENTER);
    courseBg.add(profilePictureLabel);

    sc = new JButton("Search");
    sc.setBounds(42, 440, 180, 36);
    sc.setFont(new Font("Helvetica", Font.BOLD, 22));
    sc.setOpaque(false);
    sc.setForeground(Theme.IVORY);
    sc.setContentAreaFilled(false);
    sc.setBorderPainted(false);
    sc.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    Theme.button(sc, false);
    courseBg.add(sc);

    sc.addActionListener(new ActionListener() {
    
      public void actionPerformed(ActionEvent e){
        search frame = new search();
        frame.setVisible(true);
        dispose();
      }
    });


    profile = new JButton("Profile");
    profile.setBounds(42, 495, 180, 36);
    profile.setFont(new Font("Helvetica", Font.BOLD, 22));
    profile.setOpaque(false);
    profile.setForeground(Theme.IVORY);
    profile.setContentAreaFilled(false);
    profile.setBorderPainted(false);
    profile.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    Theme.button(profile, false);
    courseBg.add(profile);

    profile.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e){
        Profile frame = new Profile();
        frame.setVisible(true);
        dispose();
      }
    });


    Theme.addLogout(courseBg, this);

    title = new JLabel("Available Courses");
    title.setBounds(425, 35, 330, 45);
    title.setFont(new Font("Century",Font.BOLD,27));
    title.setForeground(Theme.GOLD); title.setHorizontalAlignment(SwingConstants.CENTER);
    courseBg.add(title);

    //..................... Picture upload .............................
    
    String currentUser = UserSession.getCurrentUser();
    String profilePicturePath = getLatestProfilePicturePath(currentUser);
    if (!profilePicturePath.isEmpty()) {
    showProfilePicture(profilePicturePath);
}
}
    private void updateProfilePicturePath(String username, String dpPath) {
    removeProfilePicturePath(username);
    
    try {
        FileWriter writer = new FileWriter("data/" + username + ".txt", true);
        writer.write("\nProfilePicturePath:" + dpPath);
        writer.close();
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error while updating profile picture path!");
        e.printStackTrace();
    }
  }
    private String getLatestProfilePicturePath(String username) {
    String profilePicturePath = "";
    try (BufferedReader reader = new BufferedReader(new FileReader("data/" + username + ".txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.startsWith("ProfilePicturePath:")) {
                profilePicturePath = line.substring("ProfilePicturePath:".length());
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return profilePicturePath;
}
    private void showProfilePicture(String dpPath) {
    ImageIcon profilePic = new ImageIcon(dpPath);
    profilePic.setImage(profilePic.getImage().getScaledInstance(profilePictureLabel.getWidth(), profilePictureLabel.getHeight(), Image.SCALE_SMOOTH));
    profilePictureLabel.setIcon(profilePic);
}
    private String getProfilePicturePath(String username) {
    String profilePicturePath = "";
    try (BufferedReader reader = new BufferedReader(new FileReader("data/" + username + ".txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.startsWith("ProfilePicturePath:")) {
                profilePicturePath = line.substring("ProfilePicturePath:".length());
                break;
            }
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    return profilePicturePath;
}
private void removeProfilePicturePath(String username) {
    try {
        File file = new File("data/" + username + ".txt");
        FileReader fr = new FileReader(file);
        BufferedReader br = new BufferedReader(fr);
        StringBuffer sb = new StringBuffer();
        String line;
        while ((line = br.readLine()) != null) {
            if (!line.startsWith("ProfilePicturePath:")) {
                sb.append(line + "\n");
            }
        }
        fr.close();
        br.close();
        FileWriter fw = new FileWriter(file);
        fw.write(sb.toString());
        fw.close();
    } catch (IOException e) {
        e.printStackTrace();
    }
}

    private void readAndDisplayCoursesFromFile(){
 try {java.util.List<String[]> rows=new CourseData().find(""); JTable table=Theme.table(rows); JScrollPane pane=Theme.scroll(table);pane.setBounds(300,175,735,350);courseBg.add(pane);
 JButton enroll=new JButton("Enroll selected course");Theme.button(enroll,true);enroll.setBounds(300,540,240,36);courseBg.add(enroll);enroll.addActionListener(e->{int i=table.getSelectedRow();if(i<0){JOptionPane.showMessageDialog(this,"Select a course first.");return;}addCourseToUserProfile(rows.get(i));});
 }catch(java.io.UncheckedIOException e){JOptionPane.showMessageDialog(this,"Unable to load course catalog.");}}
 private void addCourseToUserProfile(String[] course){
 File file=new File("data/"+UserSession.getCurrentUser()+".txt");try{java.util.List<String> lines=java.nio.file.Files.readAllLines(file.toPath());for(String line:lines)if(line.startsWith("Course:")){String[] row=CourseData.parse(line.substring(7));if(row!=null){if(row[1].equalsIgnoreCase(course[1])){JOptionPane.showMessageDialog(this,"Already enrolled.");return;}}}try(FileWriter w=new FileWriter(file,true)){w.write("\nCourse:"+String.join(",",course));}JOptionPane.showMessageDialog(this,"Course enrolled successfully.");}catch(IOException e){JOptionPane.showMessageDialog(this,"Unable to save enrollment.");}}
 public void actionPerformed(ActionEvent e) {}
}
