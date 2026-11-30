import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class code1103 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            FileOutputStream file = new FileOutputStream("bin/scan.txt");
            while (true){
                String inputStr = scanner.nextLine();
                if ( inputStr.length() < 1)
                    break;
                file.write(inputStr.getBytes());
                file.write('\n');
           }
           
           System.out.print("Program Terminate");    
        } catch (IOException e) {
            System.out.print("Exception occurs....");
        } finally{
            scanner.close();
        }
    }
}
