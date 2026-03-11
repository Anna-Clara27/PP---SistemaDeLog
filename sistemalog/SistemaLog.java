/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemalog;

/**
 *
 * @author Anna
 */
public class SistemaLog {

    public static void main(String[] args) {
     
        Logger logger1 = Logger.getInstance();
        logger1.log("Sistema iniciado");

        Logger logger2 = Logger.getInstance();
        logger2.log("Usuário fez login");

        // Verificando se é a mesma instância
        if (logger1 == logger2) {
            System.out.println("Mesma instância de Logger (Singleton).");
        }
    }
}
