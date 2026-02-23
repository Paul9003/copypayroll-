/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.data;

/**
 *
 * @author Mark Goyon
 */
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVFileHandler {
     private static final String DATA_DIRECTORY = "data/";
    
    public CSVFileHandler() {
        // Create data directory if it doesn't exist
        File directory = new File(DATA_DIRECTORY);
        if(!directory.exists()) {
            directory.mkdirs();
        }
    }
    
    public List<String[]> readCSV(String filename) {
        List<String[]> records = new ArrayList<>();
        String filePath = DATA_DIRECTORY + filename;
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                records.add(values);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        
        return records;
    }
    
    public boolean writeCSV(String filename, List<String[]> data) {
        String filePath = DATA_DIRECTORY + filename;
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for(String[] row : data) {
                bw.write(String.join(",", row));
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return false;
        }
    }
    
    public boolean appendToCSV(String filename, String[] data) {
        String filePath = DATA_DIRECTORY + filename;
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(String.join(",", data));
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
            return false;
        }
    }
    
    public boolean deleteFile(String filename) {
        String filePath = DATA_DIRECTORY + filename;
        File file = new File(filePath);
        return file.delete();
    }
}


