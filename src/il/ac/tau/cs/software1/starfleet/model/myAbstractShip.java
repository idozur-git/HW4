package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractShip implements Spaceship{

    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    private static final int FIRE_POWER = 10;

    myAbstractShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember>
        crewMembers){
            this.name = name;
            this.commissionYear = commissionYear;
            this.maximalSpeed = maximalSpeed;
            this.crewMembers = crewMembers;
    }
    @Override
    public String getName(){
        return this.name;
    }
    @Override
    public int getCommissionYear(){
        return this.commissionYear;
    }
    @Override
    public float getMaximalSpeed(){
        return this.maximalSpeed;
    }
    @Override
    public int getFirePower(){
        return FIRE_POWER;
    }
    @Override
    public Set<? extends CrewMember> getCrewMembers(){
        return this.crewMembers;
    }
    @Override
    public abstract int getAnnualMaintenanceCost();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof myAbstractShip)) return false;
        myAbstractShip abstractShip = (myAbstractShip) o;
        return Objects.equals(name, abstractShip.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(name);
    }

    @Override
    public String toString(){
        return 
        this.getClass().getSimpleName() + "\n" + 
        "\t" + "Name=" + this.getName() + "\n" + 
        "\t" + "CommissionYear=" + this.getCommissionYear() + "\n" + 
        "\t" + "MaximalSpeed=" + this.getMaximalSpeed() + "\n" + 
        "\t" + "FirePower=" + this.getFirePower() + "\n" + 
        "\t" + "CrewMembers=" + this.getCrewMembers().size() + "\n" +
        "\t" + "AnnualMaintenanceCost=" + this.getAnnualMaintenanceCost() + "\n";
    }
}
