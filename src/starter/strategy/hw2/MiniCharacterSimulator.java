package starter.strategy.hw2;

import java.util.*;

interface WeaponBehavior {
	void useWeapon();// xxx your codes
}

class AxeBehavior implements WeaponBehavior {
	public void useWeapon(){
		System.out.println(" chopping with an axe.");
	}
}

class SwordBehavior implements WeaponBehavior {
	public void useWeapon(){
		System.out.println(" swinging a sword.");
	}
}

class KnifeBehavior implements WeaponBehavior {
	public void useWeapon(){
		System.out.println(" cutting with a knife.");
	}
}

class BowAndArrowBehavior implements WeaponBehavior {
	public void useWeapon(){
		System.out.println(" shooting with a bow and an arrow.");
	}
}

abstract class Character {
	WeaponBehavior weapon;
	void fight() {
	}
	void setWeapon(WeaponBehavior w) {
		this.weapon = w;
	}
}

class King extends Character {
	public King() {
		setWeapon(weapon = new SwordBehavior());
	}
	@Override
	void fight() {
	System.out.print("The King is"); 
	weapon.useWeapon();
		
	}
}

class Knight extends Character {
	public Knight() {
		setWeapon(weapon = new SwordBehavior());
	}
	@Override
	void fight() {
	System.out.print("The Knight is"); 
	weapon.useWeapon();
		
	}
}

class Queen extends Character {
	public Queen() {
		setWeapon(weapon = new SwordBehavior());
	}
	@Override
	void fight() {
	System.out.print("The Queen is"); 
	weapon.useWeapon();
		
	}
}

class Troll extends Character {
	public Troll() {
		setWeapon(weapon = new SwordBehavior());
	}
	@Override
	void fight() {
	System.out.print("The Troll is"); 
	weapon.useWeapon();
		
	}
}

public class MiniCharacterSimulator {
	public static void main(String[] args) {
		SwordBehavior sword = new SwordBehavior();
		BowAndArrowBehavior bowArrow = new BowAndArrowBehavior();
		KnifeBehavior knife = new KnifeBehavior();
		AxeBehavior axe = new AxeBehavior();
		WeaponBehavior stone = () -> System.out.println("throwing a stone.");

		List<WeaponBehavior> weapons = List.of(sword, bowArrow, knife, axe, stone);

		King king = new King();
		Queen queen = new Queen();
		Knight knight = new Knight();
		Troll troll = new Troll();
		List<Character> characters = List.of(king, queen, knight, troll);

		System.out.println();
		for (Character c : characters) {
			for (WeaponBehavior w : weapons) {
				c.setWeapon(w);
				c.fight();
			}
			System.out.println();
		}
	}
}
