package com.mrunal.Polymorphism.basic;

public class Runner {
	public static void main(String[] args) {
		
		Animal myAnimal = new Animal();
		Dog myDog = new Dog();
		Cat myCat=new Cat();
		
		myAnimal.animalSound();
		myDog.animalSound();
		myCat.animalSound();
		
				
	}

}
