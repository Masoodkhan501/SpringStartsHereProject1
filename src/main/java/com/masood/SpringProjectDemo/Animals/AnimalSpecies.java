package com.masood.SpringProjectDemo.Animals;

import java.util.List;
import java.util.Map;

public class AnimalSpecies {
	private String species_Name;
	private AnimalFamily family;
	private List<String> food_They_Eat;
	private Map<String, String> charectors;

	private AnimalSpecies() {
	}

	public String getSpecies_Name() {
		return species_Name;
	}

	public AnimalFamily getFamily() {
		return family;
	}

	public List<String> getFood_They_Eat() {
		return food_They_Eat;
	}

	public Map<String, String> getCharectors() {
		return charectors;
	}

	public static class speciesBuilder {
		private String species_Name;
		private AnimalFamily family;
		private List<String> food_They_Eat;
		private Map<String, String> charectors;
		
		public speciesBuilder speciesName(String species_Name) {
			this.species_Name = species_Name;
			return this;
		}
		
		public speciesBuilder family(AnimalFamily family) {
			this.family = family;
			return this;
		}
		
		public speciesBuilder foodTheyEat(List<String> food_They_Eat) {
			this.food_They_Eat = food_They_Eat;
			return this;
		}
	}

}
