public class Buffer {

    String mensaje = "";
    boolean disponible = true;


    public synchronized String setTic(String texto) {
        while (!disponible) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        mensaje = texto;
        disponible = false;
        notifyAll();
        return mensaje;
    }

    public synchronized String getTac() {
        while (disponible) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        mensaje = "TAC";
        disponible = true;
        notifyAll();
        return mensaje;
    }
}
