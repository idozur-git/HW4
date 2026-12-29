package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractShip {

    private List<Weapon> weapons;
    protected int weaponCost = 0;
    private int firePower = 0;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons){
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
        for (Weapon weapon : weapons){
			this.weaponCost = weaponCost + weapon.getAnnualMaintenanceCost();
			this.firePower = firePower + weapon.getFirePower();
		}
    }

    @Override
	public int getFirePower() {
		return this.firePower + super.getFirePower();
	}

    public List<Weapon> getWeapon(){
        return this.weapons;
    }
    @Override
    public String toString(){
        return super.toString() + "\t" + "WeaponArray=" + this.getWeapon().toString();
    }
}
