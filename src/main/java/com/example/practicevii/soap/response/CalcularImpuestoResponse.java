package com.example.practicevii.soap.response;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.*;

@XmlRootElement(
        name = "CalcularImpuestoResponse",
        namespace = "http://example.com/practicevii/soap"
)
@XmlAccessorType(XmlAccessType.FIELD)
public class CalcularImpuestoResponse {

    @XmlElement(namespace = "http://example.com/practicevii/soap", required = true)
    private double impuesto;

    @XmlElement(namespace = "http://example.com/practicevii/soap", required = true)
    private double total;

    public double getImpuesto() { return impuesto; }
    public void setImpuesto(double impuesto) { this.impuesto = impuesto; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}