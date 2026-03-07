package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Pregunta> preguntes = inicialitzarPreguntes();
        Test test = new Test(preguntes);

        boolean finalitzar = false;

        while (!finalitzar) {
            mostrarPregunta(test);

            System.out.println("Tria una opció: 1.Endarrera, 2. Respondre, 3. Endavant, 4. Finalitzar");
            int opcio = scanner.nextInt();

            if (opcio == 1) {
                boolean retrocedeix = test.anarEndarrera();
                if (!retrocedeix) {
                    System.out.println("No pots anar endarrera!");
                }
            } else if (opcio == 2) {
                String[] respostes = test.getRespostesPreguntaActual();
                System.out.print("La teva resposta és: ");
                int resposta = scanner.nextInt();
                if (resposta < 1 || resposta > respostes.length) {
                    System.out.println("Resposta no vàlida.");
                } else {
                    test.respondre(resposta - 1);
                    System.out.println("Resposta guardada.");
                    test.anarEndavant();
                }
            } else if (opcio == 3) {
                boolean avança = test.anarEndavant();
                if (!avança) {
                    System.out.println("No pots anar endavant!");
                }
            } else if (opcio == 4) {
                finalitzar = true;
            } else {
                System.out.println("Opció no vàlida.");
            }
        }

        double nota = test.solucionarTest();
        nota = Math.round(nota * 100.0) / 100.0;
        System.out.println("Has aconseguit un " + nota);
    }

    public static void mostrarPregunta(Test test) {
        int numPregunta = test.getNumeroPregunta();
        String enunciat = test.getEnunciatPreguntaActual();
        String[] respostes = test.getRespostesPreguntaActual();

        System.out.print("pregunta " + (numPregunta + 1) + "." + enunciat + " ");
        for (int i = 0; i < respostes.length; i++) {
            System.out.print((i + 1) + "." + respostes[i] + " ");
        }
        System.out.println();
    }

    public static ArrayList<Pregunta> inicialitzarPreguntes() {
        ArrayList<Pregunta> preguntes = new ArrayList<>();

        preguntes.add(new Pregunta("Qui va pintar el Guernica",
                new String[]{"Velàzquez", "Goya", "Picasso"}, 2));
        preguntes.add(new Pregunta("Qui va escriure Alicia al país de les meravelles",
                new String[]{"Grimm", "Stevenson", "Carrol"}, 2));
        preguntes.add(new Pregunta("Quina és la magnitud que relaciona espai i temps",
                new String[]{"velocitat", "temperatura", "pes"}, 0));
        preguntes.add(new Pregunta("Si el radi d'una circumferència és 4, el seu diàmetre és",
                new String[]{"4", "8", "12", "14"}, 1));
        preguntes.add(new Pregunta("Quants segons té 1 hora",
                new String[]{"420", "760", "3600"}, 2));
        preguntes.add(new Pregunta("Quin no és un llenguatge de programació",
                new String[]{"java", "php", "samsung"}, 2));
        preguntes.add(new Pregunta("Dins un termòmetre hi trobem",
                new String[]{"aigua", "aigua amb gas", "mercuri"}, 2));
        preguntes.add(new Pregunta("L'Acropolis es troba a",
                new String[]{"Atenes", "Roma", "París"}, 0));
        preguntes.add(new Pregunta("L'element químic amb símbol Fe és ",
                new String[]{"Estronci", "Ferro", "Feril·li"}, 1));
        preguntes.add(new Pregunta("La capital d'Estats Units és",
                new String[]{"Georgetown", "New York", "Washington"}, 2));

        return preguntes;
    }
}