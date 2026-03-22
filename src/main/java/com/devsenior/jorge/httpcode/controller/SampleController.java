package com.devsenior.jorge.httpcode.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.jorge.httpcode.model.House;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/sample")
public class SampleController {

    List<String> list = new ArrayList<>(List.of("Hola","Mundo"));


    @GetMapping()
    public ResponseEntity<List<String>> getAll() {
        //return ResponseEntity.ok();
        if(list.isEmpty()){
           // return ResponseEntity.noContent().build();
           //return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
           return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return ResponseEntity.ok(list);
        
    }

    @GetMapping("/{index}")
    public ResponseEntity<String> getById(@PathVariable String index){
       try {
        var indexInList = Integer.parseInt(index);
        var element = list.get(indexInList);
        return ResponseEntity.ok(element); 

       }catch(IndexOutOfBoundsException e){
            return ResponseEntity.noContent().build();
       }catch(NumberFormatException e){
            return ResponseEntity.badRequest().body("El indice no peude ser convertido a numero entero");
       }
    }

    @PostMapping
    public ResponseEntity<Integer> create(@RequestBody String entity){

        var h1 = House.builder()
                .adrres("Cra 1 # 2.3")
                .build();

        var h2 = House.builder()
                .numWindows(4)
                .color("Azul")
                .haveGarage(true)
                .build();

        var index = list.size();
        list.add(entity);

        return ResponseEntity.created(URI.create("api/expmple/"+index)).body(index);
    }       
}
