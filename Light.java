public class Light {
    public boolean isOn;

    public boolean turnOn(){
        isOn = true;
        return isOn;
    }
    public boolean turnOf(){
        isOn = false ;
        return isOn;
    }
    public void print(){
        if(turnOn()){
            System.out.println("The light is On");
        } else {
            turnOf();
            System.out.println("The light is off");

        }
        }
    }