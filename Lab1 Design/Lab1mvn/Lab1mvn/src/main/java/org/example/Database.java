package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Database {
    private List<Client> clients = new ArrayList<>();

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


    public List<Client> getAll() {
        return clients;
    }

    public Client find(int id) {
        for (Client c : clients) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
    public void merge (ClientFieldMask filterMask) {
        List<Client> result = new ArrayList<>(clients);
        List<Client> toRemove = new ArrayList<>();

        for (int i = 0; i < result.size(); i++) {
            Client base = result.get(i);
            for (int j = i + 1; j < result.size(); j++) {
                Client other = result.get(j);
                var same = isSame(base, other, filterMask);
                if (!same) {
                    continue;
                }
                base.setBalanceInEuro((base.getBalanceInEuro() + other.getBalanceInEuro()));
                toRemove.add(other);
            }
        }
        result.removeAll(toRemove);
        clients = result;
    }

    public void merge2 (ClientFieldMask filtermMask) {
        Map<Integer, Client> map = new HashMap();
        for (Client c : clients) {

        }



    }

    public void copy(Client source, ClientFieldMask filterMask, ClientFieldMask copyMask) {
        for (Client target : clients) {
            var same = isSame(source, target, filterMask);

            if (same) {
                // xxx
                continue;
            }
            if (copyMask.Id) {
                target.setId(source.getId());
            }
            if (copyMask.FirstName) {
                target.setFirstName(source.getFirstName());
            }
            if (copyMask.LastName) {
                target.setLastName(source.getLastName());
            }
            if (copyMask.CardType){
                target.setCardType(source.getCardType());
            }
            if (copyMask.BalanceInEuro){
                target.setBalanceInEuro(source.getBalanceInEuro());
            }
        }
    }

    public static boolean isSame(Client a, Client b, ClientFieldMask filterMask) {
        if (filterMask.Id && a.getId() != b.getId())
        {
            return false;
        }
        if (filterMask.FirstName && !a.getFirstName().equals(b.getFirstName()))
        {
            return false;
        }

        if (filterMask.LastName  && !a.getLastName().equals(b.getLastName()))
        {
            return false;
        }
        if (filterMask.CardType  && a.getCardType() != b.getCardType())
        {
            return false;
        }
        if (filterMask.BalanceInEuro && a.getBalanceInEuro() != b.getBalanceInEuro())
        {
            return false;
        }
        return true;
    }
}
