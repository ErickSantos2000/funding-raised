package com.checkr.interviews;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Responsavel por carregar e filtrar os dados da fonte (CSV).
 * Aplica: SRP (SOLID) ao isolar o acesso a dados da logica de busca.
 */
public class FundingRepository {
    private final String filePath;

    public FundingRepository(String filePath) {
        this.filePath = filePath;
    }

    // Le todas as linhas do CSV e as transforma em objetos FundingRecord
    private List<FundingRecord> loadAll() throws IOException {
        List<FundingRecord> records = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            String[] row;
            boolean firstRow = true;
            while ((row = reader.readNext()) != null) {
                if (firstRow) {
                    firstRow = false;
                    continue; // Pula a linha do cabecalho
                }
                records.add(new FundingRecord(row));
            }
        }
        return records;
    }

    // Busca todos os registros que atendem aos filtros
    public List<Map<String, String>> findWhere(Map<String, String> options) throws IOException {
        List<FundingRecord> allRecords = loadAll();
        List<Map<String, String>> results = new ArrayList<>();

        for (FundingRecord record : allRecords) {
            // Delega a verificacao para o proprio registro (Expert)
            if (record.matches(options)) {
                results.add(record.toMap());
            }
        }
        return results;
    }

    // Busca o primeiro registro que atende aos filtros ou lanca excecao
    public Map<String, String> findOne(Map<String, String> options) throws IOException, NoSuchEntryException {
        List<FundingRecord> allRecords = loadAll();

        for (FundingRecord record : allRecords) {
            if (record.matches(options)) {
                return record.toMap();
            }
        }
        throw new NoSuchEntryException();
    }
}
