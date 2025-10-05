import java.util.Scanner;

public class PE02_CasconFernando {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String amulet = "", ship = "", path = "", hardChoice;                           //Variables on es guarden les decisions preses
        boolean amuletBool;                                                             //Booleana per guardar si recull l'amulet
        String amuletChoice = "", shipChoice = "", pathChoice = "", finalDecision = ""; //variables per guardar les decisions preses en strings de misstages

        //Primera decisio, guardar o no l'amulet
        System.out.println("Late at night you are walking through an old pier from an old town, ");
        System.out.println("and when you look down, you see an amulet, do you catch it? (yes/no)");
        amulet=sc.nextLine();

        //Segona decisio, quin vaixell agafar
        System.out.println("You keep walking, and you see 2 ships, a fishing boat with torn nets");
        System.out.println("and an old sailboat that seems to be in good condition. Which one do you choose?");
        System.out.println("a. The fishing boat");
        System.out.println("b. The old sailboat");
        ship=sc.nextLine();

        //Aqui es converteix el valor de si agafa l'amulet o no en un boolean
        if (amulet.equals("yes") || amulet.equals("Yes")) {
            amuletBool = true;
            amuletChoice = "You picked up the amulet";

        } else {
            amuletBool = false;
            amuletChoice = "You did not pick up the amulet";
        }

        //Primer cami, s'agafa el vaixell de pesca
        if(ship.equals("a") || ship.equals("A")) {
            shipChoice = "Fishing boat";
            System.out.println("You set out to sea, but the hull is damaged and it begins to sink.");

            //Segons si es te l'amulet, pasa una cosa o l'altre
            if(amuletBool == true) {
                System.out.println("The amulet starts glowing, a massive shark appears, carrying you back to the shore safely");
                finalDecision = "Saved by a shark thanks to the amulet.";

            } else {
                System.out.println("As the waves pull you under, you remember your mother's warning from childhood:");
                System.out.println("Never get on a stranger's boat.");
                finalDecision = "You drowned when the fishing boat sank.";
            }

        //Condicionals per si s'agafa el vaixell de vela
        } else if (ship.equals("b") || ship.equals("B")) {
            shipChoice = "Old sailboat";
            System.out.println("You sail into open waters and see an island in the distance. Upon reaching the island, you find two paths:");
            System.out.println("a. A dark cave");
            System.out.println("b. A trail leading into the jungle");
            path=sc.nextLine();

            //Condicional per el camí que porta a la cova
            if(path.equals("a") || path.equals("A")) {
                pathChoice = "Dark cave";

                //Segons si es te l'amulet, pasa una cosa o l'altre
                if(amuletBool == true) {
                    System.out.println("The amulet lights up the room, and you find a chest full of gold");
                    finalDecision = "You found a chest full of gold.";

                } else {
                    System.out.println("You stumble and get trapped in the darkness, remembering your mother's warning from childhood:");
                    System.out.println("Never walk through dangerous caves.");
                    finalDecision = "Trapped forever in the cave.";
                }

            //Condicional per al cami que porta a la jungla
            } else if (path.equals("b") || path.equals("B")) {
                pathChoice = "Trail into the jungle";
                System.out.println("Walking through the jungle, you come across an abandoned village.");
                System.out.println("You spend two days in the village, charmed by its warmth, and quickly fall for the chief's daughter.");
                System.out.println("At this point, you have to make the hardest choice of your life");
                System.out.println("a. Stay at the village forever.");
                System.out.println("b. Stay at the village, and confess your feelings to the chief's daughter");
                System.out.println("c. Go home with your mother");
                hardChoice=sc.nextLine();
                
                //Condicional per mostrar per pantalla el que pasa segons la condició escollida
                if (hardChoice.equals("a") || hardChoice.equals("A")) {
                    System.out.println("You live in peace, without adventures");
                    finalDecision = "You stayed at the village";

                } else if (hardChoice.equals("b") || hardChoice.equals("B")) {
                    System.out.println("You marry the chief's daughter and you have two children, Kevin and Martin.");
                    finalDecision = "You married the chief's daughter";

                } else if (hardChoice.equals("c") || hardChoice.equals("C")){
                    System.out.println("A storm destroys the sailboat, and you are stranded forever, \nwithout remembering your mother's advice because you are tired, it was a really long day.");
                    finalDecision = "You tried to return home, but died";

                } else {
                    //Es mostra per pantalla un missatje d'error si es posa un altre cosa que no sigui el que esta establert
                    System.out.println("Error");
                }

            } else {
            System.out.println("Error");
            }

        } else {
            System.out.println("Error");
        }

        //resum de tota l'aventura
        System.out.println("SUMMARY OF YOUR ADVENTURE");
        System.out.println(amuletChoice);
        System.out.println("Ship chosen: " + shipChoice);

        //Aqui es comprova si ja s'han fet les eleccions desitjades, per això les variables han de ser diferents a la seva inizialitzacio
        if (pathChoice != "") {
            System.out.println("Island path chosen: " + pathChoice);
        }
        if (finalDecision != "") {
            System.out.println("Final outcome: " + finalDecision);
        }

        if (amuletBool == true && (ship.equals("b") || ship.equals("B")) && (path.equals("a") || path.equals("A"))) {
            System.out.println("Special note: Having the amulet, taking the old sailboat, and entering the cave gave you the best reward.");
        }

        sc.close();
    }
}
