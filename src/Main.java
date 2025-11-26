
public class Main {
    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        Tic tic = new Tic(buffer);
        tic.start();

        Tac tac = new Tac(buffer);
        tac.start();
    }

}
