import mypokemons.*;
import ru.ifmo.se.pokemon.Battle;

public class Main {
    public static void main(String[] args) {

        Battle b = new Battle();
        Poliwag poliwag = new Poliwag("Убийца", 1);
        Poliwhirl poliwhirl = new Poliwhirl("Саня", 1);
        Poliwrath poliwrath = new Poliwrath("Федот", 1);
        Pyukumuku pyukumuku = new Pyukumuku("Тютик", 1);
        Wailmer wailmer = new Wailmer("Бильбо Бэггинс", 1);
        Wailord wailord = new Wailord("Игорян", 1);

        b.addAlly(poliwag);
        b.addAlly(pyukumuku);
        b.addAlly(poliwhirl);
        b.addFoe(poliwrath);
        b.addFoe(wailord);
        b.addFoe(wailmer);
        b.go();
    }
}
