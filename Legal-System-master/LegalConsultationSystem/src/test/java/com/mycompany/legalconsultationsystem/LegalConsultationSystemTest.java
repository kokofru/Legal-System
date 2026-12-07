/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.legalconsultationsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author alyah
 */
public class LegalConsultationSystemTest {
    
    public LegalConsultationSystemTest() {
    }

    @Test
    public void testMain() {
        System.out.println("main");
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
    public void testInvalidPhone() throws Exception {
    String data = "Sara Ahmed\n12345\n";

    java.io.InputStream oldInput = System.in;
    java.io.PrintStream oldOutput = System.out;

    java.io.ByteArrayOutputStream output =
            new java.io.ByteArrayOutputStream();

    try {
        System.setIn(new java.io.ByteArrayInputStream(data.getBytes()));
        System.setOut(new java.io.PrintStream(output));

        LegalConsultationSystem.main(null);

        String result = output.toString("UTF-8");

        assertTrue(result.contains("البيانات المدخلة غير صحيحة"));
        assertFalse(result.contains("تم حجز الموعد بنجاح"));

    } finally {
        System.setIn(oldInput);
        System.setOut(oldOutput);
    }
    }

    @Test
    public void testEmptyName() throws Exception {
    String data = "\n0501234567\n";

    java.io.InputStream oldInput = System.in;
    java.io.PrintStream oldOutput = System.out;

    java.io.ByteArrayOutputStream output =
            new java.io.ByteArrayOutputStream();

    try {
        System.setIn(new java.io.ByteArrayInputStream(data.getBytes()));
        System.setOut(new java.io.PrintStream(output, true, "UTF-8"));

        LegalConsultationSystem.main(null);

        String result = output.toString("UTF-8");

        assertTrue(result.contains("البيانات المدخلة غير صحيحة"));
        assertFalse(result.contains("تم حجز الموعد بنجاح"));

    } finally {
        System.setIn(oldInput);
        System.setOut(oldOutput);
    }
    }
    
    @Test
    public void testInvalidChoice() throws Exception {
    String data = "Sara Ahmed\n0501234567\n5\n";

    java.io.InputStream oldInput = System.in;
    java.io.PrintStream oldOutput = System.out;

    java.io.ByteArrayOutputStream output =
            new java.io.ByteArrayOutputStream();

    try {
        System.setIn(new java.io.ByteArrayInputStream(data.getBytes()));
        System.setOut(new java.io.PrintStream(output, true, "UTF-8"));

        LegalConsultationSystem.main(null);

        String result = output.toString("UTF-8");

        assertTrue(result.contains("اختيار غير صحيح"));
        assertFalse(result.contains("تم حجز الموعد بنجاح"));

    } finally {
        System.setIn(oldInput);
        System.setOut(oldOutput);
    }
    }
    
    @Test
    public void testLetterChoice() throws Exception {
    String data = "Sara Ahmed\n0501234567\nA\n2\n2026-12-20\n10:00\n";

    java.io.InputStream oldInput = System.in;
    java.io.PrintStream oldOutput = System.out;

    java.io.ByteArrayOutputStream output =
            new java.io.ByteArrayOutputStream();

    try {
        System.setIn(new java.io.ByteArrayInputStream(data.getBytes()));
        System.setOut(new java.io.PrintStream(output, true, "UTF-8"));

        LegalConsultationSystem.main(null);

        String result = output.toString("UTF-8");

        assertTrue(result.contains("إدخال رقم صحيح"));
        assertTrue(result.contains("نوع القضية: القضايا التجارية"));
        assertTrue(result.contains("تم حجز الموعد بنجاح"));

    } finally {
        System.setIn(oldInput);
        System.setOut(oldOutput);
    }
    }
}
