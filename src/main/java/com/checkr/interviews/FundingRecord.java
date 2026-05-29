package com.checkr.interviews;

import java.util.HashMap;
import java.util.Map;

/**
 * Representa um registro de financiamento.
 * Aplica: Creator (GRASP) e SRP (SOLID).
 */
public class FundingRecord {
    private final Map<String, String> data;

    public FundingRecord(String[] row) {
        this.data = new HashMap<>();
        this.data.put("permalink", row[0]);
        this.data.put("company_name", row[1]);
        this.data.put("number_employees", row[2]);
        this.data.put("category", row[3]);
        this.data.put("city", row[4]);
        this.data.put("state", row[5]);
        this.data.put("funded_date", row[6]);
        this.data.put("raised_amount", row[7]);
        this.data.put("raised_currency", row[8]);
        this.data.put("round", row[9]);
    }

    public Map<String, String> toMap() {
        return new HashMap<>(data);
    }

    /**
     * Information Expert (GRASP): A própria classe sabe se ela combina com os filtros.
     */
    public boolean matches(Map<String, String> options) {
        for (String key : options.keySet()) {
            if (data.containsKey(key)) {
                if (!data.get(key).equals(options.get(key))) {
                    return false;
                }
            }
        }
        return true;
    }
}
