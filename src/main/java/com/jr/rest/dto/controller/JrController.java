package com.jr.rest.dto.controller;

import com.jr.rest.dto.RequestDto;
import com.jr.rest.dto.ResponseDto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/jr")
public class JrController {

    @GetMapping(value = "/get")
    public ResponseDto getDAtos(){
        ResponseDto dto = new ResponseDto();
        dto.setCode(200);
        dto.setMensaje("Mensaje GEt from SIjhez");
        return dto;
    }

    @PostMapping(value = "/post")
    public ResponseDto postDatos(@RequestBody RequestDto request) {
        ResponseDto dto = new ResponseDto();
        dto.setCode(200);
        dto.setMensaje("Mensaje POST from SIjhez" + request.getMensaje());
        return dto;
    }

    @PutMapping(value = "/put")
    public ResponseDto putDatos(@RequestBody RequestDto request) {
        ResponseDto dto = new ResponseDto();
        dto.setCode(200);
        dto.setMensaje("Mensaje PUT from SIjhez" + request.getMensaje());
        return dto;
    }

    @DeleteMapping(value = "/delete/{id}")
    public ResponseDto deleteDatos(@PathVariable("id") int id) {
        ResponseDto dto = new ResponseDto();
        dto.setCode(200);
        dto.setMensaje("Mensaje DELETE from SIjhez" + id );
        return dto;
    }
}
