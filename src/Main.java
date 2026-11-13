
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        List<String> records = new ArrayList<>();
        String[] companyNames = {"1-CORP", "2-GLOBAL", "3-TECH"};

        for (int i = 1; i <= 100; i++) {
            int type = ((i - 1) % 3) + 1;
            String company = companyNames[(i - 1) % companyNames.length];

            //Address example (000-0001 〜 100-0100)
            String address = String.format("000-%04d", i);

            //phone number example(+810100010001)
            String phone = String.format("+8101%04d%04d", 1, i);

            String idRecord = String.format("DATA ID %03d Type%d %-8s %s %-15s Status 0" , i, type, company, address, phone);
            records.add(idRecord);
        }

        new Main().datFile(records, "sample_data.dat");
        System.out.println("堅牢な固定長ファイルの生成完了！");
        System.out.println("生成ファイルのサイズ: " + new File("sample_data.dat").length() + " bytes");
    }

    private String datHeader() {
        StringBuilder sb = new StringBuilder(10000);
        sb.append("Header");
        appendPadding(sb, " 20270101", 10000);
        return sb.toString();
    }

    public void datFile(List<String> records, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(datHeader());
            writer.newLine();

            StringBuilder sb = new StringBuilder(10000);
            for (String record : records) {
                sb.setLength(0);
                appendPadding(sb, record, 10000);
                writer.write(sb.toString());
                writer.newLine();
            }

            writer.write(datFooter(records.size()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void appendPadding(StringBuilder sb, String value, int totalLength) {
        sb.append(value);
        while (sb.length() < totalLength) {
            sb.append(' ');
        }
    }

    private String datFooter(int totalCount) {
        StringBuilder sb = new StringBuilder(10000);
        sb.append("Footer TotalRecords");
        appendPadding(sb, String.valueOf(totalCount), 10000);
        return sb.toString();
    }
}