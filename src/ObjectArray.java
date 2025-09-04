class Student {
    int roleNumber;
    String name;
    int marks;
}

public class ObjectArray {


    public static void main(String[] args) {
//        int nums[] = new int[4];
//        nums[0] = 4;
//        nums[1] = 3;
//        nums[2] = 5;
//        nums[3] = 7;
//
//        for (int i = 0; i < nums.length; i++) {
//            System.out.println(nums[i]);
//        }


        Student stud1 = new Student();
        stud1.name = "Mathew";
        stud1.roleNumber = 2;
        stud1.marks = 33;


        Student stud3 = new Student();
        stud3.name = "joy";
        stud3.roleNumber = 7;
        stud3.marks = 99;


        Student stud2 = new Student();
        stud2.name = "Lois";
        stud2.roleNumber = 5;
        stud2.marks = 54;


        Student students[] = new Student[3];
        students[0] = stud1;
        students[1] = stud2;
        students[2] = stud3;


        for(Student stud : students){
            System.out.println(stud.name + ' ' + stud.marks);
        }



//        for (int i = 0; i < students.length; i++) {
//            System.out.println(students[i].name + ' ' + students[i].marks);
//        }
    }
}
