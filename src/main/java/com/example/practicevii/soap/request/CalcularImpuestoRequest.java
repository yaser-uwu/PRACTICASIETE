package com.example.practicevii.soap.request;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.*;

@XmlRootElement(
        name = "CalcularImpuestoRequest",
        namespace = "http://example.com/practicevii/soap"
)
@XmlAccessorType(XmlAccessType.FIELD)
public class CalcularImpuestoRequest {

    @XmlElement(namespace = "http://example.com/practicevii/soap", required = true)
    private double monto;

    @XmlElement(namespace = "http://example.com/practicevii/soap", required = true)
    private double porcentaje;

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public double getPorcentaje() { return porcentaje; }
    public void setPorcentaje(double porcentaje) { this.porcentaje = porcentaje; }
}