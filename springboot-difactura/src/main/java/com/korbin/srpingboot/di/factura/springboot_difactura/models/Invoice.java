package com.korbin.srpingboot.di.factura.springboot_difactura.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Invoice {

    @Autowired
    private Client client;
    
    @Value("${invoice.description}")
    private String description;
    
    @Autowired
    private List<Item> items;

    public Invoice() {
        System.out.println("Creando el componente de la factura");
        /* 
            Aquí no se han inyectado los componentes, así que dará
            nulo.
        */
        System.out.println(client);
        System.out.println(description);
    }

    @PostConstruct
    public void init() {
        System.out.println("creando el componente de la factura");
        client.setName(client.getName().concat(" Pepe"));
        // esto siempre devuelve una nueva instancia, no modifica nada
        description = description.concat("del cliente: ").concat(client.getName()).concat(" ").concat(client.getLastname());
        /* 
            Aquí sí ya se han inyectado los componentes, así que no
            dará nulo.
        */
    }

    @PreDestroy
    public void destroy() {
        /* 
            esto se ejecuta justo antes de destruir el componente, el nombre puede
            ser cualquiera. 
            Por ejemplo sirve para cerrar conexiones, aunque esto ya lo hace spring.
        */
        System.out.println("Destruyendo el componente o bean invoice");
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    } 

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public int getTotal(){
        // int total = 0;
        // for (Item item : items) {
        //     total = total + item.getImporte();
        // }

        return items.stream().
        map(item -> item.getImporte())
        .reduce(0, (sum, importe) -> sum + importe);
    }

    
}
