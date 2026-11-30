import java.util.Scanner;

class Student {
    String name;
    int kor;
    int math;
}
public class managerStudent1 {
    static int stdMaxLength = 10;
    static Student[] students = new Student[stdMaxLength];
    static int nCurrent = 0;
    public static void main(String[] args) {
        int nMenu;
        while(true){
            nMenu = getMenu();
            if ( nMenu == 0)
                break;
            else if ( nMenu == 1)
                insertStudent();
            else if ( nMenu == 9)
                printAll();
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
        scanner.close();
        return strGet;
    }
    static int getMenu(){
        int nRet;
        while ( true ){
            System.out.println("Select menu");
            System.out.println("1. insert Student");
            System.out.println("9. print all list");
            System.out.println("0. exit program");
            nRet = getInt("your choice");
            if ( nRet == 1 || nRet == 0 || nRet == 9)
                return nRet;
        }
    }
    static void insertStudent(){
        Student std = new Student();
        std.name = getString("name");
        std.kor  = getInt("kor");
        std.math = getInt("math");

        students[nCurrent].name = std.name;
        students[nCurrent].kor = std.kor;
        students[nCurrent].math = std.math;
        nCurrent++;
    }
    static void printAll(){
        if ( nCurrent < 1 ){
            System.out.println("Data is Empty");
            return;
        }
        for( int i=0; i < nCurrent ; i++){
            System.out.println(students[i].name + "  "+ students[i].kor + "  " +students[i].math);
        }
    }
}
