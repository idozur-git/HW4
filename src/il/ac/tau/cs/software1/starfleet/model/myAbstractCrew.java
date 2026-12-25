package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrew implements CrewMember {
    private String name;
    private int age;
    private int yearsInService;

    myAbstractCrew(int age, int yearsInService, String name){
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof myAbstractCrew)) return false;
        myAbstractCrew abstractCrew = (myAbstractCrew) o;
        return Objects.equals(name, abstractCrew.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(name);
    }

    @Override
	public String getName() {
		return this.name;
	}

	@Override
	public int getAge() {
		return this.age;
	}

	@Override
	public int getYearsInService() {
		return this.yearsInService;
	}
}
