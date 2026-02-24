package com.betacom.jpa.services.interfaces;

import java.util.List;

import com.betacom.jpa.dto.inputs.AttivitaReq;
import com.betacom.jpa.dto.outputs.AttivitaDTO;
import com.betacom.jpa.exceptions.AcademyException;

public interface IAttivitaServices {

    void create(AttivitaReq req) throws Exception;

    void update(AttivitaReq req) throws Exception;

    void delete(Integer id) throws AcademyException;

    List<AttivitaDTO> list() throws Exception;

    AttivitaDTO findById(Integer id) throws Exception;
}