import java.util.*;

class Data {
    private Integer num;
    private String name;

    Data(int _num, String _name){
        this.num = _num;
        this.name = _name;
    }

    public void setNum(Integer _num){
        this.num = _num;
    }
    public void setName(String _name){
        this.name = _name;
    }

    public Integer getNum() {
        return num;
    }
    public String getName(){
        return name;
    }
}

public class TestFile {
    public static void main(String[] args){
        Data data1 = new Data(9, "raj");
        Data data2 = new Data(10, "check");
    }
}
