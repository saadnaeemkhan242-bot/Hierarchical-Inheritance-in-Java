package hierarchical.inheritance;
//Base class: Person
public class Person {
    //Attributes(common to all persons) 
String name;
int age;
String gender;

//Constructor to initialize Person attributes
Person(String name, int age, String gen){
    this.name = name;
    this.age = age;
    this.gender = gen;
}

//Method to display basic Person details
public void displayPersonInfo(){
    System.out.println("Name :" +name);
    System.out.println("Age :" +age);
    System.out.println("Gender :" +gender);
}
}


//Derived class: Student(inherits from Person)
public class Student extends Person{
    //Additional attibute
int id;

    //Constructorto initialize both Person and Student attributes
Student(String name, int age, String gen, int id){
    //Call to parent class constructor
    super(name, age, gen);
    this.id = id;
}

//Method to display student details 
public void displayStudentInfo(){
    //Calling parent class method
    super.displayPersonInfo();
    System.out.println("StudentID :" +id);
}
}


//Aother derived class: Teacher(inherits from Person)
public class Teacher extends Person {
    //Additional attribute
String subject;
    
   //Constructor to initialize both Person and Teacher attributes
Teacher(String name, int age, String gen, String sub){
    //Call to parent class constructor
    super(name, age, gen);
    this.subject = sub;
}
 
//Method to display tacher details
public void displayTeacherInfo(){
    //Calling parent class method
    super.displayPersonInfo();
    System.out.println("Subject :" +subject);
}    
}


//Main class
public class Main {

    public static void main(String[] args) {
        //Calling object of Student class
        Student s = new Student("Brook", 23, "Male", 107);
        //Calling object of Teacher class
        Teacher t = new Teacher("Jean", 37, "Female", "Mathematics");
        
        //Displaying Student information
        System.out.println("\n---Student Details---");
        s.displayStudentInfo();
        
        //Displaying Teacher information
        System.out.println("\n---Teacher Details---");
        t.displayTeacherInfo();
    }    
}
