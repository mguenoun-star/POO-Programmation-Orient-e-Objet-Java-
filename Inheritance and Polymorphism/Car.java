public class Car extends Vehicle {
  public  int fulEfficiency ;
   
   public  Car(String model , int year , int fulEfficiency ){
    
    super(model,year);
    this.fulEfficiency=fulEfficiency ;
   }

   public float Calculateconsm(int distance){

    return  (distance*fulEfficiency)/100.0f;
   }

   
@Override
   public void displayInfo(String forma){
    super.displayInfo(forma);
    System.out.println("The ful efficiency is :" +fulEfficiency +"L/100km") ;
   }

 @Override

   public void displayInfo(){

    super.displayInfo() ;
    System.out.println("the consomation is :" );
    System.out.println("The ful efficiency is :" +fulEfficiency +"L/100km") ;
   }
}
