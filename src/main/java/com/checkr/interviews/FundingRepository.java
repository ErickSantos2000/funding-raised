package com.checkr.interviews;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Responsável por carregar e filtrar os dados.
 * Aplica: SRP (SOLID) e Information Expert (GRASP).
 */
public class FundingRepository {
    private final String filePath;

    public FundingRepository(String filePath) {
        this.filePath = filePath;
    }

    private List<FundingRecord> loadAll() throws IOException {
        List<FundingRecord> records = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            String[] row;
            boolean firstRow = true;
            while ((row = reader.readNext()) != null) {
                if (firstRow) {
                    firstRow = false;
                    continue; // Pula cabeçalho
                }
                records.add(new FundingRecord(row));
            }
        }
        return records;
    }

    public List<Map<String, String>> findWhere(Map<String, String> options) throws IOException {
        List<FundingRecord> allRecords = loadAll();
        List<Map<String, String>> results = new ArrayList<>();

        for (FundingRecord record : allRecords) {
            if (record.matches(options)) {
                results.add(record.toMap());
            }
        }
        return results;
    }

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
