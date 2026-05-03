import java.io.*;
   
      enum DepartmentType{
     A,B,C,D
   }


class Department implements Serializable {

    private static final long serialVersionUID = 1L;
    
  private String name;
    private DepartmentType type;
  private Employee head;

    public Department(String name, DepartmentType type) { //le constracteur de la classe 
        this.name = name;
     this.type = type;
    }

    static class Employee implements Serializable {
        private static final long serialVersionUID = 1L;
        private String empName;

        public Employee(String empName) {
            this.empName = empName;
        }

        @Override
        public String toString() {
            return "Employé: " + empName;
        }
    }
    public void setHead(String name) {
        this.head = new Employee(name);
    }

    @Override
    
    public String toString() {
        return "Département: " + name + " (" + type + "), Responsable: " + head;
    }

  public static void main(String[] args) {
        Department dept = new Department("Innovation", DepartmentType.A);
        dept.setHead("MASTIGAS");

        String filename = "department.ser";

     //ObjectOutputStream :

     // C'est le traducteur qui transforme 
     // l'objet en binaire.

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
     out.writeObject(dept);
            System.out.println("Objet sérialisé avec succès.");
        } catch (IOException e) {
 e.printStackTrace();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
     Department deserializedDept = (Department) in.readObject();
            System.out.println("Objet désérialisé : " + deserializedDept);
        } catch (IOException | ClassNotFoundException e) {
        e.printStackTrace();
        }
    }
}


