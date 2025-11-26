public class Tac extends Thread {

    private Buffer buffer;

    public Tac(Buffer b) {
        this.buffer = b;
    }


    public void run() {
        String mensaje = "";

        while (true) {
            try {
                mensaje = buffer.getTac();
                System.out.println("Consumidor consume " + mensaje);
                sleep(1000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
