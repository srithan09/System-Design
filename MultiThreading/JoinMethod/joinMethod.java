class ArraySum implements Runnable
{
    private int res =0;
    private int[] arr;
    ArraySum(int[] arr)
    {
        this.arr = arr;
    }
    public int getResult()
    {
        return res;
    }
    @Override
    public void run()
    {
        for (int i : arr) {
            res +=i;
        }
    }
}
public class joinMethod {
    public static void main(String[] args) {
        Runnable task1 = new ArraySum(new int[]{10,20,30,40});
        Runnable task2 = new ArraySum(new int[]{100,200,300,400});
        Thread t1 = new Thread(task1,"worker-A");
        Thread t2  = new Thread(task2,"worker-B");
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        int total = ((ArraySum) task1).getResult() + ((ArraySum) task2).getResult();
        System.out.println("Total: " + total);
    }
}
