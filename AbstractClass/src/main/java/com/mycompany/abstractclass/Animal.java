/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.abstractclass;

/**
 *
 * @author Student
 */
abstract public class Animal {
   void makeSound(){ // Method called makeSound
      // an Abstract method does not have implementation(System.out.print())
   }
}
 class Dog extends Animal{ // Derived class Dog which uses the same method as Class Animal
   void makeSound(){
       System.out.println("Dog barks"); // This is the implementation
   }  
 }
class Cat extends Animal{
    void makeSound(){ //Derived class CAT which uses the same method as Class Animal
        System.out.println("Cat meows!");
    }
    
}