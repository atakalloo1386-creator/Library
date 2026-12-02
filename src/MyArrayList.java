public class MyArrayList {

    private static final int SIZE_FACTOR = 5;
    public Object data[];
    private int index;
    public int size;

    public MyArrayList(){
        this.data=new Object[SIZE_FACTOR];
        this.size=SIZE_FACTOR;
    }
    public void add(Object obj){
        if (this.index==this.size-1){
            increaseSizeAndRealLocate();
        }
        data[this.index]=obj;
        this.index++;
    }
    private void increaseSizeAndRealLocate(){
        this.size=this.size+SIZE_FACTOR;
        Object newData[] = new Object[this.size];
        System.arraycopy(data, 0, newData, 0, data.length);
        this.data=newData;
    }
    public Object get(int i)throws Exception{
        if (i>this.index-1){
//            throw new Exception("ArrayIndexOutOfBound");
        }
        if (i<0){
            throw new Exception("Negative Value");
        }
        return this.data[i];
    }

    public void remove(int i)throws Exception{
        if (i>this.index-1){
//            throw new Exception("ArrayIndexOutOfBound");
        }
        if (i<0){
            throw new Exception("Negative Value");
        }
        for (int j = i; j <this.data.length ; j++) {
            data[j]=data[j+1];
        }
        this.index--;
    }





















}
