/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.abstractclass;

/**
 *
 * @author Student
 */
public class AbstractClassDemo {

    public static void main(String[] args) {
      Animal a1 = new Dog();
      Animal a2 =new Cat();
      
      a1.makeSound();
      a2.makeSound();
    }
}
