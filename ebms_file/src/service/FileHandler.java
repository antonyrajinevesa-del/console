import java.io.*;
import java.util.*;

class FileHandler {

    static String FILE_NAME = "customers.txt";

    // CREATE
    public static void addCustomer(Customer c) throws IOException {
        FileWriter fw = new FileWriter(FILE_NAME, true);
        fw.write(c.toString() + "\n");
        fw.close();
    }

    // READ
    public static void viewCustomers() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            System.out.println("ID: " + data[0] + " Name: " + data[1] +
                    " Address: " + data[2] + " Units: " + data[3]);
        }
        br.close();
    }

    // UPDATE
    public static void updateCustomer(int id, int newUnits) throws IOException {
        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");

            if (Integer.parseInt(data[0]) == id) {
                data[3] = String.valueOf(newUnits);
                line = String.join(",", data);
            }
            bw.write(line + "\n");
        }

        br.close();
        bw.close();

        inputFile.delete();
        tempFile.renameTo(inputFile);
    }

    // DELETE
    public static void deleteCustomer(int id) throws IOException {
        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");

            if (Integer.parseInt(data[0]) != id) {
                bw.write(line + "\n");
            }
        }

        br.close();
        bw.close();

        inputFile.delete();
        tempFile.renameTo(inputFile);
    }
}