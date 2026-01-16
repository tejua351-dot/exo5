import java.io.*;
import java.util.ArrayList;

public class Database {
    private String filename = "tasks.txt";
    
    // Save all tasks to file
    public void saveTasks(ArrayList<Task> tasks) {
        try {
            FileWriter fw = new FileWriter(filename);
            BufferedWriter bw = new BufferedWriter(fw);
            
            for (Task t : tasks) {
                String line = t.id + "," + t.title + "," + t.category + "," + 
                             t.priority + "," + t.timeSpent + "," + t.status + "," + 
                             t.estimatedTime + "," + t.deleteReason;
                bw.write(line);
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }
    
    // Load tasks from file
    public ArrayList<Task> loadTasks() {
        ArrayList<Task> tasks = new ArrayList<>();
        
        try {
            File file = new File(filename);
            if (!file.exists()) {
                return tasks; // Return empty list if file doesn't exist
            }
            
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Task t = new Task(
                    Integer.parseInt(parts[0]),
                    parts[1],
                    parts[2],
                    parts[3],
                    Integer.parseInt(parts[6])
                );
                t.timeSpent = Integer.parseInt(parts[4]);
                t.status = parts[5];
                if (parts.length > 7) {
                    t.deleteReason = parts[7];
                }
                tasks.add(t);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
        
        return tasks;
    }
}