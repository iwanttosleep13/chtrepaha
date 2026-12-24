public class RabbitAndTurtle {
    public static void main(String[] args) throws InterruptedException {
        AnimalThread rabbit = new AnimalThread("Кролик", 8);
        AnimalThread turtle = new AnimalThread("Черепаха", 3);
        rabbit.start();
        turtle.start();
        Thread.sleep(400);
        System.out.println("первый результат: " + rabbit.meters + " и " + turtle.meters);

        // даём отстающему зверю больший приоритет
        AnimalThread slower = rabbit.meters <= turtle.meters ? rabbit : turtle;
        AnimalThread faster = slower == rabbit ? turtle : rabbit;
        slower.setPriority(10);
        faster.setPriority(1);

        System.out.println("поменяли приоритеты: " + slower.getName() + " получает 10");
        rabbit.join();
        turtle.join();
        System.out.println("гонка закончилась");
    }
}

class AnimalThread extends Thread {
    private final String animalName;
    private final int initialPriority;
    volatile int meters;

    AnimalThread(String name, int priority) {
        animalName = name;
        initialPriority = priority;
        setName(animalName);
        setPriority(initialPriority);
    }

    @Override
    public void run() {
        while (meters < 40) {
            meters++;
            try {
                // скорость в примере зависит от текущего приоритета
                Thread.sleep(110 - getPriority() * 10);
            } catch (InterruptedException e) {
                return;
            }
        }
        System.out.println(getName() + " финишировал");
    }
}
