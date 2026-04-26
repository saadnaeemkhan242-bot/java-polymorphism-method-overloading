package Overloading;
//Class representing a Hospital 
class Hospital{
    
    //Methos 1: Register patient with only name  
   void registerPatient(String name){
       System.out.println("Patient Registered : " +name);
   }
   
   //Method 2: Register patient with name and age
   void registerPatient(String name, int age){
       System.out.println("Patient Registered : " +name+ " |Age: " +age);
   }
   
   //Method 3: Register patient with name, age, and disease 
   void registerPatient(String name, int age, String disease){
       System.out.println("Patient Registered : " +name+ " |Age: " +age+ " |Disease: " +disease);
   }
}

//Main class
public class Main {

    public static void main(String[] args) {
        
      //Creating object of Hospital class  
       Hospital h = new Hospital();
       
       //Calling overloaded methods
       h.registerPatient("John"); //Calling method 1
  
       h.registerPatient("Robert", 24); //Calling method 2
       
       h.registerPatient("Gwen", 33, "Fever"); //Calling method 3
        
    }
}
