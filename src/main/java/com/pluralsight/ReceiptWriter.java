package com.pluralsight;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public Path saveReceipt(Order order) throws IOException {
        Path directory = Path.of("receipts");
        Files.createDirectories(directory);

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = now.format(formatter) + ".txt";
        Path receiptPath = directory.resolve(fileName);

        String receiptText =
                "========================================\n"
                        + "               THE DELI\n"
                        + "========================================\n"
                        + "Date: " + now.format(
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                        + "\n\n"
                        + order.getDescription()
                        + "----------------------------------------\n"
                        + String.format("TOTAL: $%.2f%n", order.getTotal())
                        + "========================================\n"
                        + "Thank you for your order!\n";

        Files.writeString(
                receiptPath,
                receiptText,
                StandardOpenOption.CREATE_NEW
        );

        return receiptPath;
    }
}