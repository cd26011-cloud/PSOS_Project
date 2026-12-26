package psos_project;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

// keeps the four ArrayLists in a file, so data is still there after closing
public class DataStore {

    private static final String FILE_NAME = "psos_data.dat";

    public static void save() throws IOException {
        // try-with-resources closes the file automatically
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            // one array, one write: links between objects are kept
            out.writeObject(new Object[]{User.userList, Order.getOrderList(),
                Payment.getPaymentList(), PrintService.getServiceList()});
        }
    }

    @SuppressWarnings("unchecked")   // we know what we saved
    public static void load() throws IOException, ClassNotFoundException {
        if (!new File(FILE_NAME).exists()) {
            return;   // first run, keep the default data
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Object[] data = (Object[]) in.readObject();
            replace(User.userList, (ArrayList<User>) data[0]);
            replace(Order.getOrderList(), (ArrayList<Order>) data[1]);
            replace(Payment.getPaymentList(), (ArrayList<Payment>) data[2]);
            replace(PrintService.getServiceList(), (ArrayList<PrintService>) data[3]);
        }
    }

    private static <T> void replace(ArrayList<T> target, ArrayList<T> saved) {
        target.clear();
        target.addAll(saved);
    }
}
