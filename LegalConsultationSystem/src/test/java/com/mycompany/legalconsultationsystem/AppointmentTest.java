/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.legalconsultationsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.util.Scanner;

/**
 *
 * @author alyah
 */
public class AppointmentTest {
    
    public AppointmentTest() {
    }

    @Test
    public void testBook() throws FileNotFoundException {
        System.out.println("book");
         int customerID = 1;
         String date = "2026-12-20";
         String time = "10:00";

         Appointment instance = new Appointment(customerID, date, time);
         File file = new File("appointments.txt");
         long oldSize = file.length();
         instance.book();
         
         assertTrue(file.exists());
         assertTrue(file.length() > oldSize);
         Scanner reader = new Scanner(file, "UTF-8");
         String result = "";
         while (reader.hasNextLine()) {
             result = result + reader.nextLine() + "\n";
         }
         reader.close();
        String expResult = "رقم العميل: " + customerID + "\n"
        + "تاريخ الموعد: " + date + "\n"
        + "وقت الموعد: " + time + "\n"
        + "حالة الموعد: محجوز\n";

         assertTrue(result.contains(expResult));
         System.out.println("testBook passed");
    }

    @Test
    public void testViewDetails() throws UnsupportedEncodingException {
        System.out.println("viewDetails");
        Appointment instance = new Appointment(1, "2026-12-20", "10:00");
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream oldOutput = System.out;

        try {
            System.setOut(new PrintStream(output, true, "UTF-8"));

            instance.viewDetails();

        } finally {
            System.setOut(oldOutput);
        }
        String result = output.toString("UTF-8");
        //
        assertTrue(result.contains("رقم الموعد:"));
        assertTrue(result.contains("تاريخ الموعد: 2026-12-20"));
        assertTrue(result.contains("وقت الموعد: 10:00"));
        assertTrue(result.contains("حالة الموعد: محجوز"));
        System.out.println("testViewDetails passed");
    }

    @Test
    public void testViewAppointmentsForCustomer() throws UnsupportedEncodingException {
        System.out.println("viewAppointmentsForCustomer");
        int customerID = 999;

        Appointment instance = new Appointment(customerID, "2026-12-25", "11:00");
        instance.book();
        Appointment other = new Appointment(998, "2026-12-26", "12:00");
        other.book();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream oldOutput = System.out;

        try {
            System.setOut(new PrintStream(output, true, "UTF-8"));
            Appointment.viewAppointmentsForCustomer(customerID);
        } finally {
            System.setOut(oldOutput);
        }
        String result = output.toString("UTF-8");
        assertTrue(result.contains("تاريخ الموعد: 2026-12-25"));
        assertTrue(result.contains("وقت الموعد: 11:00"));
        assertTrue(result.contains("حالة الموعد: محجوز"));
        assertFalse(result.contains("تاريخ الموعد: 2026-12-26"));
        System.out.println("testViewAppointmentsForCustomer passed");

    }
    @Test
    public void testNoAppointmentsFile() throws Exception {
    File file = new File("appointments.txt");
    File backup = new File("appointments_backup.txt");
    boolean exists = file.exists();

    if (exists) {
        assertFalse(backup.exists());
        assertTrue(file.renameTo(backup));
    }

    ByteArrayOutputStream output = new ByteArrayOutputStream();
    PrintStream oldOutput = System.out;

    try {
        System.setOut(new PrintStream(output, true, "UTF-8"));
        Appointment.viewAppointmentsForCustomer(1);
        String result = output.toString("UTF-8");
        assertTrue(result.contains("لا توجد مواعيد محجوزة"));
    } finally {
        System.setOut(oldOutput);
        if (exists) {
            assertTrue(backup.renameTo(file));
        }
    }
    System.out.println("testNoAppointmentsFile passed");
    }
   
    @Test
    public void testNoAppointmentsForCustomer() throws Exception {
    Appointment appointment = new Appointment(1, "2026-12-20", "10:00");
    appointment.book();
    PrintStream oldOutput = System.out;
    ByteArrayOutputStream output = new ByteArrayOutputStream();

    try {
        System.setOut(new PrintStream(output, true, "UTF-8"));
        Appointment.viewAppointmentsForCustomer(1000000);
        String result = output.toString("UTF-8");
        assertTrue(result.contains("لا توجد مواعيد محجوزة لهذا العميل"));
    } finally {
        System.setOut(oldOutput);
    }
    System.out.println("testNoAppointmentsForCustomer passed");
    }
}
