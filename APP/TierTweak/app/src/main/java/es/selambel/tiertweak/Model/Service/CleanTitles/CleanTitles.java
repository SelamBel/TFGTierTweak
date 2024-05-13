package es.selambel.tiertweak.Model.Service.CleanTitles;

public class CleanTitles{
    public static String cleanString(String string) {
        if (string == null) {
            return "";
        }
        return string.replace("_", " ").trim();
    }

    public static String formatString(String string) {
        if (string == null) {
            return "";
        }
        return string.replace(" ", "_").trim();
    }
}
