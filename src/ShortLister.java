import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.util.regex.*;
import java.util.ArrayList;

import static java.nio.file.StandardOpenOption.CREATE;

public class ShortLister {
    static final Pattern wordPattern = Pattern.compile("\\w+");

    public static void main(String[] args) {
        ArrayList<String> shortWords = new ArrayList<>();

        ShortWordFilter filter = new ShortWordFilter();

        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        System.out.println("> Please Choose a file.");

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                while (reader.ready()) {
                    String line = reader.readLine();

                    Matcher matcher = wordPattern.matcher(line);

                    ArrayList<String> words = new ArrayList<>();
                    while (matcher.find()) {
                        words.add(matcher.group());
                    }

                    for (String word : words) {
                        if (filter.accept(word)) {
                            shortWords.add(word);
                        }
                    }
                }

                System.out.println("> The following words in the file were under 5 letters:");
                for (String word : shortWords) {
                    System.out.println("\"" + word + "\"");
                }

                reader.close();
            } else {
                System.out.println("No file chosen. Please rerun the program and choose a file.");
            }

        } catch (FileNotFoundException e) {
            //this should never trigger
            System.out.println("File not found!");
        } catch (IOException e) {
            //this should never trigger
            System.out.println("Sorry! An error occurred.");
            e.printStackTrace();
        }
    }
}