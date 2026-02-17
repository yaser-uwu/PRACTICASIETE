package com.example.practicevii.soap.endpoint;

import com.example.practicevii.soap.request.CalcularImpuestoRequest;
import com.example.practicevii.soap.response.CalcularImpuestoResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class ImpuestoEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/practicevii/soap";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CalcularImpuestoRequest")
    @ResponsePayload
    public CalcularImpuestoResponse calcular(@RequestPayload CalcularImpuestoRequest request) {

        System.out.println("ENTRÓ AL ENDPOINT SOAP");

        CalcularImpuestoResponse response = new CalcularImpuestoResponse();

        double impuesto = request.getMonto() * (request.getPorcentaje() / 100);
        double total = request.getMonto() + impuesto;

        response.setImpuesto(impuesto);
        response.setTotal(total);

        return response;
    }
}