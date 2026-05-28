package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ConverteData
{
    public static LocalDate converterData(String data)
    {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter output = DateTimeFormatter.ISO_LOCAL_DATE;

        LocalDate dataFormatada = LocalDate.parse(data, formatter);

        return LocalDate.parse(dataFormatada.format(output));
    }
}
