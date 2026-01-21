package org.example.bankingapp.Model;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class BankService {


    private static Map<String, Account> bancoDatos = new HashMap<>();

    private static Account cuentaActiva;

    public static boolean registrarUsuario(String user, String pass, double saldoInicial) {
        if (!bancoDatos.containsKey(user)) {
            Account nuevaCuenta = new Account(user, pass, saldoInicial);
            bancoDatos.put(user, nuevaCuenta);
            return true;
        }
        return false; // El usuario ya existe
    }


    public static boolean Auth(String user, char[] pass) {
        if (bancoDatos.containsKey(user)) {
            Account acc = bancoDatos.get(user);

            char[] storedPass = acc.getPassword().toCharArray();



            boolean esValida = Arrays.equals(pass, storedPass);

            if (esValida) {
                cuentaActiva = acc;
                return true;
            }
        }
        return false;

    }

    public static Account getCurrentAcc() {
        return cuentaActiva;
    }




}
