import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class FileInspector {
    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "false");

        File startDir = new File("src");
        JFileChooser chooser = new JFileChooser(startDir.exists() ? startDir : new File("."));
        chooser.setDialogTitle("Choose a text file to inspect");

        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        File selected = chooser.getSelectedFile();
        System.out.println("=== Echoing file: " + selected.getName() + " ===");

        long lineCount = 0;
        long wordCount = 0;
        long charCount = 0;

        try (BufferedReader br = Files.newBufferedReader(selected.toPath(), StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                lineCount++;
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    wordCount += trimmed.split("\\s+").length;
                }
                charCount += line.length();
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("\n=== Summary Report ===");
        System.out.println("File: " + selected.getName());
        System.out.println("Lines: " + lineCount);
        System.out.println("Words: " + wordCount);
        System.out.println("Characters: " + charCount);
    }
}
