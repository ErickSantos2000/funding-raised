package com.checkr.interviews;

import java.util.HashMap;
import java.util.Map;

/**
 * Representa um registro de financiamento individual.
 * Aplica: Creator (GRASP) e SRP (SOLID) ao encapsular a estrutura do dado.
 */
public class FundingRecord {
    // Armazena os dados da linha do CSV mapeados por nome da coluna
    private final Map<String, String> data;

    // Construtor: Transforma o array de strings bruto em um mapa estruturado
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

    // Converte os dados internos de volta para um Mapa (para compatibilidade com a API original)
    public Map<String, String> toMap() {
        return new HashMap<>(data);
    }

    /**
     * Information Expert (GRASP): A propria classe sabe verificar se seus dados
     * coincidem com os filtros passados.
     * @param options Mapa de filtros (chave: nome da coluna, valor: valor esperado)
     * @return true se todos os filtros coincidirem
     */
    public boolean matches(Map<String, String> options) {
        for (String key : options.keySet()) {
            if (data.containsKey(key)) {
                // Se o valor no registro for diferente do filtro, nao ha match
                if (!data.get(key).equals(options.get(key))) {
                    return false;
                }
            }
        }
        return true;
    }
}
