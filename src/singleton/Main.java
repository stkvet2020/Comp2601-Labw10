package singleton;


public class Main {
    public static void main(String[] args) {

        System.out.println("Example implementation of the Singleton Class 'LogFile' \n");
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n");
        System.out.println("Creating a .txt file and logging it");
        LogFile file1 = LogFile.getInstance("stephan.txt", "XAI01-01-2025");
        file1.log("User authentication successful. Session started for user 'stephank'.\n Security clearance level: Admin.\n System resources allocated. \n Monitoring services initiated.\n All subsystems are reporting normal status.");

        LogFile file2 = LogFile.getInstance("jens.txt", "BBI02 -05-2024");
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n");
        // object1 and object2 point to the same memory location
        System.out.println("Are both objects the same instance? " + (file1 == file2));

        // Using the equals() method to compare the two objects
        System.out.println("Using equals() to compare: " + file1.equals(file2));

        // Comparing the hash codes of the two objects
        System.out.println("file1 hashCode: " + file1.hashCode());
        System.out.println("file2 hashCode: " + file2.hashCode());
        System.out.println("Are the hash codes the same? " + (file1.hashCode() == file2.hashCode()));
    }
}
