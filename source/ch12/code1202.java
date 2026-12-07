import java.util.ArrayList;

class Student {
    String name;
    int age;
}

public class code1202 {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<Student>();
        Student std = new Student();
        int maxAgeIndex = -1;
        std.name = "kim";
        std.age = 19;
        students.add( std);
        std.name = "lee";
        std.age = 20;
        students.add (std);
        std.name = "park";
        std.age = 22;
        students.add (std);
        System.out.println(" Total size : " + students.size());
        // find who has max age?
        for ( int i = 0; i < students.size(); i++){
            if ( maxAgeIndex < 0 )
                maxAgeIndex = i;
            else {
                Student stdMax = students.get( maxAgeIndex);
                Student stdCurrent = students.get( i);
                if ( stdCurrent.age > stdMax.age)
                    maxAgeIndex = i;
            }
        }
        if ( maxAgeIndex >=0){
            System.out.println("name of max age : " + students.get(maxAgeIndex).name);
        }
    }
}
