// Freya Glick
import java.util.ArrayList;

public class AlgebraicFraction {
    protected ArrayList<Object> numerator = new ArrayList<Object>();
    protected ArrayList<Object> denominator = new ArrayList<Object>();

    public AlgebraicFraction(Object[] num, Object[] denom) {
        for (int i = 0; i < num.length; i++) {
            numerator.add(num[i]);
        }
        for (int i = 0; i < denom.length; i++) {
            denominator.add(denom[i]);
        }

        for (int i = 0; i < numerator.size();) {
            Object item = numerator.get(i);
            if (denominator.contains(item)) {
                numerator.remove(item);
                denominator.remove(item);
            }
            else {
                i++;
            }
        }   
    }
    
    public AlgebraicFraction multiply(AlgebraicFraction other) {
        ArrayList<Object> num = new ArrayList<Object>(numerator);
        ArrayList<Object> dem = new ArrayList<Object>(denominator);

        num.addAll(other.numerator);
        dem.addAll(other.denominator);

        return new AlgebraicFraction(num.toArray(), dem.toArray());
    }
    public String toString() {
        String num = "";
        String dem = "";
        if (numerator.size() > 1) {
            num += "( ";
            for (int i = 0; i < numerator.size(); i++) {
                num += numerator.get(i) + " ";
            }
            num += ")";
        }
        else {
            for (int i = 0; i < numerator.size(); i++) {
                num += numerator.get(i);
            }
        }
        if (denominator.size() > 1) {
            dem += "( ";
            for (int i = 0; i < denominator.size(); i++) {
                dem += denominator.get(i) + " ";
            }
            dem += ")";
        }
        else {
            for (int i = 0; i < denominator.size(); i++) {
                dem += denominator.get(i);
            }
        }
        if (denominator.size() == 0 && numerator.size() == 0) {
            return "1";
        }
        else if (denominator.size() == 0) {
            return num + " / 1"; 
        }
        else if (numerator.size() == 0) {
            return "1 / " + dem; 
        }
        return num + " / " + dem; 
    }

}
