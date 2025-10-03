public class QueueImpl<E> implements Queue<E>{
    private E[] data;
    private int p;

    private int sizemax;

    public QueueImpl(int len) {
        this.data = (E[])new Object[len];

        this.sizemax = len;
        this.p = 0;
    }

    public void push(E e) throws FullQueueException {
        if (isFull()) throw new FullQueueException("FULL");

        else{
            this.data[this.p++]=e;
        }

    }


    public E pop() throws EmptyQueueException {

        E object = null;

        if (isEmpty()) throw new EmptyQueueException("EMPTY");
        
        else{
            object = this.data[0];

            for(int i=0; i<this.maxsize; i++){

                if(i==this.maxsize-1){
                    this.data[i] = null;
                }
                else{
                    this.data[i] = this.data[i+1];
                }
            }

            this.p--;
        }
        return object;
    }

    private boolean isFull() {
        return this.p == this.sizemax;
    }

    private boolean isEmpty() {
        return this.p == 0;
    }

    public int size() {
        return this.p;
    }
}
