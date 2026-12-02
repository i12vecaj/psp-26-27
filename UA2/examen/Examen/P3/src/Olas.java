public class Olas implements Runnable{

    @Override
    public void run(){
        try {
            Thread.currentThread().sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
