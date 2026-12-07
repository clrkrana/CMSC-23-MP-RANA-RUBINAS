// Stage 3B: QuestionBank Class
// Goal: Make a class that contains all the questions.

package com.example.cmsc23mpranarubinas.model;

import java.util.ArrayList;
import java.util.List;

public class QuestionBank {

    public static List<Question> createQuestions() {
        List<Question> list = new ArrayList<>();

        // Questions 1 - 5

        // Question 1
        list.add(new Question("What body part is used to whistle?",
                "Eyes", "Hair", "Mouth", "Legs", 2));

        // Question 2
        list.add(new Question("What equipment is used by construction workers to protect their heads?",
                "Helmet", "Gloves", "Goggles", "Sledgehammer", 0));

        // Question 3
        list.add(new Question("How many colors are traditionally listed in a rainbow?",
                "Seven", "Five", "Six", "Eight", 0));

        // Question 4
        list.add(new Question("How many sides does an Octagon have?",
                "Three", "Seven", "Six", "Eight", 3));

        // Question 5
        list.add(new Question("Which star-shaped lantern is a classic symbol of Christmas in the Philippines?",
                "Salakot", "Parol", "Kalesa", "Bibingka", 1));


        // Questions 6 - 10

        // Question 6
        list.add(new Question("Which planet in our solar system is also known as the Red Planet?",
                "Venus", "Jupiter", "Mars", "Mercury", 2));

        // Question 7
        list.add(new Question("Which gas do green plants absorb from the atmosphere during photosynthesis?",
                "Methane", "Oxygen", "Propane", "Carbon Dioxide", 3));

        // Question 8
        list.add(new Question("Which structure is the largest organ of the human body by surface area and weight?",
                "Skin", "Lungs", "Large Intestine", "Small Intestine", 0));

        // Question 9
        list.add(new Question("Which animal is most widely cited as having internal organs (especially the heart, kidneys, and lungs) that closely resemble human organs in size and anatomy?",
                "Cow", "Pig", "Horse", "Sea Cow", 1));

        // Question 10
        list.add(new Question("Manila became the capital of the Philippines so ships could enter and exit more easily and trade could grow. Which city was originally set up as the first Spanish settlement before the capital moved to Manila?",
                "Vigan", "Cebu", "Iloilo", "Zamboanga", 1));


        // Questions 11 - 15

        // Question 11
        list.add(new Question("How many islands officially make up the Philippines, temporary sandbars and landforms exposed only at low tide are NOT included?",
                "8,500", "7,107", "9,210", "7,641", 3));

        // Question 12
        list.add(new Question("Which campus was the first to be established as the original site of the University of the Philippines upon its founding in 1908?",
                "UP Diliman", "UP Baguio", "UP Manila", "UP Los Baños", 2));

        // Question 13
        list.add(new Question("What is the complete birth name of the Philippine national hero José Rizal, including all of his given family names?",
                "José Francisco Rizal Mercado y Alonzo Realonda", "José Protasio Rizal Mercado y Alonso Realonda", "José Protasio Mercado y Alonso Quintos", "José Paciano Rizal Mercado y Teodora Alonso", 1));

        // Question 14
        list.add(new Question("Who became the first president of the Philippines elected under the 1987 Constitution following the People Power Revolution?",
                "Corazon Aquino", "Ramon Magsaysay", "Manuel L. Quezon", "Fidel V. Ramos", 3));

        // Question 15
        list.add(new Question("To uplift the image of the native Filipino dogs (previously referred to as askals or asong kalye) the Philippine Animal Welfare Society (PAWS) pushed to rebrand them as aspins, short for asong Pinoy. When was this shift to the term aspin pushed by PAWS?",
                "2001", "2018", "2007", "2014", 2));


        return list;
    }
}
