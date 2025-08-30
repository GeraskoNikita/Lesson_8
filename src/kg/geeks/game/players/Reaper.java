package kg.geeks.game.players;



public class Reaper extends Hero {
    private final int maxHealth;   // запомним стартовое здоровье
    private final int baseDamage;  // и стартовый урон

    public Reaper(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.REAP); // добавь REAP в enum
        this.maxHealth = health;
        this.baseDamage = damage;
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        if (getHealth() <= 0) return;

        double hpPct = (double) getHealth() / maxHealth;
        if (hpPct <= 0.15) {
            setDamage(baseDamage * 3);
            System.out.println(getName() + " (<=15% HP) бьёт втрое сильнее!");
        } else if (hpPct <= 0.30) {
            setDamage(baseDamage * 2);
            System.out.println(getName() + " (<=30% HP) бьёт вдвое сильнее!");
        } else {
            setDamage(baseDamage);
        }
    }
}
