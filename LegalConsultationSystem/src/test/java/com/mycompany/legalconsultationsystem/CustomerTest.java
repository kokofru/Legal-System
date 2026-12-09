
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.legalconsultationsystem;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author alyah
 */
public class CustomerTest {

    public CustomerTest() {
    }

    @Test
    public void testEnterPersonalInfo() {
        System.out.println("enterPersonalInfo");
        int customerID = 1;
        String name = "Sara";
        String phone = "0501234567";
        Customer instance = new Customer();

        boolean expResult = true;
        boolean result = instance.enterPersonalInfo(customerID, name, phone);

        assertEquals(expResult, result);
        assertFalse(instance.enterPersonalInfo(0, name, phone));
        assertFalse(instance.enterPersonalInfo(1, "", phone));
        assertFalse(instance.enterPersonalInfo(1, name, "12345"));
        assertFalse(instance.enterPersonalInfo(1, null, phone));
        assertFalse(instance.enterPersonalInfo(1, name, null));
        assertFalse(instance.enterPersonalInfo(1, "   ", phone));

        System.out.println("testEnterPersonalInfo passed");
    }

    @Test
    public void testGetNextID() throws FileNotFoundException {
        System.out.println("getNextID");
        int expResult = 1;
        File file = new File("customers.txt");

        if (file.exists()) {
            Scanner reader = new Scanner(file, "UTF-8");

            while (reader.hasNextLine()) {
                if (reader.nextLine().startsWith("رقم العميل:")) {
                    expResult++;
                }
            }

            reader.close();
        }

        int result = Customer.getNextID();

        assertEquals(expResult, result);
        System.out.println("testGetNextID passed");
    }

    @Test
    public void testSaveCustomerInfo() throws FileNotFoundException {
        System.out.println("saveCustomerInfo");
        int customerID = Customer.getNextID();
        String name = "Sara";
        String phone = "0501234567";
        String problemType = "القضايا التجارية";

        Customer instance = new Customer();

        assertTrue(instance.enterPersonalInfo(customerID, name, phone));

        File file = new File("customers.txt");
        long oldSize = file.length();

        instance.saveCustomerInfo(problemType);

        assertTrue(file.exists());
        assertTrue(file.length() > oldSize);

        Scanner reader = new Scanner(file, "UTF-8");
        String result = "";

        while (reader.hasNextLine()) {
            result = result + reader.nextLine() + "\n";
        }

        reader.close();

        String expResult = "رقم العميل: " + customerID + "\n"
                + "الاسم: " + name + "\n"
                + "رقم الجوال: " + phone + "\n"
                + "نوع القضية: " + problemType + "\n";

        assertTrue(result.contains(expResult));
        System.out.println("testSaveCustomerInfo passed");
    }

    @Test
    public void testInvalidDate() throws Exception {
        String input = "Sara\n0501234567\n2\n1\n2026-13-20\n3\n";

        InputStream oldInput = System.in;
        PrintStream oldOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            System.setOut(new PrintStream(output, true, "UTF-8"));

            LegalConsultationSystem.main(null);

            String result = output.toString("UTF-8");

            assertTrue(result.contains("صيغة التاريخ أو الوقت غير صحيحة"), result);

        } finally {
            System.setIn(oldInput);
            System.setOut(oldOutput);
        }

        System.out.println("testInvalidDate passed");
    }

    @Test
    public void testInvalidTime() throws Exception {
        String input = "Sara\n0501234567\n2\n1\n2026-12-20\n25:70\n3\n";

        InputStream oldInput = System.in;
        PrintStream oldOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            System.setOut(new PrintStream(output, true, "UTF-8"));

            LegalConsultationSystem.main(null);

            String result = output.toString("UTF-8");

            assertTrue(result.contains("صيغة التاريخ أو الوقت غير صحيحة"), result);

        } finally {
            System.setIn(oldInput);
            System.setOut(oldOutput);
        }

        System.out.println("testInvalidTime passed");
    }
}
