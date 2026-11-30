package ro.webdata.normalization.heideltime;

import de.unihd.dbs.heideltime.standalone.components.ResultFormatter;
import de.unihd.dbs.uima.types.heideltime.Timex3;
import org.apache.uima.cas.FSIterator;
import org.apache.uima.jcas.JCas;

public class Timex3CsvFormatter implements ResultFormatter {
    @Override
    public String format(JCas jcas) throws Exception {
        StringBuilder csv = new StringBuilder();
        FSIterator<?> iterator =
                jcas.getAnnotationIndex(Timex3.type).iterator();

        while (iterator.hasNext()) {
            Timex3 timex = (Timex3) iterator.next();

            String sentence = jcas.getDocumentText();
            String expression = sentence.substring(timex.getBegin(), timex.getEnd());

            // input value|type|prepared value|tid
            csv.append(sentence).append('|')
                    .append(escape(timex.getTimexType())).append('|')
                    .append(expression).append("|")
                    .append(escape(timex.getTimexValue()))
                    .append('\n');
        }

        return csv.toString();
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }

        // Quote fields containing the separator, quotes, or newlines.
        if (value.contains("|") || value.contains("\"")
                || value.contains("\n") || value.contains("\r")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }

        return value;
    }
}
