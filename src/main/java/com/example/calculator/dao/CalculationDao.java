package com.example.calculator.dao;

import com.example.calculator.config.DatabaseConfig;
import com.example.calculator.model.CalculationRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class CalculationDao {
    public void save(CalculationRecord record) throws SQLException {
        String sql = """
                INSERT INTO calculation_records (first_number, second_number, operator, result)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, record.getFirstNumber());
            statement.setBigDecimal(2, record.getSecondNumber());
            statement.setString(3, record.getOperator());
            statement.setBigDecimal(4, record.getResult());
            statement.executeUpdate();
        }
    }

    public List<CalculationRecord> findRecent(int limit) throws SQLException {
        String sql = """
                SELECT id, first_number, second_number, operator, result, created_at
                FROM calculation_records
                ORDER BY created_at DESC, id DESC
                LIMIT ?
                """;
        List<CalculationRecord> records = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, limit);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    records.add(mapRecord(resultSet));
                }
            }
        }

        return records;
    }

    private CalculationRecord mapRecord(ResultSet resultSet) throws SQLException {
        CalculationRecord record = new CalculationRecord();
        record.setId(resultSet.getLong("id"));
        record.setFirstNumber(resultSet.getBigDecimal("first_number"));
        record.setSecondNumber(resultSet.getBigDecimal("second_number"));
        record.setOperator(resultSet.getString("operator"));
        record.setResult(resultSet.getBigDecimal("result"));
        Timestamp createdAt = resultSet.getTimestamp("created_at");
        if (createdAt != null) {
            record.setCreatedAt(createdAt.toLocalDateTime());
        }
        return record;
    }
}
