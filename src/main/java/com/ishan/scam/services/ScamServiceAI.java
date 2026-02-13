package com.ishan.scam.services;

import com.ishan.scam.entities.ScamType;

public interface ScamServiceAI {
	public ScamType classify(String description);
}
