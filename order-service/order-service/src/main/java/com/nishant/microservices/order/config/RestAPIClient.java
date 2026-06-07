package com.nishant.microservices.order.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.nishant.microservices.order.client.InventoryClient;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.client.RestClient;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;

@Configuration
public class RestAPIClient {
    
    @Value("${inventory.url}")
    private String inventoryServiceUrl;

   @Bean
    public InventoryClient inventoryClient() {
        RestClient restClient = RestClient.builder()
                                .baseUrl(inventoryServiceUrl)
                                .requestFactory(getClientRequestFactory())
                                .build();

    // Use .create() instead of 'new'
        var adapter = RestClientAdapter.create(restClient);
    
    // Use .builderFor() instead of the older builder constructor
        var factory = HttpServiceProxyFactory.builderFor(adapter).build();
    
        return factory.createClient(InventoryClient.class);
    }
    
    private ClientHttpRequestFactory getClientRequestFactory() {
        var factory = new HttpComponentsClientHttpRequestFactory();
        factory.setConnectTimeout(3000); // 3 seconds
        factory.setReadTimeout(3000); // 3 seconds
        return factory;
    }
}