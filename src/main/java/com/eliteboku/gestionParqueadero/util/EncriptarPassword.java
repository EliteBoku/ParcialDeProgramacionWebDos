package com.eliteboku.gestionParqueadero.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class EncriptarPassword {
        public static void main(String[] args) {
            String[] passwords = {"123", "1234", "12345"};
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            for (String password : passwords) {
                String encrypted = encoder.encode(password);
                System.out.println("Password: " + password);
                System.out.println("Encriptado: " + encrypted);
                System.out.println("-----------------------------------");
            }
        }
}
