package com.betacom.jpa.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.betacom.jpa.dto.inputs.AbbonamentoReq;
import com.betacom.jpa.response.Resp;
import com.betacom.jpa.services.interfaces.IAbbonamentoServices;
import com.betacom.jpa.services.interfaces.IMessagioServices;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("rest/abbonamento")
public class AbbonamentoController {

    private final IAbbonamentoServices abbS;
    private final IMessagioServices msgS;

    @PostMapping("/create")
    public ResponseEntity<Resp> create(@RequestBody AbbonamentoReq req) {
        Resp r = new Resp();
        HttpStatus status = HttpStatus.OK;

        try {
            abbS.create(req);
            r.setMsg(msgS.get("rest_created"));
        } catch (Exception e) {
            r.setMsg(e.getMessage());
            status = HttpStatus.BAD_REQUEST;
        }

        return ResponseEntity.status(status).body(r);
    }

    @PutMapping("/update")
    public ResponseEntity<Resp> update(@RequestBody AbbonamentoReq req) {
        Resp r = new Resp();
        HttpStatus status = HttpStatus.OK;

        try {
            abbS.update(req);
            r.setMsg(msgS.get("rest_updated"));
        } catch (Exception e) {
            r.setMsg(e.getMessage());
            status = HttpStatus.BAD_REQUEST;
        }

        return ResponseEntity.status(status).body(r);
    }

    @GetMapping("/list")
    public ResponseEntity<Object> findAll() {
        HttpStatus status = HttpStatus.OK;
        Object r;

        try {
            r = abbS.findAll();
        } catch (Exception e) {
            r = e.getMessage();
            status = HttpStatus.BAD_REQUEST;
        }

        return ResponseEntity.status(status).body(r);
    }
    
	@GetMapping("/findById")
	public ResponseEntity<Object> findById (@RequestParam (required = true)  Integer id){
		Object r = new Object();
		HttpStatus status = HttpStatus.OK;
		try {
			r= abbS.findById(id);
		} catch (Exception e) {
			r=e.getMessage();
			status = HttpStatus.BAD_REQUEST;
		}
		return ResponseEntity.status(status).body(r);
		
	}
}