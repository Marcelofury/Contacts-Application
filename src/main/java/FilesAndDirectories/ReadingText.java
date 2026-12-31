package FilesAndDirectories;
import java.io.FileReader;

import java.io.FileNotFoundException;
import java.util.Scanner;


public class ReadingText {
    public static void main() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the path to the text file");
            Scanner fileScanner = new Scanner(new FileReader(scanner.nextLine()));

            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
            fileScanner.close();

    }catch (FileNotFoundException e){
            System.out.println("File not found" + e.getMessage());
        }
}
}
