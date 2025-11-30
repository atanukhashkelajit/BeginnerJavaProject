package CC;

import II.IMusicManager;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class PhonkFrame extends JFrame implements IMusicManager {
    private JTextArea resultArea;
    private JTextField addField, removeField, searchField;
    private final String fileName = "p.txt";

    public PhonkFrame() {
        setTitle("Phonk Music");
        setSize(600, 600);
        setLayout(null);
        getContentPane().setBackground(new Color(255, 160, 122));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel topGif = new JLabel(new ImageIcon("../PP/p.gif"));
        topGif.setBounds(0, 0, 600, 150);
        add(topGif);

        addField = createTextField(50, 170);
        add(addField);
        JButton addBtn = createButton("Add Music", 400, 170, Color.GREEN);
        addBtn.addActionListener(e -> addMusic(addField.getText()));
        add(addBtn);

        removeField = createTextField(50, 220);
        add(removeField);
        JButton removeBtn = createButton("Remove Music", 400, 220, Color.RED);
        removeBtn.addActionListener(e -> removeMusic(removeField.getText()));
        add(removeBtn);

        searchField = createTextField(50, 270);
        add(searchField);
        JButton searchBtn = createButton("Search Music", 400, 270, Color.ORANGE);
        searchBtn.addActionListener(e -> searchMusic(searchField.getText()));
        add(searchBtn);

        JButton showListBtn = createButton("Show List", 50, 320, Color.BLUE);
        showListBtn.addActionListener(e -> showMusicList());
        add(showListBtn);

        JButton clearListBtn = createButton("Remove List", 400, 320, Color.MAGENTA);
        clearListBtn.addActionListener(e -> clearMusicList());
        add(clearListBtn);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBounds(50, 370, 500, 150);
        add(scrollPane);

        setVisible(true);
    }

    private JTextField createTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 300, 30);
        field.setBackground(Color.pink);
        return field;
    }

    private JButton createButton(String text, int x, int y, Color bg) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 120, 30);
        button.setBackground(bg);
        return button;
    }

    @Override
    public void addMusic(String musicName) {
        try (FileWriter fw = new FileWriter(fileName, true)) {
            fw.write(musicName + "\n");
            resultArea.setText("Music added: " + musicName);
        } catch (IOException e) {
            resultArea.setText("Error writing to file.");
        }
    }

    @Override
    public void removeMusic(String musicName) {
        try {
            File inputFile = new File(fileName);
            File tempFile = new File("temp.txt");
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            FileWriter writer = new FileWriter(tempFile);
            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().equalsIgnoreCase(musicName)) {
                    writer.write(line + "\n");
                } else {
                    found = true;
                }
            }
            reader.close();
            writer.close();
            inputFile.delete();
            tempFile.renameTo(inputFile);
            resultArea.setText(found ? "Removed: " + musicName : "Not found: " + musicName);
        } catch (IOException e) {
            resultArea.setText("Error removing from file.");
        }
    }

    @Override
    public void searchMusic(String musicName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                if (line.equalsIgnoreCase(musicName)) {
                    found = true;
                    break;
                }
            }
            resultArea.setText(found ? "Found: " + musicName : "Not Found");
        } catch (IOException e) {
            resultArea.setText("Error reading file.");
        }
    }

    @Override
    public void showMusicList() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
            resultArea.setText("Music List:\n" + sb.toString());
        } catch (IOException e) {
            resultArea.setText("Error reading file.");
        }
    }

    @Override
    public void clearMusicList() {
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write("");
            resultArea.setText("Music list cleared.");
        } catch (IOException e) {
            resultArea.setText("Error clearing file.");
        }
    }
}
