import com.application.fazan.FazanGame;
import org.junit.Before;
import org.junit.Test;


import java.util.Scanner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class FazanGameTest {

    FazanGame fazanGame;
    @Before
    public void setUp(){
    fazanGame = new FazanGame(true, new Scanner(System.in));
    }

    @Test
    public void wordValidationTest() {

        //Example
        assertTrue("avion".startsWith("av"));
        assertEquals(2, "avion".substring("avion".length()-2).length());
    }

}
