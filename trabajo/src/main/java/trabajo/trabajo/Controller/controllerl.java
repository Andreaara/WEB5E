package trabajo.trabajo.Controller;


import trabajo.trabajo.Clase.Objeto;
import trabajo.trabajo.dto.RespuestaRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import trabajo.trabajo.service.Objetos;

@RestController
@RequestMapping("/objetos")
public class controllerl {

    private final Objetos objetoService;

    public controllerl(Objetos objetoService) {
        this.objetoService = objetoService;
    }

    @GetMapping
    public ResponseEntity<RespuestaRequest> ListarObjetos() {
        Object lista = objetoService.ListarObjetos();
        return new ResponseEntity<>(
                new RespuestaRequest("Lista de Objetos", lista),
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaRequest> BuscarObjeto(@PathVariable int id) {
        Objeto objeto = objetoService.buscarObjeto(id);
        if (objeto == null) {
            return new ResponseEntity<>(
                    new RespuestaRequest( "Objeto no encontrado", null),
                    HttpStatus.NOT_FOUND
            );
        }
        return new ResponseEntity<>(new RespuestaRequest("Usuario encontrado.", objeto), HttpStatus.OK);
    }

}
