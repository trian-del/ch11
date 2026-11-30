public class testPet {
    
    public static void main(String[] args) {
        VirtualPet mochi = new VirtualPet("Mochi");
        VirtualPet rex = new VirtualPet("Rex", 9, 9);
        mochi.feed();
        mochi.feed();
        mochi.feed();
        rex.play();
        rex.play();
        System.out.println(rex);
        System.out.println(mochi);
    }
}

