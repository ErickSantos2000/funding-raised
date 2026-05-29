package com.checkr.interviews;

import java.util.*;
import java.io.IOException;

/**
 * Fachada principal (Facade) para busca de financiamentos.
 * Mantem a interface original mas delega o trabalho para o Repository.
 * Aplica: Low Coupling (GRASP) e SRP (SOLID).
 */
public class FundingRaised {
    private static final String DEFAULT_FILE = "startup_funding.csv";

    // Metodo para buscar varios registros
    public static List<Map<String, String>> where(Map<String, String> options) throws IOException {
        // Delega a responsabilidade de carregar e filtrar para o Repository
        FundingRepository repository = new FundingRepository(DEFAULT_FILE);
        return repository.findWhere(options);
    }

    // Metodo para buscar apenas um registro
    public static Map<String, String> findBy(Map<String, String> options) throws IOException, NoSuchEntryException {
        // Delega a busca individual para o Repository
        FundingRepository repository = new FundingRepository(DEFAULT_FILE);
        return repository.findOne(options);
    }

    public static void main(String[] args) {
        try {
            // Exemplo de uso da API refatorada
            Map<String, String> options = new HashMap<>();
            options.put("company_name", "Facebook");
            options.put("round", "a");
            
            // O comportamento externo continua exatamente o mesmo
            System.out.print(FundingRaised.where(options).size());
        } catch(IOException e) {
            System.out.print(e.getMessage());
            System.out.print("error");
        }
    }
}

class NoSuchEntryException extends Exception {}
