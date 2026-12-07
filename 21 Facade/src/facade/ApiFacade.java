package facade;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Facade hiding HTTP handling, response handling and JSON parsing. */
public class ApiFacade {

    public String getAttributeValueFromJson(String urlString, String attributeName)
            throws IllegalArgumentException, IOException {
        String json = httpGet(urlString);
        Object root;
        try {
            root = new JsonParser(json).parse();
        } catch (RuntimeException e) {
            throw new IOException("Invalid JSON response: " + e.getMessage(), e);
        }
        Object[] found = find(root, attributeName);
        if (found == null) {
            throw new IllegalArgumentException("Attribute not found: " + attributeName);
        }
        return String.valueOf(found[0]);
    }

    // ---- HTTP subsystem ----
    private String httpGet(String urlString) throws IOException {
        URL url;
        try {
            url = URI.create(urlString).toURL();
        } catch (IllegalArgumentException e) {
            throw new IOException("Invalid URL: " + urlString, e);
        }
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        try {
            con.setRequestMethod("GET");
            con.setConnectTimeout(10000);
            con.setReadTimeout(10000);
            int code = con.getResponseCode();
            if (code < 200 || code >= 300) {
                throw new IOException("HTTP request failed with status " + code);
            }
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) sb.append(line);
                return sb.toString();
            }
        } finally {
            con.disconnect();
        }
    }

    // ---- Search: depth-first in document order, first match wins ----
    private Object[] find(Object node, String name) {
        if (node instanceof Map<?, ?> map) {
            if (map.containsKey(name)) return new Object[]{map.get(name)};
            for (Object v : map.values()) {
                Object[] r = find(v, name);
                if (r != null) return r;
            }
        } else if (node instanceof List<?> list) {
            for (Object v : list) {
                Object[] r = find(v, name);
                if (r != null) return r;
            }
        }
        return null;
    }

    // ---- Minimal JSON parser ----
    private static class JsonParser {
        private final String s;
        private int i = 0;

        JsonParser(String s) { this.s = s; }

        Object parse() {
            Object v = value();
            ws();
            if (i != s.length()) throw new IllegalStateException("Trailing data");
            return v;
        }

        private void ws() {
            while (i < s.length() && Character.isWhitespace(s.charAt(i))) i++;
        }

        private Object value() {
            ws();
            if (i >= s.length()) throw new IllegalStateException("Unexpected end");
            char c = s.charAt(i);
            if (c == '{') return object();
            if (c == '[') return array();
            if (c == '"') return string();
            if (s.startsWith("true", i)) { i += 4; return Boolean.TRUE; }
            if (s.startsWith("false", i)) { i += 5; return Boolean.FALSE; }
            if (s.startsWith("null", i)) { i += 4; return null; }
            int st = i;
            while (i < s.length() && "+-0123456789.eE".indexOf(s.charAt(i)) >= 0) i++;
            if (st == i) throw new IllegalStateException("Unexpected character '" + c + "'");
            return s.substring(st, i);
        }

        private Map<String, Object> object() {
            Map<String, Object> m = new LinkedHashMap<>();
            i++;
            ws();
            if (s.charAt(i) == '}') { i++; return m; }
            while (true) {
                ws();
                String k = string();
                ws();
                expect(':');
                Object v = value();
                m.putIfAbsent(k, v);
                ws();
                if (s.charAt(i) == ',') { i++; continue; }
                expect('}');
                return m;
            }
        }

        private List<Object> array() {
            List<Object> l = new ArrayList<>();
            i++;
            ws();
            if (s.charAt(i) == ']') { i++; return l; }
            while (true) {
                l.add(value());
                ws();
                if (s.charAt(i) == ',') { i++; continue; }
                expect(']');
                return l;
            }
        }

        private void expect(char c) {
            if (i >= s.length() || s.charAt(i) != c)
                throw new IllegalStateException("Expected '" + c + "' at " + i);
            i++;
        }

        private String string() {
            expect('"');
            StringBuilder sb = new StringBuilder();
            while (s.charAt(i) != '"') {
                char c = s.charAt(i++);
                if (c == '\\') {
                    char e = s.charAt(i++);
                    switch (e) {
                        case 'n' -> sb.append('\n');
                        case 't' -> sb.append('\t');
                        case 'r' -> sb.append('\r');
                        case 'b' -> sb.append('\b');
                        case 'f' -> sb.append('\f');
                        case 'u' -> { sb.append((char) Integer.parseInt(s.substring(i, i + 4), 16)); i += 4; }
                        default -> sb.append(e);
                    }
                } else sb.append(c);
            }
            i++;
            return sb.toString();
        }
    }
}
