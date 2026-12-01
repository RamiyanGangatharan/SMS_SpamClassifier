package org.example.preprocessing;

import java.util.Locale;
import java.util.regex.*;

public class DataCleaner {

    /// This is a general method to organize the cleaning of data into one segment of code
    /// @param message row of data from CSV
    /// @return pre-processed message
    public String clean(String message) {
        message = message.toLowerCase(Locale.ROOT);
        message = removePunctuation(message);
        message = normalizeWhitespace(message);
        return message;
    }

    /// Using REGEX this method removes any punctuation from a sentence and replaces it with a blank.
    /// @param message row of data from CSV
    /// @return row of data that has no punctuation
    public String removePunctuation(String message) {
        Pattern pattern = Pattern.compile("\\p{Punct}");
        return pattern.matcher(message).replaceAll("");
    }

    public String normalizeWhitespace(String message) {
        message = message.trim();
        return message;
    }
}
