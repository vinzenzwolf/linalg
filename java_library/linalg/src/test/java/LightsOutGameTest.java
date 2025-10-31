import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import linalg.LightsOutGame;
import linalg.implementations.GF2;
import linalg.implementations.Vector;

public class LightsOutGameTest {
    
    @Test
    void testRandomLightsOut10x10(){

        // according to https://www.tandfonline.com/doi/epdf/10.1080/0025570X.1998.11996658?needAccess=true
        // the game with 10x10 board has always a unique solution
        // so I test it by creating a random solution, create the startconfiguration backwards, let it solve and then compare the solution
        
        for (int count = 0; count < 100; count++) {

            int n = 10;
            Random r = new Random();

            LightsOutGame test = new LightsOutGame(n, n);

            // create random true solution
            Vector<GF2> trueSolution = new Vector<>(new GF2(0), n*n);
            trueSolution.forEach((i) -> trueSolution.set(i, new GF2(r.nextInt(2))));
            //System.out.println(trueSolution);

            // calculate the startConfiguration backwards
            Vector<GF2> startConfiguration = new Vector<>(new GF2(0), n*n);

            for (int i = 0; i < n*n; i++){
                if (!trueSolution.get(i).isZero()) {
                    startConfiguration = startConfiguration.plus(test.generateButtonVector(i));
                }
            }

            // set the startConfiguration to the one calculated
            test.takeStartConfiguration(startConfiguration);

            //solve it
            test.solve();

            //compare it
            assertEquals(trueSolution, test.getSolution());

        }

    }
}
