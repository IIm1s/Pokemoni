package Karlis_Sants;

import java.util.ArrayList;
import java.util.Random;

import javax.swing.JOptionPane;

public class Pokedatnis {

	public static void main(String[] args) {
//https://pokemondb.net/pokedex/pikachu
//https://pokemondb.net/mechanics/hidden
//        ArrayList<NorekinuKarte> cards = new ArrayList<>();
        Random random = new Random();

        int choice, choiceKarte, jane;

        do {

            String[] options = {
                "Izvēlies sakuma pokemon",
                "Aplūkpot pokemona atributus",
                "Izsaukt metodi",
                "Uzsākt cīņu",
                "Dzēst karti",
                "Iziet",
                "Slepenais",
            };

            choice = JOptionPane.showOptionDialog(
                null,
                "Ko vēlaties darīt?",
                "Banka",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
            );

            switch (choice) {

                case 0: {
                	//Squirtle un Pikachu
                	//• Static (Standard Ability): Gives attacking Pokémon a 30% chance of getting
                	//paralyzed when they hit Pikachu with a move that makes physical contact.
                	//• Lightning Rod (Hidden Ability): Draws Electric-type moves toward Pikachu,
                	//negating their damage and boosting Pikachu's Special Attack stat
                	//------------------------------------------------------------------------//
                	//• Standard Ability: Torrent — Powers up Water-type moves when HP is low.
                	//Torrent, which boosts the power of its Water-type moves when its HP is low
                	//(1/3 or less, giving a 1.5× boost)
                	//• Hidden Ability (rarer): Rain Dish — Gradually restores HP during rain.
                	
                	
                	break;
                }

                             
                case 2:{
                    JOptionPane.showMessageDialog(
                        null,
                        "Uz redzēšanos!"
                    );
                    break;
                }// case 2 - iziet
            }
        }while (choice != 2 && choice != -1); // do...while{}
    }// main
  }// class
