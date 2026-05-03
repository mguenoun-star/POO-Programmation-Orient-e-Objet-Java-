public class Exo2 {
    public static void main(String args[]){


        Car  car = new Car("BMW", 2006, 12);
        Vehicle vhl =new Vehicle("bmw" , 2007);


        // le model est protected mais on peut le accessed dans le main se n'est pas le meme chose avec private 
        System.out.println("******* le affichage de objet de car ");
    car.displayInfo();

    System.out.println("********** le affichache de objet de  vehicle : ******");
    vhl.displayInfo();

    System.out.println("****************************************");
    car.displayInfo("long");

    float constumer = car.Calculateconsm(10);
    System.out.println("You consomation is " +constumer);



    }   
}
