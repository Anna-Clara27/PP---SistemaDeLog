/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemalog;

/**
 *
 * @author Anna
 */
public class Logger {
    
    private static Logger instance;
    private String logFile;

    private Logger() {
        this.logFile = "app.log";
    }

    public String getLogFile() {
        return logFile;
    }

    public void setLogFile(String logFile) {
        this.logFile = logFile;
    }

    // Método para obter a única instância
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    // Método para registrar mensagens
    public void log(String message) {
        System.out.println("Log (" + logFile + "): " + message);
    }
}