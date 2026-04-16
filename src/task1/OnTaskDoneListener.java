package task1;

@FunctionalInterface
public interface OnTaskDoneListener {
    void onDone(String result);
}