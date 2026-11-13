package Thread_Part1;

public class YieldExample {
	public static void main(String[] args) {
		Object x = new Object();

        Thread producer = new Producer2(x);
		Thread consumer = new Consumer2(x);

		producer.setPriority(Thread.MIN_PRIORITY); // Min Priority
		consumer.setPriority(Thread.MAX_PRIORITY); // Max Priority


		producer.start();
		consumer.start();
	}
}

class Producer2 extends Thread {
	Object x;

    public Producer2(Object c){
        x = c;
    }

    public void run() {
		for (int i = 0; i < 5; i++) {

                System.out.println("I am Producer : Produced Item " + i);
                Thread.yield();

		}
	}
}

class Consumer2 extends Thread {
	Object x;
    public Consumer2(Object c){
        x=c;
    }


    public void run() {
		for (int i = 0; i < 5; i++) {

                System.out.println("I am Consumer : Consumed Item " + i);




            //Thread.yield();
		}
	}
}