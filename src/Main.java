
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

    // Fixed-length record size
    private static final int RECORD_LENGTH = 10000;

    public static void main(String[] args) {

        // CLI args (Default: 100 records )
        int argsCount = 100;
        String fileName = "financial_batch.dat";

        if (args.length > 0) {
            try {
                argsCount = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("[WARN] Invalid count, Integer required (Default: 100 records)");
            }
        }
        // Success args output
        System.out.println("File name: " +  fileName);

        // Records list
        List<String> records = new ArrayList<>();
        String[] companyNames = {"1-CORP", "2-GLOBAL", "3-TECH"};
        String[] bankCodes = {"0001", "0010", "0100", "1000"};
        String[] branchCodes = {"001", "002", "003", "004", "005"};
        String[] accountNumbers = {"1001111", "2002222", "3003333", "4004444", "5005555"};
        String[] currencyCodes = {"JPY", "USD", "EUR", "GBP"};

        // Debit Credit flag (1:Debit, 2:Credit))
        String[] debitCreditFlags = {"1", "2"};
        long[] amounts = {10L, 100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L};

        // Date and Time
        DateTimeFormatter transactionDate = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeStamp = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

        // Address names
        int tokyoIndex = 0;
        int osakaIndex = 0;

        for (int i = 1; i <= argsCount; i++) {
            int type = ((i - 1) % 3) + 1;
            String company = companyNames[(i - 1) % companyNames.length];

            String pref;
            int localIndex;
            // Alternate Tokyo and Osaka by row
            if (i % 2 != 0) { // Odd = Tokyo
                pref = "Tokyo";
                tokyoIndex++;
                localIndex = tokyoIndex;
            } else { // Even = Osaka (Remainder)
                pref = "Osaka";
                osakaIndex++;
                localIndex = osakaIndex;
            }

            String dataId = String.format("%03d", i);
            String dataType = String.format("%02d", type);
            String companyField = String.format("%-8s", company);
            String address = String.format("%-9s", String.format("%s-%03d", pref, localIndex));
            String postcode = String.format("%-8s", String.format("000-%04d", i));
            String phone = String.format("%-13s", String.format("+8101%04d%04d", 1, i));
            String bankCode = bankCodes[(i - 1) % bankCodes.length];
            String branchCode = branchCodes[(i - 1) % branchCodes.length];
            String accountNumber = accountNumbers[(i - 1) % accountNumbers.length];
            String currencyCode = String.format("%-3s", currencyCodes[(i - 1) % currencyCodes.length]);
            String debitCreditFlag = debitCreditFlags[(i - 1) % debitCreditFlags.length];
            String amount = String.format("%012d", amounts[(i - 1) % amounts.length]);
            String tranDate = LocalDate.now().format(transactionDate);
            String time = LocalDateTime.now().format(timeStamp);
            String transactionStatus = "0";

            String totalRecords = dataId
                    + dataType
                    + companyField
                    + address
                    + postcode
                    + phone
                    + bankCode
                    + branchCode
                    + accountNumber
                    + currencyCode
                    + debitCreditFlag
                    + amount
                    + tranDate
                    + time
                    + transactionStatus;

            records.add(totalRecords);
        }

        new Main().datFile(records, fileName);
        System.out.println("Fixed-length generation completed!");
        System.out.println("[INFO] Total file size: " + new File(fileName).length() + " bytes");
    }

    private String datHeader() {
        StringBuilder sb = new StringBuilder(RECORD_LENGTH);
        sb.append("Header");
        appendPadding(sb, " 20270101");
        return sb.toString();
    }

    // Core logic method
    public void datFile(List<String> records, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            writer.write(datHeader());
            writer.newLine();

            StringBuilder sb = new StringBuilder(RECORD_LENGTH);
            for (String record : records) {
                sb.setLength(0);
                appendPadding(sb, record);
                writer.write(sb.toString());
                writer.newLine();
            }

            writer.write(datFooter(records.size()));
            writer.newLine();
        } catch (IOException e) {
            System.err.println("[ERROR] Failed to write file: " + e.getMessage());
        }
    }

    // Write padding method
    private void appendPadding(StringBuilder sb, String value) {
        sb.append(value);
        while (sb.length() < RECORD_LENGTH) {
            sb.append(' ');
        }
    }

    private String datFooter(int totalCount) {
        StringBuilder sb = new StringBuilder(RECORD_LENGTH);
        sb.append("Footer Total Records Count");
        appendPadding(sb, " " + totalCount);
        return sb.toString();
    }
}