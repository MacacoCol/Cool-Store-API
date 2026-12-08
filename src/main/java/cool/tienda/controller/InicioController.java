package cool.tienda.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InicioController {

    @GetMapping({"/", "/api"})
    public Map<String, Object> inicio() {
        Map<String, Object> info = new LinkedHashMap<>();
        info.put("servicio", "Cool Studio API");
        info.put("estado", "en línea");
        info.put("version", "1.0.0");
        info.put("documentacion", "/swagger-ui/index.html");
        info.put("categorias", "/api/categorias");
        info.put("productos", "/api/productos");
        info.put("frontend", "https://cool-store-react.vercel.app");
        return info;
    }
}