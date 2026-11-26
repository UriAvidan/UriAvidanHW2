package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	Collectible[] CollArr;
	int count;

	// TODO: add the fields:
	// - an array of Collectibles (it may be larger than the number of items
	// actually stored)
	// - an int that counts how many items are actually stored

	public NaiveInventory() {
		this.count = 0;
		this.CollArr = new Collectible[INITIAL_CAPACITY];
	}

	@Override
	public void collect(Collectible collectible) {
		if (this.count == this.CollArr.length) {
			Collectible[] newArr = new Collectible[this.CollArr.length * 2];
			for (int i = 0; i < count; i++) {
				newArr[i] = this.CollArr[i];
			}
			this.CollArr = newArr;
		}
		this.CollArr[count] = collectible;
		count++;

	}

	@Override
	public float getTotalWeight() {
		float sum = 0;
		for (int i = 0; i < count; i++) {
			sum += this.CollArr[i].getWeight();
		}

		return sum;
	}

	@Override
	public int getCurrentCount() {
		return this.count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.CollArr;
	}
}
