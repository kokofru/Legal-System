package com.mycompany.legalconsultationsystem;

import java.io.*;
import java.util.Scanner;
import java.time.*;
import java.time.format.*;

/**
 *
 * @author DELL
 */
public class Customer {

    private int customerID;
    private String name;
    private String phone;

    public boolean enterPersonalInfo(int customerID, String name, String phone) {
        if (customerID <= 0 || name == null || name.trim().isEmpty()
                || phone == null || !phone.matches("05[0-9]{8}")) {
            return false;
        }

        this.customerID = customerID;
        this.name = name;
        this.phone = phone;

        return true;
    }

    public static int getNextID() {
        int id = 1;
        try {
            File file = new File("customers.txt");
            Scanner reader = new Scanner(file, "UTF-8");

            while (reader.hasNextLine()) {
                String line = reader.nextLine();

                if (line.startsWith("رقم العميل:")) {
                    id++;
                }
            }

            reader.close();

        } catch (FileNotFoundException e) {
            id = 1;
        }

        return id;
    }

    public void saveCustomerInfo(String problemType) {
        try {
            FileWriter writer = new FileWriter("customers.txt", true);

            writer.write("رقم العميل: " + customerID + "\n");
            writer.write("الاسم: " + name + "\n");
            writer.write("رقم الجوال: " + phone + "\n");
            writer.write("نوع القضية: " + problemType + "\n");
            writer.write("--------------------\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("حدث خطأ أثناء حفظ البيانات");
        }
    }

    // حجز موعد
    public void bookAppointment(Scanner input) {

        try {
            System.out.println("الرجاء إدخال تاريخ الموعد (YYYY-MM-DD)");
            String date = input.nextLine();

            LocalDate.parse(date);

            System.out.println("الرجاء إدخال وقت الموعد (HH:MM)");
            String time = input.nextLine();

            LocalTime.parse(time);

            Appointment appointment = new Appointment(customerID, date, time);

            appointment.book();
            appointment.viewDetails();

        } catch (DateTimeParseException e) {
            System.out.println("صيغة التاريخ أو الوقت غير صحيحة، الرجاء المحاولة مرة أخرى");
        }
    }

    public void viewBookedAppointments() {
        Appointment.viewAppointmentsForCustomer(customerID);

    }

}