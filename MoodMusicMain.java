package CC;

import II.IMoodFrame;
import javax.swing.*;
import java.awt.*;

public class MoodMusicMain extends JFrame implements IMoodFrame {

    public MoodMusicMain() {
        setTitle("Mood Music");
        setSize(600, 750);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel background = new JPanel();
        background.setLayout(null);
        background.setBackground(new Color(135, 206, 250));
        background.setBounds(0, 0, 600, 850);
        add(background);

        JTextField heading = new JTextField("Your Mood, Your Music");
        heading.setBounds(150, 0, 300, 30);
        heading.setHorizontalAlignment(JTextField.CENTER);
        heading.setEditable(false);
        heading.setBackground(Color.WHITE);
        heading.setForeground(Color.BLUE);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        background.add(heading);

        JLabel topLabel = new JLabel(new ImageIcon("../PP/top.gif"));
        topLabel.setBounds(0, 70, 600, 150);
        background.add(topLabel);

        JButton happyButton = new JButton("Enter Happy Music");
        happyButton.setBounds(200, 240, 200, 30);
        happyButton.setBackground(Color.PINK);
        happyButton.addActionListener(e -> new HappyFrame());
        background.add(happyButton);

        JLabel sadLabel = new JLabel(new ImageIcon("../PP/s1.gif"));
        sadLabel.setBounds(0, 290, 600, 150);
        background.add(sadLabel);

        JButton sadButton = new JButton("Enter Sad Music");
        sadButton.setBounds(200, 460, 200, 30);
        sadButton.setBackground(Color.CYAN);
        sadButton.addActionListener(e -> new SadFrame());
        background.add(sadButton);

        JLabel angryLabel = new JLabel(new ImageIcon("../PP/p1.gif"));
        angryLabel.setBounds(0, 510, 600, 150);
        background.add(angryLabel);

        JButton phonkButton = new JButton("Enter Phonk Music");
        phonkButton.setBounds(200, 680, 200, 30);
        phonkButton.setBackground(Color.ORANGE);
        phonkButton.addActionListener(e -> new PhonkFrame());
        background.add(phonkButton);

        setVisible(true);
    }

    @Override
    public void showFrame() {
        setVisible(true);
    }

    public static void main(String[] args) {
        new MoodMusicMain();
    }
}
