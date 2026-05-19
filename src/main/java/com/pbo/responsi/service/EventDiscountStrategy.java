/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.responsi.service;

/**
 *
 * @author JOJO0007
 */
public class EventDiscountStrategy implements DiscountStrategy {
    
    private static final double DISCOUNT_RATE = 0,12; //12%
    
    
    public double calculateDiscount(double totalAmount){
        return totalAmount * DISCOUNT_RATE;
    }
    public String getDiscountName(){
        return "Event 12.12 BJIRRRRR";
    }
    
}
