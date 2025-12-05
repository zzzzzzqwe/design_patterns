import java.util.ArrayList;
import java.util.List;

class Database {
    private final List<Client> clients = new ArrayList<>();

    public void add (Client client) {
        clients.add(client);
    }

    public void remove(int id) {
        for (int i = 0; i < clients.size(); i++) {
            Client c = clients.get(i);
            if (c.getId() == id) {
                clients.remove(i);
                break;
            }
        }

    }

    public void findById(int id) {
        int temp = 0;
        for (int i = 0; i < clients.size(); i++) {
            Client c = clients.get(i);
            if (c.getId() == id) {
                System.out.println(c);
                temp++;
            }
        }
        if (temp == 0) {
            System.out.println("Client with passed id was not found in database");
        }
    }

    @Override
    public String toString() {
        return "Database{" +
                "clients=" + clients +
                '}';
    }
}