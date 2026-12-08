package com.mycompany.legalconsultationsystem;

import java.io.*;
import java.time.*;
import java.util.Scanner;

public class Appointment {

    private int appointmentID;
    private int customerID;
    private String date;
    private String time;
    private String status;

    public Appointment(int customerID, String date, String time) {
        this.appointmentID = getNextID();
        this.customerID = customerID;
        this.date = date;
        this.time = time;
        this.status = "محجوز";
    }

    public void book() {
        try {
            FileWriter writer = new FileWriter("appointments.txt", true);

            writer.write("رقم الموعد: " + appointmentID + "\n");
            writer.write("رقم العميل: " + customerID + "\n");
            writer.write("تاريخ الموعد: " + date + "\n");
            writer.write("وقت الموعد: " + time + "\n");
            writer.write("حالة الموعد: " + status + "\n");
            writer.write("--------------------\n");

            writer.close();

            System.out.println("تم حجز الموعد بنجاح");

        } catch (IOException e) {
            System.out.println("حدث خطأ أثناء حفظ الموعد");
        }
    }

    public void viewDetails() {
        System.out.println("رقم الموعد: " + appointmentID);
        System.out.println("تاريخ الموعد: " + date);
        System.out.println("وقت الموعد: " + time);
        System.out.println("حالة الموعد: " + status);
    }

    private static int getNextID() {
        int id = 1;

        try {
            File file = new File("appointments.txt");
            Scanner reader = new Scanner(file, "UTF-8");

            while (reader.hasNextLine()) {
                if (reader.nextLine().startsWith("رقم الموعد:")) {
                    id++;
                }
            }

            reader.close();

        } catch (FileNotFoundException e) {
            id = 1;
        }

        return id;
    }

    public static void viewAppointmentsForCustomer(int customerID) {

        try {
            File file = new File("appointments.txt");

            if (!file.exists()) {
                System.out.println("لا توجد مواعيد محجوزة");
                return;
            }

            Scanner reader = new Scanner(file, "UTF-8");
            boolean found = false;

            while (reader.hasNextLine()) {

                String idLine = reader.nextLine();

                if (idLine.startsWith("رقم الموعد:")) {

                    String customerLine = reader.nextLine();
                    String dateLine = reader.nextLine();
                    String timeLine = reader.nextLine();
                    String statusLine = reader.nextLine();

                    if (customerLine.equals("رقم العميل: " + customerID)) {

                        System.out.println(idLine);
                        System.out.println(dateLine);
                        System.out.println(timeLine);
                        System.out.println(statusLine);

                        found = true;
                    }

                    if (reader.hasNextLine()) {
                        reader.nextLine();
                    }
                }
            }

            reader.close();

            if (!found) {
                System.out.println("لا توجد مواعيد محجوزة لهذا العميل");
            }

        } catch (IOException e) {
            System.out.println("حدث خطأ أثناء عرض المواعيد");
        }
    }
}
