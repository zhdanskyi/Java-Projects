package model;

public abstract class Task {
    //una tarea tiene siempre asociada(qur tiene nombre apellido correo y dni)
    //empty  constructor
    public Task(String title, int level, Person person){}
    //model variables
    private String title;
    private int level;
    private boolean complete;
    private Person person;
    private long id;


    //Constructor

    public Task(String title,int level,boolean complete, String name, String surname,String mail,String dni){
        this.title = title;
        this.level = level;
        this.complete = complete;
        this.person=new Person(name,surname,mail,dni);


    }
    public void completeTask(){

        System.out.println("Esta tarea esta completada por defecto");


    }
    public Task(String title,int level,boolean complete,Person person){
        this.title = title;
        this.level = level;
        this.complete = complete;
        this.person = person;



    }
    public void showData(){
        System.out.println("title = " + title);
        System.out.println("level = " + level);
        System.out.println("complete = " + complete);
    }
    //Getters and Setters

    public String getTitle() {
        return title;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

}
