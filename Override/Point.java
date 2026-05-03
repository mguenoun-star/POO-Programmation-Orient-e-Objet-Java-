
public class Point {
    private  int x ;
    private int y ;

    public Point(int x , int y ){
        this.x = x ;
        this.y = y ;
    }
     public double distance(Point other ){
        double x1 = this.x - other.x ;
        double y1 = this.y - other.y ;

       return Math.sqrt(x1*x1 + y1*y1);
     }

     public void moveTo(int x,int y){
       this.x=x;
       this.y=y;
     }

     public void displayInfo(){
      System.out.println("the new point is : ("+x+","+y+")");
     }

     public void displayInfo(Point A){
      System.out.println("the new point is : ("+A.x+","+A.y+")");
     }

}     
