package org.example;

import java.util.*;

public class ClientMapper {

    public static Map<String, Object> toJson(Client client, List<String> mask) {
        Map<String, Object> result = new LinkedHashMap<>();

        if (mask.isEmpty()) {
            result.put("id", client.getId());
            result.put("firstName", client.getFirstName());
            result.put("lastName", client.getLastName());
            result.put("cardType", client.getCardType());
            result.put("balanceInEuro", client.getBalanceInEuro());
            return result;
        }

        for (String field : mask) {
            switch (field.toLowerCase()) {
                case "id" -> result.put("id", client.getId());
                case "firstname" -> result.put("firstName", client.getFirstName());
                case "lastname" -> result.put("lastName", client.getLastName());
                case "cardtype" -> result.put("cardType", client.getCardType());
                case "balanceineuro" -> result.put("balanceInEuro", client.getBalanceInEuro());
            }
        }
        return result;
    }

    public static Map<String, Object> toJson(Client client, ClientFieldMask mask) {
        Map<String, Object> result = new LinkedHashMap<>();

        if (mask == null) {
            result.put("id", client.getId());
            result.put("firstName", client.getFirstName());
            result.put("lastName", client.getLastName());
            result.put("cardType", client.getCardType());
            result.put("balanceInEuro", client.getBalanceInEuro());
            return result;
        }

        if (mask.Id) result.put("id", client.getId());
        if (mask.FirstName) result.put("firstName", client.getFirstName());
        if (mask.LastName) result.put("lastName", client.getLastName());
        if (mask.CardType) result.put("cardType", client.getCardType());
        if (mask.BalanceInEuro) result.put("balanceInEuro", client.getBalanceInEuro());

        return result;
    }

}
