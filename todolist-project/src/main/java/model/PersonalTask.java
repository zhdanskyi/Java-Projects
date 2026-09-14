package model;

public class PersonalTask extends Task {

   private String location;
    public PersonalTask(String title,int level,Person person,String location){
       super(title,level,person);
       this.location = location;


   }



   //showData
    @Override
    public String toString() {
        return "PersonalTask{" +
                "location='" + location + '\'' +
                '}';
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
