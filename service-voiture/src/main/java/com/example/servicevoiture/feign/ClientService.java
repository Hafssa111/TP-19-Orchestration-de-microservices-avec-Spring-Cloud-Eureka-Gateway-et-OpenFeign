package com.example.servicevoiture.feign;

import com.example.servicevoiture.entities.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="SERVICE-CLIENT")
public interface ClientService {
    @GetMapping(path="/api/client/{id}")
    Client clientById(@PathVariable Long id);
}
