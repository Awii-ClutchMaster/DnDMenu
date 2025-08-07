import java.util.*;

public class DnDMenu {



    public static class Menu
    {

        static String charac;

        public void intro()
        {

            Scanner myobj = new Scanner(System.in);
            Random rand = new Random();



          int i = rand.nextInt(26 + 1);



        final String Name[] =
            {
                "Gasoline", "Amazon Prime", "Robin Williams", "Deni Davito", "My Toe",
                        "Deez Nutz", "Anal Beads", "ShitPost", "Dick", "My Mom",
                        "Force Labor", "Walmart","Discord Mod", "Kitten", "Johnny Bravo",
                        "JoJo Reference", "American Airline","DoucheBag", "Phil", "Steve",
                        "Enderman", "Society", "Jared From Subway", "Free Shipping", "Super Freak",
                        "Geraldino"
            };

        System.out.println("Welcome young traveler, please enter your name \n");
        String nname = myobj.nextLine();

        System.out.println("Interesting name you have there " + Name[i] + "\n" +
                "Oh? Is this not the name you wrote? " +
                "\n Damn, sucks to be you. \n");


        // character part//

            System.out.println("Please Select a Character You Wish To Play As by Typing in the Number Next to The Name: ");
            String[] selection = {"1: Jaymal", "2: Ice Pack Nurse", "3: Barbie", "4: The White Simp", "5: Dark Magician Girl", "6: Spotify", "7: Coochie Man", "8: Daddy Sasageyo", "9: School Shooter", "10: Goku"};
            for (String a : selection)
            {
                System.out.println(a);
            }

            int j = myobj.nextInt();

            if(j == 1)
            {
                charac = "The Jaymal";
                System.out.println("You have selected Jaymal, the Monk." +
                        " \n Jaymal is just a man that 'Vibe Checks' his allies Very Deadly, but not really. " +
                        "\n Basically, he has to make sure everyone gets along and no one hurts each other." +
                        "\n Vibe Check: target one ally, you and that target roll a dice, if your dice is higher than the target, the target cannot attack or say anything for one day" +
                        "\n If the target's roll is higher than your roll, You cannot talk for the rest of the day." +
                        "\n Jaymal's purpose in the campaign is to prevent any harm onto his team." +
                        "\n By doing so, he can finally achieve his goal of becoming the Avatar." +
                        "\n After one day of no violence or hate speech in the group, Jaymal gets the Avatar state" +
                        "\n The Avater State is pretty much, he has the same stats, only difference he is immune to all attacks, only lasts for one day" +
                        "\n If Jaymal cannot Vibe Check his crewmate successfully by the end of day, he will lose his himself to depression, thus, becoming Karen" +
                        "\n Karen passive ability is that every 10 minutes she has something to complain about. This hinders all of her allies and she gains everything based on what was lost." +
                        "\n Karen purpose is to become the most privilege person in this campaign. If She cannot hinder her ally in one day, she loses 10 hp." +
                        "\n Karen starts off with 5hp and gains 10hp everytime she hurts someone." +
                        "\n Karen's attack is called Calling the Police" +
                        "\n This attack does not do any damage but debuffs teammates by whatever number they roll on a 20-dice");

                System.out.println(Name[i] + ", " + charac);
            }
            else if (j == 2 )
            {
                charac = "The Ice Pack Nurse";
                System.out.println("You have selected Ice Pack Nurse, The Cleric" +
                        " \n The Ice Pack Nurse can heal any damage to anyone with an Ice pack." +
                        " \n The drawback in doing so is that you will no longer have an Ice pack to heal anyone." +
                        "\n Use it wisely or not" +
                        "\n In order to gain another Ice Pack, You need to collect 1 dead ally body. " +
                        "\n By collecting your ally's dead body, the dead body is then turn into an Ice Pack by the touch of your fingers" +
                        "\n Ice Pack Nurse's purpose in the campaign is to collect every allies body in order to create the ultimate Ice Pack." +
                        "\n If the Ice Pack Nurse cannot gain 1 new Ice pack in 24 hours in the campaign, they will melt away, unless they are carrying an Ice Pack.");
                System.out.println(Name[i] + ", " + charac);
            }
            else if( j == 3)
            {
                charac = "The Barbie";
                System.out.println("You have selected Barbie - The Barbarian." +
                        " \n Barbie hails from a land of plastic, where they believe a plastic world is fantastic." +
                        "\n Barbie is a barbarian looking to conquer many lands that are not made out of plastic." +
                        "\n In this campaign, Barbie's purpose is to transform everything and everyone into plastic so that everyone can see how perfect the world should be" +
                        "\n Their powers contain, Catfish and Glamour World." +
                        "\n Catfish can transform Barbie into a skinny white Doll to lure in enemies and lower their guard." +
                        "\n Glamour World is to temporary turn 5 meters of the surrounding area into plastic for 5 seconds, weakening anyone who are in the range." +
                        "\n If Barbie cannot turn someone into plastic in every 12 hours, Barbie instantly becomes plastic and perishes" +
                        "\n For Dealing damage, barbie wields a plastic club.");
                System.out.println(Name[i] + ", " + charac);
            }
            else if (j==4)
            {
                charac = "The White Simp";
                System.out.println("You have selected The White Simp - Paladin" +
                        "\n Every day, The White Simp must Simp a different person." +
                        "\n The White Simp carries a unique item called Gamer Girl Bath Water." +
                        "\n Once the potion has been dranked, rejuvenate the White Simp's Stamina fully." +
                        "\n However, this leaves the White Simp in a dire state of a need of more Bath Water." +
                        "\n In order to obtain this item, The White Simp must give up one charisma point and steal any form of liquids from the person he is simping for." +
                        "\n If the White Simp cannot obtain this, He will become an Incel and began a death match with the person he was simping for." +
                        "\n if the White Simp wins, he will obtain the potion." +
                        "\n If the White Simp cannot find a new person to simp for, he becomes an Incel and will began a death match with anyone close to him." +
                        "\n wields a sword");
                System.out.println(Name[i] + ", " + charac);
            }
            else if (j==5)
            {
                charac = "The Dark Magician Girl";
                System.out.println("You have selected The Dark Magician Girl, Sorcerer" +
                        "\n The Dark Magician Girl was once an apprentice who became a sorcerer after sending their grandpa to the shadow realm" +
                        "\n  The Dark Magician Girl's purpose is to send their enemies to the shadow realm, where they will spend their time in pain eternity" +
                        "\n If the Dark Magician Girl is unable to send someone to the shadow realm in one day, they will stay in the shadow realm in one day" +
                        "\n When the Dark Magician Girl arrives back to the real world, their sanity will drop and will need to roll a 10 or higher for actions"+
                        "\n Dark Magician Girl has 3 magic powers: Magic Cylinder, Magic Pigeons, and Summoning their former Master" +
                        "\n Magic Cylinder redirects her enemy's attack right back at them" +
                        "\n Magic Pigeons turn their enemy into pigeons, making them weaker and easier to attack" +
                        "\n Summoning her Master allows them to call their Master and let their Master deal 2x damage onto the enemy, then the master disappears");
                System.out.println(Name[i] + ", " + charac);
            }
            else if (j==6)
            {
                charac = "The Spotify";
                System.out.println("You have selected Spotify, Bard" +
                        "\n Wanna Break from the ads? If you get someone to join Spotify Premium, you get 1000 money in your pocket" +
                        "\n However, If you are unable to have someone join Spotify Premium, You have to wait 2 unskippable ads draining your energy and stamina by 10 points" +
                        "\n Spotify has an item called Radio, allowing it to blast music to everyone in a 20 radius range." +
                        "\n In this range, your Spotify premium members gain buffs on their attacks and defense and anyone who are not members" +
                        "\n loses speed by 2 points" +
                        "\n In order for someone to become a member, they must pay 1000 money.");
                System.out.println(Name[i] + ", " + charac);
            }
            else if(j==7)
            {
                charac = "The Coochie Man";
                System.out.println("You have selected The Coochie Man, Rogue" +
                        "\n living in a gangSTAR paradise" +
                        "\n Your origin comes from a long term gang where you have stolen their treasure and everyone in the that gang is out to get you" +
                        "\n The treasure is the COOCHIE FOrMULA," +
                        "\n Once injected, you have the power to change an event since you are built different" +
                        "\n However, when using this treasure, one member of the gang will come and attack you for everytime you use the treasure's power" +
                        "\n Your purpose is to steal other people's items so that you can avoid being ambushed by members of your old gang" +
                        "\n By stealing other people's items, you can make a trojan horse gift that will seem like it is the COOCHie formula" +
                        "\n If you do not use the formula once per day, a gang member will deal you damage equal to half your HP and take back the formula permanently" +
                        "\n If you don't have the formula in your possession, then a gang member will appear each tim you have to make a choice or in battle" +
                        "\n At the end of each day or when you rest, a gang member will steal an item from you permanently" +
                        "\n you can only carry 2 items" +
                        "\n As a rogue, you wield the COOCHIE formula that can be used once per day." +
                        "\n Your power does not deal any physical damage but bends reality to your will" +
                        "\n This power is limited by your own imagination and whatever the DM is cool with" +
                        "\n An Example since this power is hella vague: You can revive someone or just say ''no u'' and uno reverse their effects" +
                        "\n Depending on what the DM says, you may need to roll for that action you so desire" +
                        "\n Your second ability is called, Mr.Steal yo gurl" +
                        "\n You can target one person and steal their item and if they want their item back, they must fight you in a duel of your picking" +
                        "\n Gang Member stats: HP: 15 Atk: 5  Def: 2  SPD: 5 " );
                System.out.println(Name[i] + ", " + charac);
            }
            else if (j==8)
            {
                charac = "Daddy Sasageyo";
                System.out.println("You have selected Daddy Sasageyo, Titan" +
                        "\n KEEP PUSHING FORWARD WITH ALL YOUR HEART!!!" +
                        "\n Ruler among humans, titans are known for their big dick energy" +
                        "\n Daddy Sasageyo use to rule over humans until one human has put him into a long state of coma" +
                        "\n after sleeping for thousands of centuries, You force yourself to wake up with the help of the driving force of hatred you have for humans" +
                        "\n Because of this hate for humans, you made it your goal to destroy every last one of them" +
                        "\n Your purpose is to kill at least one being whether it be foe or ally in order to show you have big PP energy" +
                        "\n From developing a hatred for one species, you keep distance from other species as they may trick you the way the humans tricked you " +
                        "\n If you have not killed anyone by the end of the day, you will begin to shrink in power and size by half of whatever you had before" +
                        "\n Your powers is Brute Force. You hit really hard. You always deal 50 damage but after attacking you can't attack in that battle" +
                        "\n since your body is still recovering from when you were still asleep." +
                        "\n You will begin to move after one whole turn has passed since you have attacked");
                System.out.println(Name[i] + ", " + charac);
            }
            else if(j==9)
            {
                charac = "School Shooter";
                System.out.println("You have selected School Shooter, Ranger" +
                        "\n The origin of School Shooter is that they were once a simping to a girl but that girl did not give back the same energy and" +
                        "\n He began to shoot up the school because it reminded of how cringe he was " +
                        "\n Whenever you're in battle, the song, Pumped up Kids begins to play "+
                        "\n Because of this, you do not need to pay Spotify to get his buffs" +
                        "\n Your purpose is to shoot up a female since females hurt your feelings" +
                        "\n If you don't kill a female, you will become a girl and shoot yourself in the head" +
                        "\n You wield two guns: one gun is an AK-47 that deals damage depending on your roll and luck" +
                        "\n The other gun is called Heads or Tails that never misses" +
                        "\n You target one person with this gun and flip a coin, Heads they give you heads, buffs your attack by 5 points," +
                        " tails, the target gives you anal and raises your luck by 1 point");
                System.out.println(Name[i] + ", " + charac);
            }
            else if(j==10)
            {
                charac = "Goku";
                System.out.println("You have selected Goku, The Martial Artist" +
                        "\n It's okay guys im not racist anymo-." +
                        "\n im just kidding im even more racist." +
                        "\n Im going even  Beyond racist" +
                        "\n I've done it, I've Reached transcendent racism" +
                        "\n But this... ARGH! Is to go Even Beyond Racist!" +
                        "\n I've did it, I have gone Ultra racist" +
                        "\n Yes, Goku powers up based on how racist he is or others are" +
                        "\n Goku has 5 forms: " +
                        "\n Normal" +
                        "\n Racist" +
                        "\n Super Racist" +
                        "\n Transcended Racist" +
                        "\n Ultra Racist" +
                        "\n each time Goku powers up to a new form, his power multiplies by 2, making his stats go up twice" +
                        "\n Your purpose as Goku is to not lose a battle or die. You must do anything to win" +
                        "\n Whenever someone is being mean to someone on your team, you have a chance to go up one form by rolling a dice" +
                        "\n Dices are determined by whatever the DM say you need to roll" +
                        "\n If you lose any battle or duel, you have to commit Sepuku");
                System.out.println(Name[i] + ", " + charac);
            }



        }




        public void DiceOption()
        {
            Scanner myobj = new Scanner(System.in);
            Random rand = new Random();
            int D1 = (int)(Math.random()*4)+1;
            int D2 = rand.nextInt(6 + 1);
            int D3 = rand.nextInt(12 + 1);
            int D4 = rand.nextInt(20 + 1);





            System.out.println( "Which Dice?" + "\n");
            System.out.println(" 4-Dice | 6-Dice | 12-Dice | 20-Dice \n");
            System.out.println( "Type either, '4', '6', '12', '20' \n" );
            int Dopt = myobj.nextByte();

            if (Dopt == 4)
            {
                System.out.println( "Roll Dice \n");
                System.out.println("Damage being dealt is " + D1 + "\n");
            }
            else if (Dopt == 6)
            {
                System.out.println( "Roll Dice \n");
                System.out.println("Damage being dealt is " + D2 + "\n");
            }
            else if (Dopt == 12)
            {
                System.out.println( "Roll Dice \n");
                System.out.println("Damage being dealt is " + D3 + "\n");
            }
            else if (Dopt == 20)
            {
                System.out.println( "Roll Dice \n");
                System.out.println("Damage being dealt is " + D4 + "\n");
            }

        }

        public void Stats()
        {
            switch (charac){
                case "The Jaymal":
                    System.out.println("\nLife Points: 10\n" +
                            "ATK: 0\n" +
                            "Body Level: 15\n" +
                            "Evasive: +3\n" +
                            "Smol PP: +5\n" +
                            "Chinese Proverb: +1\n" +
                            "------------------------\n" +
                            "Karen:\n" +
                            "Life Points: 5\n" +
                            "ATK: 0\n" +
                            "Body Level: 5\n" +
                            "Evasive: +10\n" +
                            "Fucking Liar: +5");
                    break;
                case "The Ice Pack Nurse":
                    System.out.println("\n Life Points: 10 " +
                            "ATK: 0\n" +
                            "Body Level: 7\n" +
                            "Evasive: +2\n" +
                            "Ice Pack: +5\n" +
                            "Jedi Mind Trick: +3");
                    break;
                case "The Barbie":
                    System.out.println("\n Life Points: 10\n" +
                            "ATK: + 4\n" +
                            "Body Level: 8\n" +
                            "Evasive: +1\n" +
                            "Doin' It To 'Em: +3\n" +
                            "Smol PP: +5");
                    break;
                case "The White Simp":
                    System.out.println("\n Life Points: 10\n" +
                            "ATK: +5\n" +
                            "Body Level: +1\n" +
                            "Evasive: 0\n" +
                            "Neck Beard: +3\n" +
                            "Doin' It To 'Em: +5");
                    break;
                case "The Dark Magician Girl":
                    System.out.println("\n Life Points: 10:\n" +
                            "ATK: +4\n" +
                            "Body Level: 6\n" +
                            "Evasive: +4\n" +
                            "Neck Beard: +4\n" +
                            "Oscar Winner: +3 ");
                    break;

            }

           // System.out.println("CHar stats");
            //Display the player name + Hp etc..
            //Players are allowed to increment their numbers
            //Hp: + or -
            // Atk: points + or -
            // Def: points + or -
            // Would be cool to do that and it is possible but, i think im just going to show their general stats instead
            // Atm still coming up with the stats


        }

        public void Items()
        {
            switch (charac) {
                case "The Jaymal":
                    System.out.println("\n No Items \n");
                    break;
                case "The Ice Pack Nurse":
                    System.out.println("\n 1 Ice Pack \n" +
                            "1 Syringe - take blood of the enemy drain their hp by whatever you roll");
                    break;
                case "The Barbie":
                    System.out.println("\n Plastic Club- target hit by club gets a plastic counter. T" +
                            "\n Two counters will make the target completely plastic.");
                    break;
                case"The White Simp":
                    System.out.println("\n Fedora" +
                            "\n Cheap Katana from ebay- Will break if used more than 3 times");
                    break;
                case "The Dark Magician Girl":
                    System.out.println("\n Laser Pointer Wand" +
                            "+ \n Cell Phone - To call her Teacher for Help");
                    break;


            }
            // Max 3 items they can hold
            // working on this atm, trying to figure out what each character holds
        }

        public void Rest()
        {
            System.out.println("Sleep Time! HaHa Stinky!");
            // everything is reset to normal
            // prolly not needed no more tho

        }

        public void Sepuku()
        {
            System.out.println("I guess you dead. GG no re");
            // Game over
            System.exit(0);
        }




    }

    public static void main(String[] args) {
        Scanner myobj = new Scanner(System.in);
        Menu menu = new Menu();

        menu.intro();



        System.out.println("What Do You Want To Do? \n");
        System.out.println("| Roll Dice | Stats | Items | Rest | Commit Sepuku | \n");
        String choice = myobj.nextLine();

        while (choice != "poopStain") {
            switch (choice) {
                case "Roll Dice":
                    menu.DiceOption();
                    break;

                case "Stats":
                    menu.Stats();


                    break;

                case "Items":
                    menu.Items();
                    break;

                case "Rest":
                    menu.Rest();
                    break;

                case "Commit Sepuku":
                    menu.Sepuku();
                    break;

                default:
                    System.out.println("Type your choice correctly stinky poopoo brain ");

            }
            System.out.println("What Do You Want To Do? \n");
            System.out.println("| Roll Dice | Stats | Items | Rest | Commit Sepuku | \n");
            choice = myobj.nextLine();


        }
    }

}