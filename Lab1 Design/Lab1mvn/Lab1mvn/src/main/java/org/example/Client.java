package org.example;

// domain model
class Client {
    private int id;
    private String FirstName;
    private String LastName;
    private Cards CardType = Cards.DEFAULT;
    private float BalanceInEuro;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cards getCardType() {
        return CardType;
    }

    public void setCardType(Cards cardType) {
        CardType = cardType;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }


    public float getBalanceInEuro() {
        return BalanceInEuro;
    }

    public void setBalanceInEuro(float balanceInEuro) {
        BalanceInEuro = balanceInEuro;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", FirstName='" + FirstName + '\'' +
                ", LastName='" + LastName + '\'' +
                ", CardType=" + CardType +
                ", BalanceInEuro=" + BalanceInEuro +
                '}';
    }

    public Client(int id, String firstName, String lastName, Cards cardType, float balanceInEuro) {
        this.id = id;
        FirstName = firstName;
        LastName = lastName;
        CardType = cardType;
        BalanceInEuro = balanceInEuro;
    }


}