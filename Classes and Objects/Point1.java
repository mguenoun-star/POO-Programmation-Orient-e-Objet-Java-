public class Point1 {
    private int x;
    private int y;


    public Point1(int x ,int y){
    this.x=x;
    this.y =y;
    }

//getter
   public int getx(){
    return x;
   }
    public int gety(){
    return y;
   }
   public void setx(int x){
this.x=x;

   }
   public void sety(int y){
this.y=y;

   }

   public void moveTo(int x , int y){
    setx(x);
    sety(y);
   } 
   public void display(){
    System.out.println("the point (" +getx()+ "," +gety()+ ")");
   }

}