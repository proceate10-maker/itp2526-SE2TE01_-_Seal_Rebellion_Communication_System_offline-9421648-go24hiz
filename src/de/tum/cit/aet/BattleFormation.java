package de.tum.cit.aet;

public class BattleFormation {
    private int numberOfUnits;
    private double formationStrength;

    public BattleFormation(int numberOfUnits, double formationStrength) {
        this.numberOfUnits = numberOfUnits;
        this.formationStrength = formationStrength;
    }

    public int getNumberOfUnits() { return numberOfUnits; }

    public double getFormationStrength() { return formationStrength; }
}
