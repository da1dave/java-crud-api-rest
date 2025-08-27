package com.dave.apirest.apirest.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dave.apirest.apirest.Entities.Producto;
import com.dave.apirest.apirest.Repositories.ProductoRepository;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productorepository;

    @GetMapping
    public List<Producto> getAllProductos(){

      return productorepository.findAll();  

    }
    @GetMapping("/{id}")
    public Producto getId(@PathVariable Long id){

        return productorepository.findById(id)
        .orElseThrow(() -> new RuntimeException("NO se encontro el producto con el id: "+id));
    }


    @PostMapping
    public Producto createProducto(@RequestBody Producto producto){

        return productorepository.save(producto);

    }

    @PutMapping("/{id}")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto detailsproducto){
        
        Producto producto = productorepository.findById(id)
        .orElseThrow(() -> new RuntimeException("NO se encontro el producto con el id: "+id));

        producto.setNombre(detailsproducto.getNombre());
        producto.setPrecio(detailsproducto.getPrecio());
        
        return productorepository.save(producto);

    }

    @DeleteMapping("/{id}")
    public String deleteProducto(@PathVariable Long id){

         Producto producto = productorepository.findById(id)
        .orElseThrow(() -> new RuntimeException("NO se encontro el producto con el id: "+id));

        productorepository.delete(producto);

        return "¡PRODUCTO "+id+" BORRADO!";

    }


    
}
