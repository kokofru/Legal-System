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
public class CustomerTest {
    
    public CustomerTest() {
    }

    @org.junit.jupiter.api.Test
    public void testEnterPersonalInfo() {
        System.out.println("enterPersonalInfo");
        Customer instance = new Customer();

        assertTrue(instance.enterPersonalInfo(1, "Sara Ahmed", "0501234567"));

        assertFalse(instance.enterPersonalInfo(1, "", "0501234567"));

        assertFalse(instance.enterPersonalInfo(1, "   ", "0501234567"));

        assertFalse(instance.enterPersonalInfo(1, null, "0501234567"));

        assertFalse(instance.enterPersonalInfo(1, "Sara Ahmed", "12345"));

        assertFalse(instance.enterPersonalInfo(1, "Sara Ahmed", "05012345678"));

        assertFalse(instance.enterPersonalInfo(1, "Sara Ahmed", "0601234567"));

        assertFalse(instance.enterPersonalInfo(1, "Sara Ahmed", "050123abcd"));

        assertFalse(instance.enterPersonalInfo(1, "Sara Ahmed", null));

        assertFalse(instance.enterPersonalInfo(0, "Sara Ahmed", "0501234567"));

        assertFalse(instance.enterPersonalInfo(-1, "Sara Ahmed", "0501234567"));

    }

    @org.junit.jupiter.api.Test
    public void testGetNextID() {
        System.out.println("getNextID");
       int result = Customer.getNextID();
        assertTrue(result > 0);
        Customer instance = new Customer();
        instance.enterPersonalInfo(result, "Sara Ahmed", "0501234567");
        instance.saveCustomerInfo("القضايا التجارية");
        int nextID = Customer.getNextID();
        assertEquals(result + 1, nextID);
    }

    @org.junit.jupiter.api.Test
    public void testSaveCustomerInfo() throws IOException {
        System.out.println("saveCustomerInfo");
        Customer instance = new Customer();

        int id = Customer.getNextID();
        String name = "Nora Ahmed";
        String phone = "0551234567";
        String problemType = "القضايا التجارية";

        assertTrue(instance.enterPersonalInfo(id, name, phone));
        instance.saveCustomerInfo(problemType);

        java.io.File file = new java.io.File("customers.txt");
        assertTrue(file.exists());
        String data = java.nio.file.Files.readString(file.toPath());
        assertTrue(data.contains("رقم العميل: " + id + "\n"
                + "الاسم: " + name + "\n"
                + "رقم الجوال: " + phone + "\n"
                + "نوع القضية: " + problemType));

    }
    
}
