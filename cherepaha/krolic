public class RabbitAndTurtle {
    public static void main(String[] args) throws InterruptedException {
        AnimalThread rabbit = new AnimalThread("Кролик", 8);
        AnimalThread turtle = new AnimalThread("Черепаха", 3);
        rabbit.start();
        turtle.start();
        Thread.sleep(400);
        System.out.println("Кролик: " + rabbit.meters);
        System.out.println("Черепаха: " + turtle.meters);

        // помогаем отстающей черепахе
        rabbit.setPriority(1);
        turtle.setPriority(10);
        rabbit.join();
        turtle.join();
        System.out.println("гонка закончилась");
    }
}

class AnimalThread extends Thread {
    volatile int meters = 0;

    AnimalThread(String name, int priority) {
        setName(name);
        setPriority(priority);
    }

    public void run() {
        while (meters < 40) {
            meters++;
            try {
                // в этой гонке приоритет влияет на задержку
                Thread.sleep(110 - getPriority() * 10);
            } catch (InterruptedException e) {
                return;
            }
        }
        System.out.println(getName() + " финишировал");
    }
}
