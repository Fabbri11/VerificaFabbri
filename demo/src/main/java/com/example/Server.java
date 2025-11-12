package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;     
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;


public class Server{
    public static void main(String[] args) throws IOException{
        final int PORT = 3000;

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Gioco dell'indovina numero");

            Socket s = serverSocket.accept();
            System.out.println("WELCOME INDOVINA v1 RANGE 1 100");
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            BufferedReader in1 = new BufferedReader(new InputStreamReader(s.getInputStream()));
            out.println("Inserisci il numero:");

            int segreto = ThreadLocalRandom.current().nextInt(1, 101);
            int scelta = 0;
            boolean giocoFinito = false;
            

            while (!giocoFinito) {
                if(scelta == segreto)  {
                    System.out.println("NUMERO INDOVINATO");
                } else if(scelta > segreto) {
                    System.out.println("NUMERO TROPPO ALTO");
                } else if(scelta < segreto) {
                    System.out.println("NUMERO TROPPO BASSO");
                }
            }
            
           





        }

    }
}
//ArrayList<Integer> numeri = new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0,0,0));
