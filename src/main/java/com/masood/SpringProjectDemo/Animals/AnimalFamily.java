package com.masood.SpringProjectDemo.Animals;

public enum AnimalFamily {
	FELIDAE("Cat Family"),
	CANIDAE("Dog Family"),
	URSIDAE("Bear Family"),
	UNKNOWN("Generic/Other");
	
	public final String displayName;
	
	AnimalFamily(String displayName) {
		this.displayName = displayName;
	}
	
	public String getFamilyName() {
		return displayName;
	}
}
