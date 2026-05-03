

public class Pointcol extends Point {
   public String colour;

    public  Pointcol(int x , int y , String colour){
        super(x,y);
        this.colour = colour ;  
    }

@Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("the colour is :" +colour);
    }

    @Override
     public void displayInfo(Point A){
        super.displayInfo(A);
       System.out.println("the colour is :" +colour);
    }




}
