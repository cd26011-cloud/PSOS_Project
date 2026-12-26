package psos_project;

// interface: only method names, the class that implements it writes the body
public interface Payable {

    String recordPayment(String orderId, double amount, String method, String date);

    double getAmount();
}
