/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.legalconsultationsystem;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class LegalConsultationSystem {

    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        Scanner input = new Scanner(System.in);
        Customer customer = new Customer();
        ProblemType problem = new ProblemType();

        int customerID = Customer.getNextID();

        System.out.println("الرجاء ادخال الاسم الكامل");
        String name = input.nextLine();

        System.out.println("الرجاء ادخال رقم الجوال");
        String phone = input.nextLine();

        boolean result = customer.enterPersonalInfo(customerID, name, phone);

        if (result == true) {
            System.out.println("تم تسجيل بيانات العميل بنجاح");
            System.out.println("رقم العميل الخاص بك " + customerID);
            System.out.println("الرجاء اختيار نوع القضية:");
            System.out.println("1. قضايا الأحوال الشخصية");
            System.out.println("2. القضايا التجارية");
            System.out.println("3. القضايا الجزائية");
            System.out.println("4. قضايا الإقامة والجوازات");

            while (!input.hasNextInt()) {
                System.out.println("الرجاء إدخال رقم صحيح:");
                input.next();
            }

            int choice = input.nextInt();
            String type = problem.selectProblemType(choice);

            System.out.println("نوع القضية: " + type);
            if (choice >= 1 && choice <= 4) {
                customer.saveCustomerInfo(type);
                input.nextLine();

                System.out.println("الرجاء إدخال تاريخ الموعد:");
                String date = input.nextLine();

                System.out.println("الرجاء إدخال وقت الموعد:");
                String time = input.nextLine();

                try {
                LocalDate.parse(date);
                LocalTime.parse(time);

                Appointment appointment = new Appointment(customerID, date, time);
                appointment.book();
                appointment.viewDetails();
                } catch (DateTimeParseException e) {
                System.out.println("صيغة التاريخ أو الوقت غير صحيحة");
                }
            }
        } else {
            System.out.println("البيانات المدخلة غير صحيحة");
        }

    }
}
