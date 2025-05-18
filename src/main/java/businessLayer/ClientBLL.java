package businessLayer;

import dataAcessLayer.ClientDAO;
import model.Client;

import java.util.List;

public class ClientBLL {
    private final ClientDAO clientDAO = new ClientDAO();

    public List<Client> getAllClients() {
        return clientDAO.findAll();
    }

    public void addClient(Client client) {
        clientDAO.insert(client);
    }

    public void deleteClient(int id) {
        clientDAO.delete(id);
    }


}
