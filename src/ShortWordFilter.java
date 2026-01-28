public class ShortWordFilter implements Filter<String> {
    public boolean accept(String str) {
        return str.length() < 5;
    }
}