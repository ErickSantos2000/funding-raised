package com.checkr.interviews;

import java.util.*;
import java.io.IOException;

/**
 * Fachada simplificada.
 * Agora apenas delega para o Repository, mantendo a compatibilidade.
 */
public class FundingRaised {
    private static final String DEFAULT_FILE = "startup_funding.csv";

    public static List<Map<String, String>> where(Map<String, String> options) throws IOException {
        FundingRepository repository = new FundingRepository(DEFAULT_FILE);
        return repository.findWhere(options);
    }

    public static Map<String, String> findBy(Map<String, String> options) throws IOException, NoSuchEntryException {
        FundingRepository repository = new FundingRepository(DEFAULT_FILE);
        return repository.findOne(options);
    }

    public static void main(String[] args) {
        try {
            Map<String, String> options = new HashMap<>();
            options.put("company_name", "Facebook");
            options.put("round", "a");
            System.out.print(FundingRaised.where(options).size());
        } catch(IOException e) {
            System.out.print(e.getMessage());
            System.out.print("error");
        }
    }
}

class NoSuchEntryException extends Exception {}
