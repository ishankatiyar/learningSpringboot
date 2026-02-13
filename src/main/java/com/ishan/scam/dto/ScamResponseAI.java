package com.ishan.scam.dto;

import com.ishan.scam.entities.ScamType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScamResponseAI {
	 private ScamType type;

	    public ScamResponseAI(ScamType type) {
	        this.type = type;
	    }
}
