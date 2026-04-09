package Services;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Registro {
    private LocalDateTime fechaHora;
    private Double temperatura;
    private Double humedad;

    public Registro(LocalDateTime fechaHora, Double temperatura, Double humedad) {
        this.fechaHora = fechaHora;
        this.temperatura = temperatura;
        this.humedad = humedad;
    }

}
