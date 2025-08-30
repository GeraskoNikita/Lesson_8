package kg.geeks.game.players;
import kg.geeks.game.logic.RPG_Game;


public class Samurai extends Hero {
    private final int shurikenPower; // N — сила эффекта


    public Samurai(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.SHURIKEN); // добавь SHURIKEN
        this.shurikenPower = damage;
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        if (getHealth() <= 0) return;

        boolean virus = RPG_Game.random.nextBoolean(); // true=Вирус, false=Вакцина
        if (virus) {
            boss.setHealth(boss.getHealth() - shurikenPower);
            System.out.println(getName() + " кинул ВИРУС-сюрикен: -" + shurikenPower + " HP Боссу");
        } else {
            boss.setHealth(boss.getHealth() + shurikenPower);
            System.out.println(getName() + " кинул ВАКЦИНА-сюрикен: +" + shurikenPower + " HP Боссу");
        }
    }
}
