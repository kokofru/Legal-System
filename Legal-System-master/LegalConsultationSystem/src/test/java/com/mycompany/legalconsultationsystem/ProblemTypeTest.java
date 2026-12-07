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
public class ProblemTypeTest {
    
    public ProblemTypeTest() {
    }

    @Test
    public void testSelectProblemType() {
        System.out.println("selectProblemType");
        ProblemType instance = new ProblemType();

        assertEquals("قضايا الأحوال الشخصية", instance.selectProblemType(1));
        assertEquals("القضايا التجارية", instance.selectProblemType(2));
        assertEquals("القضايا الجزائية", instance.selectProblemType(3));
        assertEquals("قضايا الإقامة والجوازات", instance.selectProblemType(4));
        assertEquals("اختيار غير صحيح", instance.selectProblemType(0));
        assertEquals("اختيار غير صحيح", instance.selectProblemType(5));
        assertEquals("اختيار غير صحيح", instance.selectProblemType(-1));

    }
    
}
