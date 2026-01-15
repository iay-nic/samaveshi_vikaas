package rural.samaveshi_vikaas.Database;


//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public  class Encryption {
    public static String key = "";


    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    // constructor
    public Encryption(String key) {
        this.key = key;

    }


    public Encryption() {

    }
}
