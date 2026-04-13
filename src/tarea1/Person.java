package tarea1;

public class Person {
    
    private String name;
    private int age;
    private long phone;
    private int cedula;
    
    public Person() {
        
    }
    
    public Person(String name, int age, long phone, int cedula) {
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.cedula = cedula;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }
    public String info() {
        return "Nombre: " + name + "  Edad: " + age 
             + "  Telefono: " + phone + "  Cedula: " + cedula;
    }
}