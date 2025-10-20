package view;

import controller.SegundaChanceController;

public class SegundaChance {
	public static void main (String[] args) {
		try {
			SegundaChanceController chamar = new SegundaChanceController();
			chamar.chamaAlgoritmo();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}