public class RabbitAndTurtle {
    public static void main(String[] args) throws InterruptedException {
        AnimalThread rabbit = new AnimalThread("Кролик", 8);
        AnimalThread turtle = new AnimalThread("Черепаха", 3);
        rabbit.start();
        turtle.start();
        Thread.sleep(400);

        System.out.println(rabbit.animalName + ": " + rabbit.meters);
        System.out.println(turtle.animalName + ": " + turtle.meters);

        AnimalThread behind = rabbit;
        AnimalThread ahead = turtle;
        if (rabbit.meters > turtle.meters) {
            behind = turtle;
            ahead = rabbit;
        }

        // повышаем приоритет того, кто отстаёт
        behind.changePriority(10);
        ahead.changePriority(1);
        System.out.println("повысили приоритет: " + behind.animalName);
        Thread.sleep(400);
        System.out.println(rabbit.animalName + ": " + rabbit.meters);
        System.out.println(turtle.animalName + ": " + turtle.meters);

        rabbit.join();
        turtle.join();
        System.out.println("гонка закончилась");
    }
}

class AnimalThread extends Thread {
    String animalName;
    volatile int priority;
    volatile int meters = 0;

    AnimalThread(String name, int priority) {
        animalName = name;
        setName(name);
        changePriority(priority);
    }

    void changePriority(int value) {
        priority = value;
        setPriority(value);
    }

    public void run() {
        while (meters < 40) {
            meters++;
            try {
                // задержка нужна, чтобы разница была видна на любой системе
                Thread.sleep(110 - priority * 10);
            } catch (InterruptedException e) {
                return;
            }
        }
        System.out.println(animalName + " финишировал");
    }
}
