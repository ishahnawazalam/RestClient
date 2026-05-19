package com.example.ecom_order_service.services;

import com.example.ecom_order_service.dto.Inventory;
import com.example.ecom_order_service.exceptions.MyCustomRuntimeException;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OrderService {

    private final RestClient restClient;

    public OrderService(RestClient restClient) {
        this.restClient = restClient;
    }

    public String placeOrder(Long productId){

        // Calling inventory service to check stock

//      1. REST CLIENT GET METHOD IMPLEMENTATION

        // REST CLIENT (.body())
//        String response1 = restClient.get()
//                .uri("http://localhost:8081/inventory/{productId}",productId)
//                .retrieve()
//                .body(String.class);
//        return "IN STOCK".equals(response1) ? "Order Placed Successfully" : "Product Out of Stock";

        // REST CLIENT (.toEntity())
//         ResponseEntity<String> entity = restClient.get()
//                .uri("http://localhost:8081/inventory/{productId}",productId)
//                .retrieve()
//                .toEntity(String.class);
//        System.out.println(entity.getStatusCode());
//        return "IN STOCK".equals(entity.getBody()) ? "Order Placed Successfully" : "Product Out of Stock";

//      2. REST CLIENT POST METHOD IMPLEMENTATION(Isme Get method ka dusra variation hai means ResponseEntity ka type wagaira change kar diye to phle wo implement hoga then update krega using post )

//        ResponseEntity<Inventory> entity = restClient.get()
//                .uri("http://localhost:8081/inventory/{productId}",productId)
//                .retrieve()
//                .toEntity(Inventory.class);

        // OnStatus Method example (Own exceptions throw)
        ResponseEntity<Inventory> entity = restClient.get()
                .uri("http://localhost:8081/inventory/{productId}",productId)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, ((request, response) -> {
                            throw new MyCustomRuntimeException(response.getStatusCode(),response.getHeaders());
                        })
                        )
                .toEntity(Inventory.class);

/*
     // Exchange Example For Demo
     Object exchange = restClient.get()
                .uri("http://localhost:8081/inventory/{productId}", productId)
                .exchange(((clientRequest, clientResponse) ->
                {
                    if (clientResponse.getStatusCode().is4xxClientError()) {
                        throw new MyCustomRuntimeException(clientResponse.getStatusCode(), clientResponse.getHeaders());
                    } else {
                        return clientResponse.getBody();
                    }
                }));
*/

      // Update kar rhe inventory ko after order placed
        updateInventory(entity.getBody());
        return entity.getBody() != null && entity.getBody().getQuantity() > 0 ? "Order Placed Successfully" : "Product Out of Stock" ;
    }

    // Yha par proper implement kar rhe POST ka, Basically Put hona chahiye inventory ka
    private void updateInventory(Inventory inventory) {
        // First reducing the quantity
        inventory.setQuantity(inventory.getQuantity() - 1);
        restClient.put()
                .uri("http://localhost:8081/inventory")
                .body(inventory)
                .retrieve()
                .toBodilessEntity();

    }
}



/*
=> RestClient Notes
- It is a synchronous HTTP clien that provides a fluent API to perform requests. it serves as an abstraction over HTTP libraries, and handles conversion of HTTP request and response content to and from higher level Java Objects.
- A fluent API is a way of writing code where methods are chained together to form a readable flow -- almost like a sentence.
- Fluent APIS are not about writing less code -- they are about writing more readable and structured code.
- It's an interface and provide multiple method.
- In order to create a RestClient, there is a method called create() which return "DefaultRestClientBuilder().build()". This shortcut method is provided by RestClient.
- It also exposes builder for setting custom Client Request Factories and many more things visit docs of RestClient.
- .body() mei whi jayega jo return kar rhe hai.
- You must catch response of retrieve(execute) by using .body(). And if u don't want to catch it then use .toBodilessEntity()
- Instead of .body(), you can use of toEntity() for Response Entity ke liye.
- If u want to throw any custom exception, u can use onStatus method.
- Retrieve method internally call exchange method but u can call it directly too.
- For more advanced scenario, the RestClient gives access to the underlying HTTP request and response through exchange() method
- Using exchange , clientResponse.getBody() return Object. So this Object is need to converted into entity which is our inventory entity.
- We should use exchange when we want full control on our request and response and want to perform various operation on request and response.
 */
