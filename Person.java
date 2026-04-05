abstract class Person{
    private int id;
    private String name;
    Person(int iD, String nam) {
        id = iD;
        name = nam;
    }
    int getId(){ 
        return id; 
    }
    void setId(int iD){
        id=iD;
    }
    String getName(){ 
        return name; 
    }
    void setName(String nam){ 
        name = nam; 
    }
    abstract String toFileString();
}
