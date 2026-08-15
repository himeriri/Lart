/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lart;

/**
 *
 * @author CompLabC209-PC27
 */
public class Lart {

    public static void main(String[] args) {
       displayGreetings();
       displayInfo();
        
    }
    public static void displayGreetings(){
        System.out.println("Welcome to the aracne world.");
    }
    public static void displayInfo(){
        displayCharacter();
        displayClass();
    }
    public static void displayCharacter(){
        System.out.println("Name: Himeriri");
        System.out.println("Backstory: Born in a powerful family full of witches and arcanists.");
        System.out.println("Race: Arcanist");
        System.out.println("Race Description: A specialized magic user. An arcanist are individuals who possess unique cells that allow them to harness"
                + " arcane or magic.");
    }
    public static void displayClass(){
        System.out.println("Class: Witch");
        System.out.println("Class Description: Has the ability to use magic through drawing.");
        System.out.println("Unique Trait: Awakened Blood");
        System.out.println("Unique Trait Description: The blood has the ability to weild magic by using it as ink.");
        displaySkills();
    }
    public static void displaySkills(){
        inkBound();
        museCreation();
        bloodhoundGlyph();
        scholarsEye();
        
    }
    public static void inkBound(){
        System.out.println("The witch draws an object or creature using her arcane blood. Once completed, the drawing comes to life and assists her"
                + "in battle for a limited time.");
    }
     public static void museCreation(){
        System.out.println("The witch creates a massive arcane drawing capable of affecting reality itself. Once completed, the drawing manifests into a"
                + "powerful spell that deals massive damage to enemies.");
    }
     public static void bloodhoundGlyph(){
        System.out.println("The witch uses her arcane blood as ink to draw a spell in the air. Once completed, the spell manifests and strikes an enemy "
                + "with arcane energy.");
    }
      public static void scholarsEye(){
        System.out.println("The witch draws a mystical sigil that enhances her understanding and control of magic. It temporarily increases her spell power"
                + "and accuracy.");
        
    }
}
