package com.betacom.jpa.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.inputs.AttivitaReq;
import com.betacom.jpa.dto.outputs.AttivitaDTO;
import com.betacom.jpa.exceptions.AcademyException;
import com.betacom.jpa.models.Attivita;
import com.betacom.jpa.repositories.IAttivitaRepository;
import com.betacom.jpa.services.interfaces.IAttivitaServices;
import com.betacom.jpa.services.interfaces.IMessagioServices;

import static com.betacom.jpa.utilities.Mapper.buildAttivitaDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class AttivitaImp implements IAttivitaServices {

    private final IAttivitaRepository repoA;
    private final IMessagioServices msgS;

    @Transactional(rollbackFor = AcademyException.class)
    @Override
    public void create(AttivitaReq req) throws Exception {
        log.debug("create {}", req);

        Attivita a = new Attivita();
        a.setDescription(req.getDescription());

        repoA.save(a);
    }

    @Transactional(rollbackFor = AcademyException.class)
    @Override
    public void update(AttivitaReq req) throws Exception {
        log.debug("update {}", req);

        Attivita a = repoA.findById(req.getId())
                .orElseThrow(() -> new AcademyException(msgS.get("attivita_not_found")));

        if (req.getDescription() != null)
            a.setDescription(req.getDescription());

        repoA.save(a);
    }

    @Transactional(rollbackFor = AcademyException.class)
    @Override
    public void delete(Integer id) throws AcademyException {
        log.debug("delete {}", id);

        Attivita a = repoA.findById(id)
                .orElseThrow(() -> new AcademyException(msgS.get("attivita_not_found")));

        if (a.getAbbonamentos() != null && !a.getAbbonamentos().isEmpty())
            throw new AcademyException(msgS.get("attivita_has_abbonamenti"));

        repoA.delete(a);
    }

    @Override
    public List<AttivitaDTO> list() throws Exception {
        log.debug("list");

        return buildAttivitaDTO(repoA.findAll());
    }

    @Override
    public AttivitaDTO findById(Integer id) throws Exception {
        log.debug("findById {}", id);

        Attivita a = repoA.findById(id)
                .orElseThrow(() -> new AcademyException(msgS.get("attivita_not_found")));

        return buildAttivitaDTO(a);
    }
}