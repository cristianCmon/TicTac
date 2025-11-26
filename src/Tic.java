public class Tic extends Thread {

    private Buffer buffer;

    public Tic(Buffer b) {
        this.buffer = b;
    }


    public void run() {
        String mensaje = "";

        while (true) {
            try {
                mensaje = buffer.setTic("TIC");
                System.out.println("Productor produce " + mensaje);
                sleep(1000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
