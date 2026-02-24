package com.betacom.jpa.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.inputs.AbbonamentoReq;
import com.betacom.jpa.dto.outputs.AbbonamentoDTO;
import com.betacom.jpa.exceptions.AcademyException;
import com.betacom.jpa.models.Abbonamento;
import com.betacom.jpa.models.Socio;
import com.betacom.jpa.repositories.IAbbonamentoRepository;
import com.betacom.jpa.repositories.ISocioRepository;
import com.betacom.jpa.services.interfaces.IAbbonamentoServices;
import com.betacom.jpa.services.interfaces.IMessagioServices;
import com.betacom.jpa.utilities.Mapper;

import static com.betacom.jpa.utilities.Mapper.buildAbbonamentoDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class AbbonamentoImpl implements IAbbonamentoServices {

    private final IAbbonamentoRepository repoA;
    private final ISocioRepository repoS;
    private final IMessagioServices msgS;

    @Transactional(rollbackFor = AcademyException.class)
    @Override
    public void create(AbbonamentoReq req) throws Exception {
        log.debug("create {}", req);

        Socio soc = repoS.findById(req.getSocioID())
                .orElseThrow(() -> new AcademyException(msgS.get("socio_not_found")));

        Abbonamento abb = new Abbonamento();
        abb.setDataInscizione(req.getDataInscizione());
        abb.setSocio(soc);

        repoA.save(abb);
    }

    @Transactional(rollbackFor = AcademyException.class)
    @Override
    public void update(AbbonamentoReq req) throws Exception {
        log.debug("update {}", req);

        Abbonamento abb = repoA.findById(req.getId())
                .orElseThrow(() -> new AcademyException(msgS.get("abbo_not_found")));

        if (req.getDataInscizione() != null)
            abb.setDataInscizione(req.getDataInscizione());

        repoA.save(abb);
    }

    @Transactional(rollbackFor = AcademyException.class)
    @Override
    public void delete(Integer id) throws AcademyException {
        log.debug("delete {}", id);

        Abbonamento abb = repoA.findById(id)
                .orElseThrow(() -> new AcademyException(msgS.get("abbo_not_found")));

        if (abb.getAttivitas() != null && !abb.getAttivitas().isEmpty())
            throw new AcademyException(msgS.get("abbo_has_attivita"));

        repoA.delete(abb);
    }

    @Override
	public List<AbbonamentoDTO> findAll() {
			log.debug("findAll");
			List<Abbonamento> lA = repoA.findAll();

			return lA.stream()
					.map(ab -> AbbonamentoDTO.builder()
							.id(ab.getId())
							.dataInscizione(ab.getDataInscizione())
							.attivita( (ab.getAttivitas() == null) ?  null : Mapper.buildAttivitaDTO(ab.getAttivitas())
										
									).build()
							).toList();
	}
    
    @Override
    public AbbonamentoDTO findById(Integer id) throws Exception {
        log.debug("findById Abbonamento: {}", id);

        Abbonamento a = repoA.findById(id)
                .orElseThrow(() -> new AcademyException("Abbonamento non trovato in DB: " + id));

        return AbbonamentoDTO.builder()
                .id(a.getId())
                .dataInscizione(a.getDataInscizione()) // mantiene l'errore del prof
                .attivita((a.getAttivitas() == null) ? null : Mapper.buildAttivitaDTO(a.getAttivitas()))
                .build();
    }
    
}