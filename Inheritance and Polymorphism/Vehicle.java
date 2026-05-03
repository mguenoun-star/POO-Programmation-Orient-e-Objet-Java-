public class Vehicle {
     
   protected   String model;
    private   int year;

    public  Vehicle(String model , int year){
        this.model= "model";
        this.year=year;
    }

    public void displayInfo(){
        System.out.println("The model is :" + model);
        System.out.println("The year is :" + year);
    }
    

    public void displayInfo(String forma){
        if(forma.equals("court")) {
        System.out.println(model +"," + year);

            
        }else if (forma.equals("long")) {
            System.out.println("the name of your vehicle is "+model+ "and the year of vabrication is "+year);
            
        }else{
            displayInfo();
        }
    }

    public  int get(){
     return year;
    }

    public void  set(int year){
        this.year=year;
    }

}
