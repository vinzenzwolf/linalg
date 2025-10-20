package linalg;

import linalg.implementations.*;

public class Main {
    public static void main(String[] args) {
        
        LightsOutGame test = new LightsOutGame(5,5);
        
        GF2[][] start = new GF2[][] {
            {new GF2(0),new GF2(0),new GF2(1),new GF2(0),new GF2(1)},
            {new GF2(1),new GF2(1),new GF2(0),new GF2(0),new GF2(1)},
            {new GF2(0),new GF2(1),new GF2(0),new GF2(0),new GF2(0)},
            {new GF2(0),new GF2(0),new GF2(0),new GF2(0),new GF2(0)},
            {new GF2(0),new GF2(0),new GF2(0),new GF2(0),new GF2(0)}
        };

        //test.takeStartConfiguration(start);
        test.generateRandomConfiguration();
        test.solve();
        test.printSolution();

    }
}
