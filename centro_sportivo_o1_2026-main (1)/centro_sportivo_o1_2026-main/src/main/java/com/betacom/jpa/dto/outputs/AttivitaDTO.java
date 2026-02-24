package com.betacom.jpa.dto.outputs;

import java.util.List;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@Builder
@ToString
public class AttivitaDTO {
	private Integer id;
	private String description;
	private List<AbbonamentoDTO> abbonamento;
}
