import ArraysAndHashing.*;
import Stack.*;

void main() {


    DailyTemperatures ds = new DailyTemperatures();

    int[] temps = {1,2,3,0,1,2,3};

    int[] warm = ds.dailyTemperatures(temps);

    for(int i : warm ) {
        System.out.println(i);
    }



}
