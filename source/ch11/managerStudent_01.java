import java.util.Scanner;

class Student {
    String name;
    int kor;
    int math;
}
public class managerStudent1 {
    int stdMaxLength = 10;
    Student[] students = new Student[stdMaxLength];
    int nCurrent = 0;
    public static void main(String[] args) {
        int nMenu;
        while(true){
            nMenu = getMenu();
            if ( nMenu == 0)
                break;
        }
        System.out.println("Program Terminated.....");
    }
    static int getInt(String str){
        int nRet; 
        String strGet;
        Scanner scanner = new Scanner(System.in);
        System.out.print(str + " : ");
        strGet = scanner.nextLine();
        nRet = Integer.parseInt(strGet);
        scanner.close();
        return nRet;
    }
    static String getString(String str){
        String strGet;
        Scanner scanner = new Scanner(System.in);
        System.out.print(str + " : ");
        strGet = scanner.nextLine();
        return strGet;
    }
    static int getMenu(){
        int nRet;
        while ( true ){
            System.out.println("Select menu");
            System.out.println("1. insert Student");
            System.out.println("0. exit program");
            nRet = getInt("your choice");
            if ( nRet == 1 || nRet == 0)
                return nRet;
        }
    }
}
