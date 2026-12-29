package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> ships = new ArrayList<>(fleet);
		Collections.sort(ships, new Comparator<Spaceship>() {
			@Override
			public int compare(Spaceship a, Spaceship b){
				if (a.getFirePower() != b.getFirePower()){
					return Integer.compare(b.getFirePower(), a.getFirePower());
				}
				if (a.getCommissionYear() != b.getCommissionYear()){
					return Integer.compare(b.getCommissionYear(), a.getCommissionYear());
				}
				return a.getName().compareTo(b.getName());
			}
		});
		List<String> descriptions = new ArrayList<>();
		for (Spaceship ship : ships) {
			descriptions.add(ship.toString());
		}
		return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> counter = new HashMap<>();
		for (Spaceship ship : fleet){
			String shipClass = ship.getClass().getSimpleName();
			if (counter.containsKey(shipClass)){
				counter.put(shipClass, counter.get(shipClass) + 1);
			}
			else {
				counter.put(shipClass, 1);
			}
		}
		return counter;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int total = 0;
		for (Spaceship ship : fleet){
			total = total + ship.getAnnualMaintenanceCost();
		}
		return total;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponSet = new HashSet<>();
		for (Spaceship ship : fleet){
			if (ship instanceof myAbstractBattleship){
				myAbstractBattleship battleShip = (myAbstractBattleship) ship;
				List<Weapon> shipWeapons = battleShip.getWeapon();
				for (Weapon weapon : shipWeapons) {
					String weaponAsString = weapon.getName();
					weaponSet.add(weaponAsString);
				}
			}
		}
		return weaponSet;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		float sumOfAges = 0.0f;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> ranking = new HashMap<>();
		for (Spaceship ship : fleet) {
			Officer highestRank = null;
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					Officer currOfficer = (Officer) crewMember;
					if (highestRank == null) {highestRank = currOfficer;}
					if (currOfficer.getRank().compareTo(highestRank.getRank()) > 0){
						highestRank = currOfficer;
					}
				}
			}
			if (highestRank != null) {
				ranking.put(highestRank, ship);
			}
		}
		return ranking;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> counter = new HashMap<>();
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					OfficerRank rank = ((Officer) crewMember).getRank();
					counter.put(rank, counter.getOrDefault(rank, 0) + 1);
				}
			}
		}
		List<Map.Entry<OfficerRank, Integer>> ranks = new ArrayList<>(counter.entrySet());
		Collections.sort(ranks, new Comparator<Map.Entry<OfficerRank, Integer>>() {
			@Override
			public int compare(Map.Entry<OfficerRank, Integer> a, Map.Entry<OfficerRank, Integer> b) {
				int byCount = a.getValue().compareTo(b.getValue());
				if (byCount != 0) {
					return byCount;
				}
				return a.getKey().compareTo(b.getKey());
			}
		});
		return ranks;
	}

}
