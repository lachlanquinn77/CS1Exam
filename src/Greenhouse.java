public class Greenhouse {
    public String name;
    public boolean sprinklersOn;
    public int numberOfFlowers;
    public int randomInt;
    public double randomNum;

    public static void main(String[] args) {
        Greenhouse greenhouse = new Greenhouse();
    }

    public Greenhouse(){
        System.out.println("Hello World! Good luck on your exam!");
        name = "Planting Parameters at the CSG";
        sprinklersOn = true;
        numberOfFlowers = 31;
        System.out.println("Welcome to " + name + "! It is " + sprinklersOn + " that we are watering plants right now. We have " + numberOfFlowers + " flowers");
        numberOfFlowers = 67;
        System.out.println("Welcome to " + name + "! It is " + sprinklersOn + " that we are watering plants right now. We have " + numberOfFlowers + " flowers");
        randomReplant();
        veggieOfTheDay("Carrots");
        countFlowers();
        changeTemperature();

        Plant kimPlant = new Plant(3, "orange", true);
        System.out.println("Kims Plant:");
        kimPlant.printInfo();

        System.out.println();

        Plant myPlant = new Plant(8, "blue", false);
        System.out.println("My Plant:");
        myPlant.printInfo();

        starTriangle(3);
        perimeterTrinagle(3);
    }

    public void randomReplant(){
        randomInt = (int)(Math.random()*16);
        System.out.println("We are replanting " + randomInt + " vegetables today!");
    }

    public void veggieOfTheDay(String veggie){
        System.out.println("Today's chosen veggie is " + veggie);
    }

    public void countFlowers(){
        for (int x = 2; x<=6; x++){
            System.out.println(x);
        }
        System.out.println();
        for (int x = 20; x<=110; x=x+30){
            System.out.println(x);
        }
        System.out.println();
        for (int x = 8; x>=0; x--){
            System.out.print(x + ", ");
        }
        System.out.println();
    }

    public void changeTemperature(){
        randomNum = (Math.random());
        if(randomNum < 0.25){
            System.out.println("The temperature has decreased by 2 degrees");
        }
        else if(randomNum < 0.5){
            System.out.println("The temperature has decreased by 1 degree");
        }
        else if(randomNum < 0.75){
            System.out.println("The temperature has increased by 1 degree");
        }
        else{
            System.out.println("The temperature has increased by 2 degrees");
        }
    }

    public void starTriangle(int size){
        System.out.println("*");
    }

    public void perimeterTrinagle(int size){
        System.out.println("*");
    }
}
