/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.legalconsultationsystem;

import java.util.Scanner;

/**
 *
 * @author DELL
 */
public class LegalConsultationSystem {

    public static void main(String[] args) {

        System.setOut(new java.io.PrintStream(
                System.out, true,
                java.nio.charset.StandardCharsets.UTF_8));

        Scanner input = new Scanner(System.in);
        Customer customer = new Customer();
        ProblemType problem = new ProblemType();

        int customerID = Customer.getNextID();

        System.out.println("الرجاء ادخال الاسم الكامل");
        String name = input.nextLine();

        System.out.println("الرجاء ادخال رقم الجوال");
        String phone = input.nextLine();

        boolean result = customer.enterPersonalInfo(
                customerID, name, phone);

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

                if (!input.hasNext()) {
                    return;
                }

                input.next();
            }

            int choice = input.nextInt();
            String type = problem.selectProblemType(choice);

            System.out.println("نوع القضية: " + type);

            if (choice >= 1 && choice <= 4) {

                customer.saveCustomerInfo(type);
                input.nextLine();

                int appointmentChoice = 0;

                while (appointmentChoice != 3) {

                    System.out.println("1. حجز موعد");
                    System.out.println("2. عرض المواعيد المحجوزة");
                    System.out.println("3. خروج");
                    System.out.println("الرجاء اختيار العملية:");

                    while (!input.hasNextInt()) {

                        System.out.println("الرجاء إدخال رقم صحيح:");

                        if (!input.hasNext()) {
                            return;
                        }

                        input.next();
                    }

                    appointmentChoice = input.nextInt();
                    input.nextLine();

                    switch (appointmentChoice) {

                        case 1:
                            customer.bookAppointment(input);
                            break;

                        case 2:
                            customer.viewBookedAppointments();
                            break;

                        case 3:
                            System.out.println("شكراً لاستخدام النظام");
                            break;

                        default:
                            System.out.println("اختيار غير صحيح");
                    }
                }

            }

        } else {

            System.out.println("البيانات المدخلة غير صحيحة");

        }
    }
}
