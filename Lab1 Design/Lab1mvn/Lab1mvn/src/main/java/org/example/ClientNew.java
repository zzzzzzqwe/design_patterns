package org.example;

import java.util.Objects;

public class ClientNew  {
    Client client;
    ClientFieldMask mask;

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof ClientNew))
        {
            return false;
        }
        var t = (ClientNew) other;
        assert(t.mask.equals(t.mask));
        if (mask.Id) {

        }
        return true;
    }

    @Override
    public int hashCode() {
        int a = 31;
        if (mask.Id){
            a ^= client.getId();
        }
        if (mask.LastName) {
            a ^= client.getLastName().hashCode();
        }
        if (mask.FirstName){
        }
        return a;
    }
}
