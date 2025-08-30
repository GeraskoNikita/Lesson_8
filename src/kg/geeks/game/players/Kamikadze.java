package kg.geeks.game.players;
import kg.geeks.game.logic.RPG_Game;


public class Kamikadze extends Hero {
    private boolean used = false;


    public Kamikadze(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.KAMIKADZE); // добавь KAMIKADZE
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        if (getHealth() <= 0 || used) return;

        boolean hit = RPG_Game.random.nextBoolean(); // 50/50 попасть точно
        int hp = getHealth();
        int dealt = hit ? hp : hp / 2;

        boss.setHealth(boss.getHealth() - dealt);
        setHealth(0);    // герой жертвует собой
        setDamage(0);
        used = true;

        System.out.println(getName() + (hit
                ? " попал точно и нанёс " + dealt + " урона ценой своей жизни!"
                : " промахнулся — нанёс лишь " + dealt + " урона и погиб."));
    }
}
