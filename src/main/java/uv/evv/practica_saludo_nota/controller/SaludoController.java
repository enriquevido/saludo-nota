package uv.evv.practica_saludo_nota.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {

    @GetMapping("/saludo")
    public String saludo(){
        return "Hola, soy Enrique Vidó y espero sacar 10 en la practica y en la materia ya de una vez profe porfas ahí le encargo.";
    }
}
