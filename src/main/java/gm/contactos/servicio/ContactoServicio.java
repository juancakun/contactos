package gm.contactos.servicio;

import gm.contactos.modelo.Contacto;
import gm.contactos.repositorio.ContactoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoServicio implements IContactoServicio {

    @Autowired
    private ContactoRepositorio empleadoRepositorio;

    @Override
    public List<Contacto> listarContactos() {
        return empleadoRepositorio.findAll();
    }

    @Override
    public Contacto buscarContactoPorId(Integer id) {
        return empleadoRepositorio.findById(id).orElse(null);
    }

    @Override
    public void guardarContacto(Contacto contacto) {
        empleadoRepositorio.save(contacto);
    }

    @Override
    public void eliminarContacto(Contacto contacto) {
        empleadoRepositorio.delete(contacto);
    }
}
