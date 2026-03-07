package com.example;

import java.util.ArrayList;

public class Test {
    private ArrayList<Pregunta> preguntes;
    private int[] respostes;
    private int numPregunta;

    public Test(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
        this.respostes = new int[preguntes.size()];
        for (int i = 0; i < respostes.length; i++) {
            respostes[i] = -1;
        }
        this.numPregunta = 0;
    }

    public String getEnunciatPreguntaActual() {
        return preguntes.get(numPregunta).getEnunciat();
    }

    public String[] getRespostesPreguntaActual() {
        return preguntes.get(numPregunta).getRespostes();
    }

    public int getNumeroPregunta() {
        return numPregunta;
    }

    public void respondre(int resposta) {
        respostes[numPregunta] = resposta;
    }

    public boolean anarEndavant() {
        if (numPregunta < preguntes.size() - 1) {
            numPregunta++;
            return true;
        }
        return false;
    }

    public boolean anarEndarrera() {
        if (numPregunta > 0) {
            numPregunta--;
            return true;
        }
        return false;
    }

    public double solucionarTest() {
        double puntuacio = 0;
        double valorCorrecta = 10.0 / preguntes.size();

        for (int i = 0; i < preguntes.size(); i++) {
            if (respostes[i] == -1) {
                continue;
            } else if (respostes[i] == preguntes.get(i).getCorrecta()) {
                puntuacio += valorCorrecta;
            } else {
                int numRespostes = preguntes.get(i).getRespostes().length;
                puntuacio -= valorCorrecta / numRespostes;
            }
        }

        return puntuacio;
    }

}
