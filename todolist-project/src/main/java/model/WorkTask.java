package model;

public class WorkTask extends Task {

    private String expirationDate;

    private  Person person;

    ///public WorkTask(){



    //}

    //contstructors
    public WorkTask(String title, int level, Person person) {
        super(title, level, person);
    }

    public WorkTask(String title, int level, boolean complete, String name, String surname, String mail, String dni) {
        super(title, level, complete, name, surname, mail, dni);
    }

    public WorkTask(String title, int level, boolean complete, Person person) {
        super(title, level, complete, person);
    }



    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    @Override
    public void showData(){
        super.showData();
        System.out.println("expirationDate = " + expirationDate);
    }
    @Override
    public void completeTask(){

        //System.out.println("Correo enviado a :"this.ge);

    }

    //variables








}
