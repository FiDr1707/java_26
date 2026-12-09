public class NonintResultException extends Exception {
    int n;
    int d;
    NonintResultException(int i, int j) {
        n = i;
        d = j;
    }
    public String toString() {
        return "Результат " + n + " / " + d + " - не целое число";
    }
}
