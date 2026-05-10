package tcpWork.server;
import tcpWork.interfaces.Result;

public class ResultImpl implements Result {
    private Object output;
    private double scoreTime;

    public ResultImpl(Object o, double c) {
        output = o;
        scoreTime = c;
    }

    @Override
    public Object output() { return output; }

    @Override
    public double scoreTime() { return scoreTime; }
}