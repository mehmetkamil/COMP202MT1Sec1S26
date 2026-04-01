package q2;

// File: PlainTextFormatter.java
public class PlainTextFormatter implements ReportFormatter {

    @Override
    public String formatHeader(String title) {
        return "TITLE: " + title;

    }

    @Override
    public String formatBody(String content) {
        return "BODY: " + content;



    }

    @Override
    public String formatFooter(String footer) {
        return "FOOTER: " + footer;


    }
}




