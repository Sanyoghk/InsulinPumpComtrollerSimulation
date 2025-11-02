public interface Injectable {
    void deliverBasal(double rate);
    void deliverBolus(double dose);
}
