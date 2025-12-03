package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import entities.Departament;
import entities.HourContract;
import entities.Worker;
import enums.WorkerLevel;

public class App {
    public static void main(String[] args) throws ParseException{
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Enter department's name: ");
        String department = sc.nextLine();
        System.out.println("Enter worker data:");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Level: ");
        String level = sc.nextLine();
        System.out.print("Base salary: ");
        double basesalary = sc.nextDouble();
        Worker worker = new Worker(name, WorkerLevel.valueOf(level), basesalary, new Departament(department));
        
        System.out.println("How many contracts to this worker? ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            System.out.printf("Enter contract #%d data:%n", i + 1 );
            System.out.print("Date: ");
            Date date = sdf.parse(sc.next());
            System.out.print("Value per hour: ");
            Double valueperhour = sc.nextDouble();
            System.out.print("Duration(Hours): ");
            int hour = sc.nextInt();
            HourContract contract = new HourContract(date, valueperhour, hour);
            worker.addContract(contract);
        }

        System.out.println();
        System.out.print("Enter month and year to calculate income (MM/YYYY): ");
        String monthAndYear = sc.next();
        int month = Integer.parseInt(monthAndYear.substring(0,2));
        int year = Integer.parseInt(monthAndYear.substring(3));

        System.out.println("Name: " + worker.getName());
        System.out.println("Department: " + worker.getDepartament().getName());
        System.out.println("Income for " + monthAndYear + ": " + worker.income(year, month));

        sc.close();
    }
}
