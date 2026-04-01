package q2;

// File: HtmlFormatter.java
public class HtmlFormatter implements ReportFormatter {
    @Override

    public String formatHeader(String title) {
        // TODO: Return title wrapped in <h1> tags
        public String formatHeader(String title) {
            return "<h1>" + title + "</h1>";

    }

    @Override
    public String formatBody(String content) {
        // TODO: Return content wrapped in <p> tags

            public String formatBody(String content) {
                return "<p>" + content +  "</p>";
    }

    @Override
    public String formatFooter(String footer) {
        // TODO: Return footer wrapped in <footer> tags
                public String formatFooter(String footer) {
                    return "<footer>" +  footer + "</footer>";


        return "";
    }
}
