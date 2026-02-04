public class Plant {
    public int numWeeksOld;
    public String color;
    public boolean isEdible;

    public Plant(int pnumWeeksOld, String pcolor, boolean pisEdible){
        numWeeksOld = pnumWeeksOld;
        color = pcolor;
        isEdible = pisEdible;
    }

    public void printInfo(){
        System.out.println("The plant is " + numWeeksOld + " weeks old.");
        System.out.println("It is the color " + color + ".");
        System.out.println("It is " + isEdible + " that the plant is edible.");
    }
}
