package org.example;

import io.javalin.Javalin;
import java.util.*;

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
        Client client4 = new Client(3, "SAME", "Snow", Cards.GOLD, 5000.2f);
        Client client5 = new Client(4, "SAME", "Petrov", Cards.DIAMOND, 5000.7f);
        db.add(client1);
        db.add(client2);
        db.add(client3);
        db.add(client4);
        db.add(client5);
        System.out.println(db);

        Javalin app = Javalin.create().start(8080);

        // http://localhost:8080/clients/
        app.get("/clients", ctx -> {
            String maskParam = ctx.queryParam("mask");
            List<String> mask = maskParam != null
                    ? Arrays.stream(maskParam.split(",")).map(String::trim).toList()
                    : Collections.emptyList();

            List<Map<String, Object>> response = new ArrayList<>();
            for (Client c : db.getAll()) {
                response.add(ClientMapper.toJson(c, mask));
            }

            ctx.json(response);
        });

        app.get("/clients/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Client client = db.find(id);

            if (client == null) {
                ctx.status(404).result("Client not found");
                return;
            }


            // http://localhost:8080/clients/1/?mask=FirstName,BalanceInEuro
            String maskParam = ctx.queryParam("mask");
            List<String> mask = maskParam != null
                    ? Arrays.stream(maskParam.split(",")).map(String::trim).toList()
                    : Collections.emptyList();

            Map<String, Object> json = ClientMapper.toJson(client, mask);
            ctx.json(json);
        });

        app.post("/clients/{id}/mask", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Client client = db.find(id);

            if (client == null) {
                ctx.status(404).result("Client not found");
                return;
            }

            ClientFieldMask mask = ctx.bodyAsClass(ClientFieldMask.class);

            Map<String, Object> json = ClientMapper.toJson(client, mask);
            ctx.json(json);
        });
    }
}

