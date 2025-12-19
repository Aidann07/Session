import java.util.ArrayList;
import java.util.List;
class Report {

    private String title;
    private List<String> headers = new ArrayList<>();
    private List<String> contents = new ArrayList<>();
    private String footer;
    private String format;

    public void setTitle(String title) {
        this.title = title;
    }

    public void addHeader(String header) {
        headers.add(header);
    }

    public void addContent(String content) {
        contents.add(content);
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public void generate() {
        System.out.println("Esеп qurastyrylyp jatyr...");
        System.out.println("Esеп aty: " + title);

        for (String h : headers) {
            System.out.println("Taqyryp bolimi: " + h);
        }

        for (String c : contents) {
            System.out.println("Negizgi mazmun: " + c);
        }

        System.out.println("Tomen kolontitul: " + footer);
        System.out.println("Shygaru formati: " + format);
        System.out.println("Esеп satti quraldy");
    }
}
interface ReportBuilder {

    void setTitle();
    void addHeader();
    void addContent();
    void setFooter();
    void setFormat();

    Report build();
}
class SalesReportBuilder implements ReportBuilder {

    private Report report = new Report();

    public void setTitle() {
        report.setTitle("Satu esebi");
    }

    public void addHeader() {
        report.addHeader("Kuni: 2025");
        report.addHeader("Bolim: Satys");
    }

    public void addContent() {
        report.addContent("Satu kestesi");
        report.addContent("Satu diagrammasy");
    }

    public void setFooter() {
        report.setFooter("Satu esebinin tomen boligi");
    }

    public void setFormat() {
        report.setFormat("PDF");
    }

    public Report build() {
        return report;
    }
}
class FinancialReportBuilder implements ReportBuilder {

    private Report report = new Report();

    public void setTitle() {
        report.setTitle("Qarzhylyk esep");
    }

    public void addHeader() {
        report.addHeader("Kompaniya: ABC Corp");
    }

    public void addContent() {
        report.addContent("Qarzhylyk kesteler");
        report.addContent("Paiydany esepteu");
    }

    public void setFooter() {
        report.setFooter("Qupiya aqparat");
    }

    public void setFormat() {
        report.setFormat("Excel");
    }

    public Report build() {
        return report;
    }
}
class EmployeeReportBuilder implements ReportBuilder {

    private Report report = new Report();

    public void setTitle() {
        report.setTitle("Qyzmetkerler esebi");
    }

    public void addHeader() {
        report.addHeader("HR bolimi");
    }

    public void addContent() {
        report.addContent("Qyzmetkerler kestesi");
        report.addContent("Statistika");
    }

    public void setFooter() {
        report.setFooter("Tek ishki qoldanys ushyn");
    }

    public void setFormat() {
        report.setFormat("HTML");
    }

    public Report build() {
        return report;
    }
}
class ReportDirector {
    private ReportBuilder builder;
    public ReportDirector(ReportBuilder builder) {
        this.builder = builder;
    }
    public Report constructReport() {
        builder.setTitle();
        builder.addHeader();
        builder.addContent();
        builder.setFooter();
        builder.setFormat();
        return builder.build();
    }
}
public class Main {

    public static void main(String[] args) {
        ReportBuilder salesBuilder = new SalesReportBuilder();
        ReportDirector director = new ReportDirector(salesBuilder);
        Report salesReport = director.constructReport();
        salesReport.generate();
        System.out.println("--------------------");
        ReportBuilder financialBuilder = new FinancialReportBuilder();
        director = new ReportDirector(financialBuilder);
        Report financialReport = director.constructReport();
        financialReport.generate();
        System.out.println("--------------------");
        ReportBuilder employeeBuilder = new EmployeeReportBuilder();
        director = new ReportDirector(employeeBuilder);
        Report employeeReport = director.constructReport();
        employeeReport.generate();
    }
}
