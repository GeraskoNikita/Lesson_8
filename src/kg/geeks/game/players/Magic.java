package kg.geeks.game.players;


public class Magic extends Hero {
    private int buffRoundsCount = 0;
    private final int maxBuffRounds = 2;

    private boolean buffActive = false;     // сейчас баф включён?
    private int[] originalDamage;           // снимок урона до бафа


    public Magic(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.BOOST);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        // мёртвый маг ничего не делает
        if (getHealth() <= 0) return;

        // если баф активен — откатываем урон и выключаем баф
        if (buffActive) {
            for (int i = 0; i < heroes.length; i++) {
                Hero h = heroes[i];
                if (h != null && h.getHealth() > 0) {
                    h.setDamage(originalDamage[i]);
                }
            }
            buffActive = false;
            return;
        }

        // баф закончился по лимиту?
        if (buffRoundsCount >= maxBuffRounds) {
            // можно один раз сообщить и выйти
            System.out.println("Маг больше не может применять суперспособность.");
            return;
        }

        // включаем баф на один ход: сохраняем исходный урон и повышаем на 20%
        originalDamage = new int[heroes.length];
        for (int i = 0; i < heroes.length; i++) {
            Hero h = heroes[i];
            if (h != null && h.getHealth() > 0) {
                originalDamage[i] = h.getDamage();                    // снимок
                int boosted = (int) Math.round(h.getDamage() * 1.20); // +20%
                h.setDamage(boosted);
            } else {
                originalDamage[i] = 0; // просто заглушка
            }
        }

        buffActive = true;       // отметим, что сейчас баф включён
        buffRoundsCount++;       // считаем использованные бафы
        System.out.println("Magic применил BOOST (+20% к урону на ход)");
    }
}

