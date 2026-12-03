package SOLID;

// 1. Зберігає лише дані звіту
class Report {
    String title;
    String content;

    public Report(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
// 2. Формує текст звіту
class ReportFormatter {
    public String format(Report report) {
        return "=== " + report.title + " ===\n" + report.content;
    }
}
// 3. Зберігає звіт у файл
class ReportSaver {
    public void saveToFile(String formattedReport) {
        System.out.println("Збереження звіту у файл:\n" + formattedReport);
    }
}
// 4. Надсилає звіт на пошту
class ReportSender {
    public void sendEmail(String formattedReport, String email) {
        System.out.println("Відправка звіту на " + email + ":\n" + formattedReport);
    }
}
// 5. Координаційний клас
class ReportManager {
    private ReportFormatter formatter = new ReportFormatter();
    private ReportSaver saver = new ReportSaver();
    private ReportSender sender = new ReportSender();

    public void processReport(Report report, String email) {
        String text = formatter.format(report);
        saver.saveToFile(text);
        sender.sendEmail(text, email);
    }
}
public class Task1_SRP {
    public static void main(String[] args) {
        Report report = new Report("Місячний звіт", "Усі завдання виконано успішно.");
        ReportManager manager = new ReportManager();
        manager.processReport(report, "boss@example.com");
    }
}