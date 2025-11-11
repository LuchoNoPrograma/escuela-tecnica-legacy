package com.uap.cpeyfp.model.service.impls;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.springframework.stereotype.Service;

import com.uap.cpeyfp.model.service.interfaces.UtilidadService;

@Service
public class IUtilidadServiceImpl implements UtilidadService{

    @Override
    public String fechaTexto(LocalDate fecha) {
        // Obtener el formato de fecha deseado
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Formatear la fecha LocalDate a String
        String fechaActualStr = fecha.format(formatoFecha);

        // Obtener los componentes de la fecha
        int dia = fecha.getDayOfMonth();
        int mes = fecha.getMonthValue();
        int año = fecha.getYear();

        // Convertir el mes a texto
        String mesTexto = "";
        switch (mes) {
            case 1:
                mesTexto = "Enero";
                break;
            case 2:
                mesTexto = "Febrero";
                break;
            case 3:
                mesTexto = "Marzo";
                break;
            case 4:
                mesTexto = "Abril";
                break;
            case 5:
                mesTexto = "Mayo";
                break;
            case 6:
                mesTexto = "Junio";
                break;
            case 7:
                mesTexto = "Julio";
                break;
            case 8:
                mesTexto = "Agosto";
                break;
            case 9:
                mesTexto = "Septiembre";
                break;
            case 10:
                mesTexto = "Octubre";
                break;
            case 11:
                mesTexto = "Noviembre";
                break;
            case 12:
                mesTexto = "Diciembre";
                break;
        }

        // Construir el texto de la fecha
        String fechaActualText = dia + " de " + mesTexto + " de " + año;

        System.out.println("Fecha actual: " + fechaActualStr);
        return fechaActualText;
    }

    @Override
    public String fechaTexto(Date fecha) {
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
    
        String fechaActualStr = formatoFecha.format(fecha);
    
        String[] separarte = fechaActualStr.split("/");
    
        String fechaActualText = "";
    
        switch (Integer.parseInt(separarte[1])) {
          case 1:
            fechaActualText = fechaActualText + "Enero de ";
            break;
          case 2:
            fechaActualText = fechaActualText + "Febrero de ";
            break;
          case 3:
            fechaActualText = fechaActualText + "Marzo de ";
            break;
          case 4:
            fechaActualText = fechaActualText + "Abril de ";
            break;
          case 5:
            fechaActualText = fechaActualText + "Mayo de ";
            break;
          case 6:
            fechaActualText = fechaActualText + "Junio de ";
            break;
          case 7:
            fechaActualText = fechaActualText + "Julio de ";
            break;
          case 8:
            fechaActualText = fechaActualText + "Agosto de ";
            break;
          case 9:
            fechaActualText = fechaActualText + "Septiembre de ";
            break;
          case 10:
            fechaActualText = fechaActualText + "Octubre de ";
            break;
          case 11:
            fechaActualText = fechaActualText + "Noviembre de ";
            break;
          case 12:
            fechaActualText = fechaActualText + "Diciembre de ";
            break;
    
          default:
            break;
        }
        System.out.println("Fecha actual: " + fechaActualStr);
        return fechaActualText = separarte[0] + " de " + fechaActualText + separarte[2];
    }

    @Override
    public String fechaActualTexto() {
        Date fechaActual = new Date();

        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

        String fechaActualStr = formatoFecha.format(fechaActual);

        String[] separarte = fechaActualStr.split("/");

        String fechaActualText = "";

        switch (Integer.parseInt(separarte[1])) {
            case 1:
                fechaActualText = fechaActualText + "Enero de ";
                break;
            case 2:
                fechaActualText = fechaActualText + "Febrero de ";
                break;
            case 3:
                fechaActualText = fechaActualText + "Marzo de ";
                break;
            case 4:
                fechaActualText = fechaActualText + "Abril de ";
                break;
            case 5:
                fechaActualText = fechaActualText + "Mayo de ";
                break;
            case 6:
                fechaActualText = fechaActualText + "Junio de ";
                break;
            case 7:
                fechaActualText = fechaActualText + "Julio de ";
                break;
            case 8:
                fechaActualText = fechaActualText + "Agosto de ";
                break;
            case 9:
                fechaActualText = fechaActualText + "Septiembre de ";
                break;
            case 10:
                fechaActualText = fechaActualText + "Octubre de ";
                break;
            case 11:
                fechaActualText = fechaActualText + "Noviembre de ";
                break;
            case 12:
                fechaActualText = fechaActualText + "Diciembre de ";
                break;

            default:
                break;
        }
        System.out.println("Fecha actual: " + fechaActualStr);
        return fechaActualText = separarte[0] + " de " + fechaActualText + separarte[2];
    }
    
}
