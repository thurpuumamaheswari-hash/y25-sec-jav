package com.hm;



	
		// Parent class
		class Animal {
		    void sound() {
		        System.out.println("Animal makes a sound");
		    }
		}

		// Child class 1
		class Dog extends Animal {
		    @Override
		    void sound() {
		        System.out.println("Dog barks");
		    }
		}

		// Child class 2
		class Cat extends Animal {
		    @Override
		    void sound() {
		        System.out.println("Cat meows");
		    }
		}
		public class HM8Polymerizationdemo {
		
		    public static void main(String[] args) {
		        Animal a; // Parent class reference

		        // Dynamic method dispatch
		        a = new Dog(); // Parent reference points to Dog object
		        a.sound();     // Calls Dog's sound()

		        a = new Cat(); // Parent reference points to Cat object
		        a.sound();     // Calls Cat's sound()

		        a = new Animal(); // Parent reference points to Animal object
		        a.sound();        // Calls Animal's sound()
		    }
		}
