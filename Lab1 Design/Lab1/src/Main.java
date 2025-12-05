import io.javalin.Javalin;

public class Main {
    public static void printClient(Client client, ClientFieldMask mask) {
        if (mask == null) {
            System.out.println("ID: " + client.getId());
            System.out.println("First Name: " + client.getFirstName());
            System.out.println("Last Name: " + client.getLastName());
            System.out.println("Card Type: " + client.getCardType());
            System.out.println("Balance (Euro): " + client.getBalanceInEuro());
        } else {
            if (mask.Id) {
                System.out.println("ID: " + client.getId());
            }
            if (mask.FirstName) {
                System.out.println("First Name: " + client.getFirstName());
            }
            if (mask.LastName) {
                System.out.println("Last Name: " + client.getLastName());
            }
            if (mask.CardType) {
                System.out.println("Card Type: " + client.getCardType());
            }
            if (mask.BalanceInEuro) {
                System.out.println("Balance (Euro): " + client.getBalanceInEuro());
            }
        }
    }
    public static void main(String[] args) {
        // pseudo database
        Database db = new Database();
        Client client1 = new Client(0, "Harry", "Potter", Cards.DEFAULT, 120.02f);
        Client client2 = new Client(1, "John", "Snow", Cards.GOLD, 5000.2f);
        Client client3 = new Client(2, "Viktor", "Petrov", Cards.DIAMOND, 501203.7f);
        db.add(client1);
        db.add(client2);
        db.add(client3);

        Javalin app = Javalin.create(config -> {
            config.defaultContentType = "application/json";
        }).start(8080);
    }
}

