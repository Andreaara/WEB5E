package trabajo.trabajo.service;


import trabajo.trabajo.Clase.Objeto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class Objetos {

    ArrayList<Objeto> objetos = new ArrayList<>();


     public Objetos() {
        Objeto u1 = new Objeto(1, "tele", "aa");
        Objeto u2 = new Objeto(2, "retrete", "bb");
        Objeto u3 = new Objeto(3, "taza", "cc");
        Objeto u4 = new Objeto(4, "zapato", "dd");

        objetos.add(u1);
        objetos.add(u2);
        objetos.add(u3);
        objetos.add(u4);
    }




    public ArrayList<Objeto> ListarObjetos(){
        return objetos;
    }

    public Objeto buscarObjeto (int idObjeto) {
        for (Objeto obje: objetos) {
            if (obje.getId() == idObjeto) {
                return obje;
            }
        }
        System.out.println("objeto no encontrado");
        return null;
        }

}
