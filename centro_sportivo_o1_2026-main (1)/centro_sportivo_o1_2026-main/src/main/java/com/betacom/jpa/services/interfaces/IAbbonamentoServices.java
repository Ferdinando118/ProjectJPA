package com.betacom.jpa.services.interfaces;

import java.util.List;
import com.betacom.jpa.dto.inputs.AbbonamentoReq;
import com.betacom.jpa.dto.outputs.AbbonamentoDTO;
import com.betacom.jpa.exceptions.AcademyException;

public interface IAbbonamentoServices {

    void create(AbbonamentoReq req) throws Exception;

    void update(AbbonamentoReq req) throws Exception;

    void delete(Integer id) throws Exception;
    
	List<AbbonamentoDTO> findAll() throws AcademyException;

	AbbonamentoDTO findById(Integer id) throws Exception;
}