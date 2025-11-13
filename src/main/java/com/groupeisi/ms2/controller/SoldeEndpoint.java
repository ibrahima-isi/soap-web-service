package com.groupeisi.ms2.controller;

import com.groupeisi.ms2.entity.GetSoldeRequest;
import com.groupeisi.ms2.entity.SoldeResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class SoldeEndpoint {
    private static final String NAMESPACE_URI = "http://www.groupeisi.com/banque";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSoldeRequest")
    @ResponsePayload
    public SoldeResponse getSoldeRequest(@RequestPayload GetSoldeRequest getSoldeRequest){
        SoldeResponse soldeResponse = new SoldeResponse();
        // Generate fake data based on the phone number
        long tel = getSoldeRequest.getTel();
        long fakeSolde = 50000 + (tel % 100000); // Generate fake balance based on phone number

        soldeResponse.setSolde(fakeSolde);

        return soldeResponse;
    }

}
