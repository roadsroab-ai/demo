
import java.io.*;

public class FileStreamAllTopics {

    public static void main(String[] args) {

        try {
            // =====================================
            // 1. BYTE STREAMS
            // FileOutputStream and FileInputStream
            // =====================================

            System.out.println("1. BYTE STREAMS");

            // Write bytes to a file
            try (FileOutputStream out =
                     new FileOutputStream("byteFile.txt")) {

                String message = "Hello Java Byte Stream!";
                out.write(message.getBytes());
            }

            // Read bytes from the file
            try (FileInputStream in =
                     new FileInputStream("byteFile.txt")) {

                int data;
                while ((data = in.read()) != -1) {
                    System.out.print((char) data);
                }
                System.out.println();
            }


            // =====================================
            // 2. COPYING A FILE USING BYTE STREAMS
            // =====================================

            System.out.println("\n2. COPY BYTES");

            try (
                FileInputStream in =
                    new FileInputStream("byteFile.txt");

                FileOutputStream out =
                    new FileOutputStream("byteCopy.txt")
            ) {
                int data;

                while ((data = in.read()) != -1) {
                    out.write(data);
                }
            }

            System.out.println("Byte file copied successfully.");


            // =====================================
            // 3. BUFFERED BYTE STREAMS
            // BufferedOutputStream and BufferedInputStream
            // =====================================

            System.out.println("\n3. BUFFERED STREAMS");

            // Write numbers using BufferedOutputStream
            try (BufferedOutputStream out =
                     new BufferedOutputStream(
                         new FileOutputStream("buffered.txt"))) {

                for (int i = 1; i <= 10; i++) {
                    out.write(i);
                }
            }

            // Read numbers using BufferedInputStream
            try (BufferedInputStream in =
                     new BufferedInputStream(
                         new FileInputStream("buffered.txt"))) {

                int value;

                while ((value = in.read()) != -1) {
                    System.out.print(value + " ");
                }
                System.out.println();
            }


            // =====================================
            // 4. DATA STREAMS
            // DataOutputStream and DataInputStream
            // =====================================

            System.out.println("\n4. DATA STREAMS");

            // Write different data types
            try (DataOutputStream out =
                     new DataOutputStream(
                         new FileOutputStream("student.dat"))) {

                out.writeUTF("John");
                out.writeDouble(85.5);

                out.writeUTF("Jim");
                out.writeDouble(90.5);

                out.writeUTF("George");
                out.writeDouble(95.0);
            }

            // Read data in the same order and types
            try (DataInputStream in =
                     new DataInputStream(
                         new FileInputStream("student.dat"))) {

                for (int i = 1; i <= 3; i++) {
                    String name = in.readUTF();
                    double mark = in.readDouble();

                    System.out.println(name + " : " + mark);
                }
            }


            // =====================================
            // 5. CHARACTER STREAMS
            // FileWriter and FileReader
            // =====================================

            System.out.println("\n5. CHARACTER STREAMS");

            // Write characters to a text file
            try (FileWriter writer =
                     new FileWriter("textFile.txt")) {

                writer.write("Java Character Stream");
                writer.write("\nReading and Writing Text Files");
            }

            // Read characters from the text file
            try (FileReader reader =
                     new FileReader("textFile.txt")) {

                int character;

                while ((character = reader.read()) != -1) {
                    System.out.print((char) character);
                }
                System.out.println();
            }


            // =====================================
            // 6. COPYING CHARACTERS
            // =====================================

            System.out.println("\n6. COPY CHARACTERS");

            try (
                FileReader reader =
                    new FileReader("textFile.txt");

                FileWriter writer =
                    new FileWriter("characterCopy.txt")
            ) {
                int character;

                while ((character = reader.read()) != -1) {
                    writer.write(character);
                }
            }

            System.out.println("Characters copied successfully.");


            // =====================================
            // 7. LINE-ORIENTED INPUT AND OUTPUT
            // BufferedReader and PrintWriter
            // =====================================

            System.out.println("\n7. LINE-ORIENTED I/O");

            try (
                BufferedReader reader =
                    new BufferedReader(
                        new FileReader("textFile.txt"));

                PrintWriter writer =
                    new PrintWriter(
                        new FileWriter("lineCopy.txt"))
            ) {
                String line;

                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                    writer.println(line);
                }
            }

            System.out.println("Lines copied successfully.");


            // =====================================
            // 8. BUFFEREDREADER AND PRINTWRITER
            // =====================================

            System.out.println("\n8. BUFFERED TEXT READING");

            try (BufferedReader reader =
                     new BufferedReader(
                         new FileReader("lineCopy.txt"))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    System.out.println("Line: " + line);
                }
            }


            // =====================================
            // 9. FILE CLASS
            // =====================================

            System.out.println("\n9. FILE CLASS");

            File file = new File("textFile.txt");

            System.out.println("Exists: " + file.exists());
            System.out.println("Name: " + file.getName());
            System.out.println("Path: " + file.getPath());
            System.out.println("Absolute Path: " +
                               file.getAbsolutePath());
            System.out.println("Is File: " + file.isFile());
            System.out.println("Is Directory: " +
                               file.isDirectory());
            System.out.println("Can Read: " + file.canRead());
            System.out.println("Can Write: " + file.canWrite());
            System.out.println("Length: " + file.length());
            System.out.println("Hidden: " + file.isHidden());

            // Create a new file if it does not exist
            File newFile = new File("newFile.txt");

            if (newFile.createNewFile()) {
                System.out.println("New file created.");
            } else {
                System.out.println("File already exists.");
            }


            // =====================================
            // 10. PREDEFINED STREAMS
            // System.in, System.out, System.err
            // =====================================

            System.out.println("\n10. PREDEFINED STREAMS");

            System.out.println("Standard output using System.out");

            System.err.println("Standard error using System.err");


            // =====================================
            // 11. KEYBOARD INPUT
            // InputStreamReader and BufferedReader
            // =====================================

            System.out.println("\n11. KEYBOARD INPUT");

            BufferedReader keyboard =
                new BufferedReader(
                    new InputStreamReader(System.in));

            System.out.print("Enter your name: ");

            String name = keyboard.readLine();

            System.out.println("Welcome, " + name);


            // =====================================
            // 12. PRINTWRITER
            // =====================================

            System.out.println("\n12. PRINTWRITER");

            try (PrintWriter printer =
                     new PrintWriter(
                         new FileWriter("printWriter.txt"))) {

                printer.println("Welcome to Java I/O");
                printer.println("This is PrintWriter.");
                printer.print("Student mark: ");
                printer.println(90);
                printer.flush();
            }

            System.out.println("All operations completed.");

        } catch (IOException e) {
            System.out.println("An I/O error occurred: "
                               + e.getMessage());
        }
    }
}
