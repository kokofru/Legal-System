/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.legalconsultationsystem;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author alyah
 */
public class AppointmentTest {
    
    public AppointmentTest() {
    }

    @Test
    public void testBook() throws IOException {
        System.out.println("book");
        int customerID = 1;
        String date = "2026-12-20";
        String time = "10:00";

        Appointment instance = new Appointment(customerID, date, time);
        instance.book();

        java.io.File file = new java.io.File("appointments.txt");

        assertTrue(file.exists());

        String data = java.nio.file.Files.readString(file.toPath());

        assertTrue(data.contains("رقم العميل: " + customerID + "\n" + "تاريخ الموعد: " + date + "\n" + "وقت الموعد: " + time + "\n" + "حالة الموعد: محجوز"));

    }

    @Test
    public void testViewDetails() {
        System.out.println("viewDetails");
        Appointment instance = new Appointment(1, "2026-12-20", "10:00");

        java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();
        java.io.PrintStream oldOutput = System.out;

        try {
            System.setOut(new java.io.PrintStream(output, true, java.nio.charset.StandardCharsets.UTF_8));

            instance.viewDetails();
        } finally {
            System.setOut(oldOutput);
        }

        String result = output.toString(java.nio.charset.StandardCharsets.UTF_8);

        assertTrue(result.contains("رقم الموعد:"));
        assertTrue(result.contains("تاريخ الموعد: 2026-12-20"));
        assertTrue(result.contains("وقت الموعد: 10:00"));
        assertTrue(result.contains("حالة الموعد: محجوز"));

        
    }

    @Test
    public void testViewAppointmentsForCustomer() {
        System.out.println("viewAppointmentsForCustomer");
        Appointment instance = new Appointment(1, "2026-12-20", "10:00");

        java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();
        java.io.PrintStream oldOutput = System.out;

        try {
            System.setOut(new java.io.PrintStream(output, true, java.nio.charset.StandardCharsets.UTF_8));

            instance.viewDetails();
        } finally {
            System.setOut(oldOutput);
        }

        String result = output.toString(java.nio.charset.StandardCharsets.UTF_8);

        assertTrue(result.contains("رقم الموعد:"));
        assertTrue(result.contains("تاريخ الموعد: 2026-12-20"));
        assertTrue(result.contains("وقت الموعد: 10:00"));
        assertTrue(result.contains("حالة الموعد: محجوز"));

    }
    
}
