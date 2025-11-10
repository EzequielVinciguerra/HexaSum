package com.togaplay.hexasum.http.controller;

import com.togaplay.hexasum.application.usecase.SumOperationUseCase;
import com.togaplay.hexasum.http.dto.OperationRequestDTO;
import com.togaplay.hexasum.http.dto.OperationResponseDTO;
import com.togaplay.hexasum.http.mapper.OperationHttpMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController  //aca le digo a spring que maneja request http y que devuelvo datos, crea una instancia, lo registra com ondpoint http y convierte los objetos java a json
@RequestMapping("/operations")
public class OperationController {

    private final SumOperationUseCase useCase;

    public OperationController(SumOperationUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/sum")  //agrupa clases similares
    @ResponseStatus(HttpStatus.CREATED) //le dice a spring que codigo devolver, aca es 201 diciendo que algo fue creado usado en POST
    public OperationResponseDTO sum(@RequestBody OperationRequestDTO body) {  //el @requestbody que contiene un json (u otro formato)
        var domain = OperationHttpMapper.toDomain(body);
        var done = useCase.execute(domain);
        return OperationHttpMapper.toResponse(done);
    }
}
