/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.legalconsultationsystem;

import java.io.File;
import java.io.FileNotFoundException;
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

    }
    
}
