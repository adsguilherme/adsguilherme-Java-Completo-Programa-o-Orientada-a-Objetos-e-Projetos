package secao19gerericssetmap.model08.application;

import java.util.Map;
import java.util.TreeMap;

public class Program {
    public static void main(String[] args) {

        Map<String, String> cookies = new TreeMap<>();

        cookies.put("username", "maria"); // Chave e Valor
        cookies.put("email", "maria@gmail.com");
        cookies.put("phone", "99771122");
        cookies.remove("email");
        cookies.put("phone", "99771133"); // Aqui o valor 99771133 irá sobrescrever o valor 99771122

        System.out.println("Contains 'phone' key: " + cookies.containsKey("phone")); // retorna true
        System.out.println("Phone number: " + cookies.get("phone"));
        System.out.println("Email: " + cookies.get("email")); // retorna null
        System.out.println("Size: " + cookies.size()); // Retorna 2

        System.out.println("ALL COOKIES:");
        for (String key : cookies.keySet()) {
            System.out.println(key + ": " + cookies.get(key));
        }
    }
}
