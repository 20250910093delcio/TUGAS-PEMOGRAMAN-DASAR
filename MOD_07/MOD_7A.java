public class MOD_7A {
    String data, data2;
    public MOD_7A(String set_data, String set_data2){
        this.data = set_data;
        this.data2 = set_data2;
    }
    
    void cetakConst() {
        System.out.printf("%s %s", this.data, this.data2);
        System.out.println("");
    }
    public static void main(String[]args){
        MOD_7A a = new MOD_7A ("FAKULTAI ILMU KOMPUTER","UNIVERSITAS KUNINGAN");
        a.cetakConst();

    }
}
