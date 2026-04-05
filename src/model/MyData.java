package model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"codigoPais", "codigoPostal", "ciudad", "comunidadAutonoma", "codigoComunidad", "provincia", "codigoProvincia", "municipio", "codigoMunicipio", "latitud", "longitud", "zonaHoraria", })
public class MyData {
    public MyData() {}
    public String codigoPais;
    public String codigoPostal;
    public String ciudad;
    public String comunidadAutonoma;
    public String codigoComunidad;
    public String provincia;
    public String codigoProvincia;
    public String municipio;
    public String codigoMunicipio;
    public String latitud;
    public String longitud;
    public String zonaHoraria;

    public MyData(String[] cols) {
        String[] fullCols = new String[12];
        if(cols.length != 12) {
            System.out.println("⚠️ Wrong column count: " + cols.length + " -> " + String.join("|", cols));
            for(int i = 0; i < 12; i++) {
                fullCols[i] = "N/A";
            }
        } else {
            for(int i = 0; i < 12; i++) {
                fullCols[i] = cols[i];
            }
        }

        this.codigoPais = fullCols[0];
        this.codigoPostal = fullCols[1];
        this.ciudad = fullCols[2];
        this.comunidadAutonoma = fullCols[3];
        this.codigoComunidad = fullCols[4];
        this.provincia = fullCols[5];
        this.codigoProvincia = fullCols[6];
        this.municipio = fullCols[7];
        this.codigoMunicipio = fullCols[8];
        this.latitud = fullCols[9];
        this.longitud = fullCols[10];
        this.zonaHoraria = fullCols[11];
    }
}

