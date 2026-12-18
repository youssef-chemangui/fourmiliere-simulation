package fourmiliere.modele;

// une case de la grille
public class Position {
	private final int x;
	private final int y;

	public Position(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return this.x;
	}

	public int getY() {
		return this.y;
	}

	// distance en nombre de cases (on peut aller en diagonale)
	public int distance(Position autre) {
		return Math.max(Math.abs(this.x - autre.x), Math.abs(this.y - autre.y));
	}

	@Override
	public boolean equals(Object o) {
		if (!(o instanceof Position)) {
			return false;
		}
		Position autre = (Position) o;
		return this.x == autre.x && this.y == autre.y;
	}

	@Override
	public int hashCode() {
		return this.x * 1000 + this.y;
	}

	@Override
	public String toString() {
		return "(" + this.x + ", " + this.y + ")";
	}
}
