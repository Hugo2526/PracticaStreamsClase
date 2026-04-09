package APP;

import Services.Registro;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static List<Registro> registros = new ArrayList<>();

    static void main() {

        double humedad, temperatura;


        for (int i = 0; i <= 100; i++){
            LocalDateTime fecha = LocalDateTime.now().minusSeconds(1);
            humedad = (Math.random() * 100);
            temperatura = (Math.random() * 50);
            registros.add(new Registro(fecha, temperatura, humedad));
        }

        /* Filtrar los registros de temperatura que sean mayores a 25 grados,
        la humedad sea menor a 70 y la fecha sea anterior a
        la fecha actual, y mostrarlos. */

        registros.stream()
                .filter(r -> r.getTemperatura() > 25)
                .filter(r -> r.getHumedad() < 70)
                .filter(r -> r.getFechaHora().isBefore(LocalDateTime.now()))
                .forEach(IO::println);


        /* 2. Encontrar el registro con la temperatura más alta y
        mostrar el registro completo. */

        IO.println("----------------------------");
        registros.stream()
                .max(Comparator.comparing(Registro::getTemperatura))
                .ifPresent(IO::println);


        /* 3. Obtener una lista con las fechas/horas de todas las tomas de datos */
        IO.println("----------------------------");
        List<LocalDateTime> fechaHora = registros.stream()
                .map(Registro::getFechaHora)
                .toList();


        /* 4. Incrementar en 5 unidades la humedad de todos los registros y
        mostrar las temperaturas, humedades y fechas/horas actualizadas. */

        IO.println("---------------------------------");
        List<Registro> otraLista = registros.stream()
                .map( r -> {
                    r.setHumedad(r.getHumedad() + 5);
                    return r;
                })
                .toList();



        /* 5. Encontrar el registro con la temperatura más baja que tenga
        una humedad mayor a 80 y mostrar la temperatura, humedad y fecha. */
        IO.println("----------------------------------");
        registros.stream()
                .filter(r -> r.getHumedad() > 80)
                .min(Comparator.comparing(Registro::getTemperatura))
                .ifPresent(IO::println);


        /* 6. Verificar si algún registro tiene una temperatura mayor a 30 grados,
         humedad mayor a 90 y la fecha es de hoy. Mostrar un mensaje indicando
         si hay algún registro que cumple esta condición o no. */
        IO.println("----------------------------------");
        Optional<Registro> encontrado = registros.stream()
                .filter(r -> r.getTemperatura() > 30)
                .filter(r -> r.getHumedad() > 90)
                .filter(r -> r.getFechaHora().isEqual(LocalDateTime.now()))
                .findAny();
        encontrado.ifPresent(IO::println);
        if(encontrado.isEmpty()) IO.println("No hay");


        /* 7. Muestra 10 registros saltándote los 5 primeros. */
        IO.println("-----------------------------------");
        registros.stream()
                .skip(5)
                .limit(10)
                .forEach(IO::println);


        /* 8. Muestra los registros ordenados por fecha (sorted(Comparator)) */
        IO.println("-------------------------------------");
        registros.stream()
                .sorted(Comparator.comparing(Registro::getFechaHora))
                .forEach(IO::println);


        /* 9. Cuenta los registros que tengan temperatura mayor a 35 grados (count()). */
        IO.println("-------------------------------------------");
        long contador = registros.stream()
                .filter(r -> r.getTemperatura() > 35)
                .count();


        /* 10. Calcular la temperatura promedio de todos los registros
        (transformarlo en Stream<Double> y llamar a average()). */
        IO.println("-------------------------------------------");
        registros.stream()
                .mapToDouble(Registro::getTemperatura)
                .average()
                .ifPresent(IO::println);



    }
}
