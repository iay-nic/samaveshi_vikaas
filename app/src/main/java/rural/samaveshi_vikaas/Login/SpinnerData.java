package rural.samaveshi_vikaas.Login;
//Created by Ajit Ranjan on    16/05/2023_time 04:23P
public class SpinnerData {

    public String values;
    public String text;
//    public SpinnerCountry(String values,String text){
//        this.text=text;
//        this.values=values;
//    }

    public SpinnerData(String values, String text) {
        this.values = values;
        this.text = text;
    }
    public String getValues() {
        return values;
    }

    public void setValues(String values) {
        this.values = values;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return this.text;
//        return  this.values;
        // What to display in the Spinner list.
    }
}
