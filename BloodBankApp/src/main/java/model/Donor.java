package model;
public class Donor {
    private int id; private String name,email,bloodGroup,donateDate; private int age; private String phone;
    public Donor(){}
    public Donor(String name,String email,String bloodGroup,int age,String phone,String donateDate){this.name=name;this.email=email;this.bloodGroup=bloodGroup;this.age=age;this.phone=phone;this.donateDate=donateDate;}
    public int getId(){return id;} public void setId(int i){this.id=i;}
    public String getName(){return name;} public void setName(String n){this.name=n;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String b){this.bloodGroup=b;}
    public int getAge(){return age;} public void setAge(int a){this.age=a;}
    public String getPhone(){return phone;} public void setPhone(String p){this.phone=p;}
    public String getDonateDate(){return donateDate;} public void setDonateDate(String d){this.donateDate=d;}
}
