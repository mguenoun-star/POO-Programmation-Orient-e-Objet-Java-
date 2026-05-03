public abstract  class Shape {

     
    protected  String colour;

    public  Shape (String colour ){
      this.colour=colour;  
    }
  

  public abstract  double calculateAire();
 public abstract  double calculatePerimetre();


 public void  affiche(){
    System.out.println("the coulor is :" +colour);
    System.out.println("the Aire is :" + calculateAire());
    System.out.println("the Perimetre is :" +calculatePerimetre());
    System.out.println("***********************************************");

 }


    
}
    

