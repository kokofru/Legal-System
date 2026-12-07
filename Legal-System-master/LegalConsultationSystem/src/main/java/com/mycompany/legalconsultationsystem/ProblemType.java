/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.legalconsultationsystem;

/**
 *
 * @author DELL
 */
public class ProblemType {

    private String problemType;

    public String selectProblemType(int choice) {

        switch (choice) {
            case 1:
                problemType = "قضايا الأحوال الشخصية";
                break;

            case 2:
                problemType = "القضايا التجارية";
                break;

            case 3:
                problemType = "القضايا الجزائية";
                break;

            case 4:
                problemType = "قضايا الإقامة والجوازات";
                break;

            default:
                problemType = "اختيار غير صحيح";
        }

        return problemType;
    }

}
