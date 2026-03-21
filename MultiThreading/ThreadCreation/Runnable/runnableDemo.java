package MultiThreading.ThreadCreation.Runnable;
class printTask implements Runnable
{
    private String taskName;
    printTask(String taskName)
    {
        this.taskName = taskName;
    }
    @Override
    public void run()
    {
        for (int i = 0; i < 5; i++) {
            System.out.println(taskName + "->" + i);
        }
    }
}
public class runnableDemo {
    public static void main(String[] args) {
        Runnable task1 = new printTask("Hello");
        Runnable task2 = new printTask("world");
        Thread t1 = new Thread(task1,"woker-A");
        Thread t2  = new Thread(task2,"worker-B");
        t1.start();
        t2.start();
        System.out.println("execution finished");
    }
}
