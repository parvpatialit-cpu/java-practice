

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Student_Tracker{
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        Teacher teacher = new Teacher();
        HashMap<Integer,student> studentMap= new HashMap<>();
        boolean exit  = false; 
        boolean login = false;
         while(!exit){
            System.out.println("Welcome to the student tracker.");
            System.out.println("Choose option 1 for teacher login .");
            System.out.println("Choose option 2 for add student.  ");
            System.out.println("CHoose option 3 for assign marks.");
            System.out.println("CHoose option 4 for view student record.");
            System.out.println("Choose option 5 for student login and see there marks");
            System.out.println("choose option 6 for exit");
            int choice  = sc.nextInt();
            
            switch(choice){
                

                case 1 :
                    System.out.println("ENter the id pass");
                     login =teacher.login(sc);
                     break;
                
                case 2: if(!login){
                    System.out.println("Invalid credintial");
                    break;
                }
                  System.out.println("Enter rollno");
                  
                  int roll = sc.nextInt();
                  if(studentMap.containsKey(roll)){
                    System.out.println("roll no already existed again re enter the roll no");
                    roll  = sc.nextInt();
                  }
                  sc.nextLine();
                  System.out.println("ENter name :");
                  String name  = sc.nextLine();
    
                  System.out.println("ENter the password");
                  int pass  =sc.nextInt();
                  studentMap.put(roll,new student( roll,name,pass));
                  System.out.println("Student added");
                  break;

            
                case 3:  if(!login){
                    System.out.println("Invalid credintial");
                    break;
                    
                }
                teacher.AssignMarks(studentMap, sc);
                break;
                

                case 4:
                    System.out.println("Enter the roll no ");
                    int vroll = sc.nextInt();
                    if(studentMap.containsKey(vroll)){
                        studentMap.get(vroll).display();
                    }else{
                        System.out.println("Invalid roll no");
                    }
                    break;
                    case 5:
                        System.out.println("ENTER THE ROLL NO");
                        int inputroll = sc.nextInt();
                        System.out.println("ENTER THE PASSWORD");
                        int inputpass = sc.nextInt();
                        if(studentMap.containsKey(inputroll)){
                            student s  = studentMap.get(inputroll);
                           if( s.login(inputpass)){
                                s.display();
                            }
                            else{
                                System.out.println("invalid pass");
                            }
                        }
                        else{
                            System.out.println("wrong roll no ");
                        }
                        break;



                case 6:
                    exit =true;    
            }
              


         }
    
        
    }
}

class student{
     
   private  int roll_no;
   private String name;
   private int pass ;

   private Map<String,Integer> StudentMArks = new HashMap<>();

    public student(int roll_no, String name, int pass) {
        this.roll_no = roll_no;
        this.name = name;
        this.pass = pass;
    }
    public int getrollno(){
        return roll_no;
    }
    public boolean login(int inputpass){
       return this.pass==inputpass;
    }
    public void  setmarks(String subject,int marks){
        StudentMArks.put(subject, marks);

    }
      public void display(){
        System.out.println("Name :"+name+" Roll no :"+roll_no);
        for(Map.Entry<String,Integer> entry :StudentMArks.entrySet()){
            System.out.println("Subject : "+entry.getKey()+"marks :"+entry.getValue());

        }
    
    }

     
}
class Teacher{
 
static final String  TeacherId = "Teacher123";
static final int  Teacherpass =123;
   public boolean login(Scanner sc ){
    String id = sc.next();
    int pass  = sc.nextInt();
    if(id.equals(TeacherId) && pass==Teacherpass){
        System.out.println("You are successfully login");
        return true;
        
    }
    else{
        System.out.println("Your credentials are invalid.");
        return false;
    }

}
public void AssignMarks(HashMap<Integer,student> StudentMap,Scanner sc){
    System.out.println("Enter ROll no:");
    int roll=sc.nextInt();
    if(StudentMap.containsKey(roll)){
        student s =  StudentMap.get(roll);
        sc.nextLine();

        System.out.print("Enter the subject");
        String subject  = sc.next();
        System.out.print("Enter the marks");
        int marks  = sc.nextInt();
            if(marks<0||marks>100){
                System.out.println("invalid marks again enter the marks");
                marks  = sc.nextInt();

            }

        
        s.setmarks(subject,marks);
        System.out.println("Subject is successfully updated :"+subject);
    }else{
        System.out.println("Student with roll no :"+roll+"not found ");
    }
}


}
