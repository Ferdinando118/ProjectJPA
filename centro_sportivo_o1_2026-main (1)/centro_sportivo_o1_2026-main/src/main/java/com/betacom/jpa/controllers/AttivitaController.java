package com.betacom.jpa.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.betacom.jpa.dto.inputs.AttivitaReq;
import com.betacom.jpa.response.Resp;
import com.betacom.jpa.services.interfaces.IAttivitaServices;
import com.betacom.jpa.services.interfaces.IMessagioServices;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("rest/attivita")
public class AttivitaController {

    private final IAttivitaServices attS;
    private final IMessagioServices msgS;

    @PostMapping("/create")
    public ResponseEntity<Resp> create(@RequestBody AttivitaReq req) {
        Resp r = new Resp();
        HttpStatus status = HttpStatus.OK;

        try {
            attS.create(req);
            r.setMsg(msgS.get("rest_created"));
        } catch (Exception e) {
            r.setMsg(e.getMessage());
            status = HttpStatus.BAD_REQUEST;
        }

        return ResponseEntity.status(status).body(r);
    }

    @PutMapping("/update")
    public ResponseEntity<Resp> update(@RequestBody AttivitaReq req) {
        Resp r = new Resp();
        HttpStatus status = HttpStatus.OK;

        try {
            attS.update(req);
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
            r = attS.list();
        } catch (Exception e) {
            r = e.getMessage();
            status = HttpStatus.BAD_REQUEST;
        }

        return ResponseEntity.status(status).body(r);
    }

    @GetMapping("/findById")
    public ResponseEntity<Object> findById(@RequestParam(required = true) Integer id) {
        Object r;
        HttpStatus status = HttpStatus.OK;

        try {
            r = attS.findById(id);
        } catch (Exception e) {
            r = e.getMessage();
            status = HttpStatus.BAD_REQUEST;
        }

        return ResponseEntity.status(status).body(r);
    }
}