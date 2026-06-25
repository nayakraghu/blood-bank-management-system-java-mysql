package main; import java.util.Scanner; import dao.*; import model.Donor;
public class BloodBankApp {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);DonorDAO dao=new DonorDAO();UserDAO u=new UserDAO();
        System.out.println("===== Admin Login =====");System.out.print("Username: ");String user=sc.nextLine();System.out.print("Password: ");String pass=sc.nextLine();
        if(!u.login(user,pass)){System.out.println("Invalid credentials");return;}System.out.println("Login Successful");
        while(true){
            System.out.println("\n===== Blood Bank Management System =====");
            System.out.println("1.Add Donor\n2.View All\n3.Search by ID\n4.Search by Blood Group\n5.Delete Donor\n6.Count Donors\n7.Blood Group Report\n8.Sort by Age\n9.Exit");
            System.out.print("Choice: ");int ch=sc.nextInt();sc.nextLine();
            switch(ch){
                case 1:System.out.print("Name: ");String n=sc.nextLine();System.out.print("Email: ");String e=sc.nextLine();System.out.print("Blood Group: ");String bg=sc.nextLine();System.out.print("Age: ");int age=sc.nextInt();sc.nextLine();System.out.print("Phone: ");String ph=sc.nextLine();System.out.print("Donate Date: ");String dt=sc.nextLine();System.out.println(dao.add(new Donor(n,e,bg,age,ph,dt))?"Donor Added":"Failed");break;
                case 2:dao.viewAll();break;case 3:System.out.print("ID: ");dao.searchById(sc.nextInt());break;
                case 4:System.out.print("Blood Group (e.g. A+): ");dao.searchByBloodGroup(sc.nextLine());break;
                case 5:System.out.print("ID: ");System.out.println(dao.delete(sc.nextInt())?"Deleted":"Failed");break;
                case 6:dao.count();break;case 7:dao.bloodGroupReport();break;case 8:dao.sortByAge();break;
                case 9:System.out.println("Thank you!");return;default:System.out.println("Invalid");
            }
        }
    }
}
