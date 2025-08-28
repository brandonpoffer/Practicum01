import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator {
    public static void main(String[] args) {

        String ID = "";
        String firstname = "";
        String lastname = "";
        String title = "";
        String CSVPersonRec = "";
        int yearOfBirth = 0;


        Scanner in = new Scanner(System.in);
        ArrayList<String> csvPersons = new ArrayList<>();


        boolean done = false;

        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter ID");
            firstname = SafeInput.getNonZeroLenString(in, "Enter first name ");
            lastname = SafeInput.getNonZeroLenString(in, "Enter last name ");
            title = SafeInput.getNonZeroLenString(in, "Enter person title ");
            yearOfBirth = SafeInput.getRangedInt(in, "Enter birth year ", 1000, 9999);

            CSVPersonRec = ID + ", " + firstname + ", " + lastname + ", " + title + ", " + yearOfBirth + "\n";

            csvPersons.add(CSVPersonRec);

            done = SafeInput.getYNConfirm(in, "Are you done?");

        } while (!done);

        for (String p : csvPersons) {
            System.out.println(p);

        }

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\data.txt");

        try {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));
            for(String rec : csvPersons) {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }
            writer.close();
        }
        catch (IOException e) {
            System.out.println("There was a major IO error! \nExiting...");
            e.printStackTrace();
            System.exit(1);
        }

    }
}