import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> rows = new ArrayList<>();

        System.out.println("=== DataSaver (CSV) ===");

        boolean keepGoing;
        do {
            String first = SafeInput.getNonZeroLenString(in, "First Name");
            String last = SafeInput.getNonZeroLenString(in, "Last Name");

            int idNum = SafeInput.getInt(in, "ID Number (numeric, will be zero-padded to 6 digits)");
            String idStr = String.format("%06d", idNum);

            String email = SafeInput.getRegExString(in, "Email", "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
            int yob = SafeInput.getInt(in, "Year of Birth (YYYY)");

            String csvLine = String.join(", ", first, last, idStr, email, String.valueOf(yob));
            rows.add(csvLine);

            keepGoing = SafeInput.getYNConfirm(in, "Add another record (Y/N)?");
        } while (keepGoing);

        if (rows.isEmpty()) {
            System.out.println("No records to save. Exiting.");
            return;
        }

        String baseName = SafeInput.getRegExString(in, "Enter file name (no extension, letters/numbers/_/- only)", "^[A-Za-z0-9_-]+$");
        File outFile = new File("src" + File.separator + baseName + ".csv");

        try {
            Files.write(outFile.toPath(), rows, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Saved " + rows.size() + " record(s) to: " + outFile.getPath());
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
