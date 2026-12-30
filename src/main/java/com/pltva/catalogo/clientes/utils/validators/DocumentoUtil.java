package com.pltva.catalogo.clientes.utils.validators;

public final class DocumentoUtil {

    private DocumentoUtil() {}

    public static boolean isValid(String documento) {
        if (documento == null || documento.isBlank()) return true;
        String digits = documento.replaceAll("\\D", "");
        return isValidCpf(digits) || isValidCnpj(digits);
    }

    public static boolean isValidCpf(String cpf) {
        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) return false;
        for (int i = 9; i < 11; i++) {
            int soma = 0;
            for (int j = 0; j < i; j++)
                soma += (cpf.charAt(j) - '0') * ((i + 1) - j);
            int dv = (soma * 10 % 11) % 10;
            if (dv != cpf.charAt(i) - '0') return false;
        }
        return true;
    }

    public static boolean isValidCnpj(String cnpj) {
        if (cnpj.length() != 14 || cnpj.matches("(\\d)\\1{13}")) return false;
        int[] w1 = {5,4,3,2,9,8,7,6,5,4,3,2};
        int[] w2 = {6,5,4,3,2,9,8,7,6,5,4,3,2};
        return dv(cnpj.substring(0,12), w1) == cnpj.charAt(12) - '0'
                && dv(cnpj.substring(0,12) + (cnpj.charAt(12)-'0'), w2) == cnpj.charAt(13) - '0';
    }

    private static int dv(String base, int[] pesos) {
        int soma = 0;
        for (int i = 0; i < pesos.length; i++)
            soma += (base.charAt(i) - '0') * pesos[i];
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }
}
