package input;

import java.io.BufferedReader;
import java.io.IOException;

public class ConsoleInputProvider implements InputProvider {
    private BufferedReader br;
    public ConsoleInputProvider(BufferedReader br){
        this.br = br;
    }
    @Override
    public String readLine() throws IOException{
        return br.readLine();
    }
}
