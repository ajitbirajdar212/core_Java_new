package inheritance;
class Baap
{
    float land = 10.5f;
    void property()
    {
        System.out.println("Having in Acres "+land);
    }
}
class Beta extends Baap
{
    float flat = 1f;
    void earning()
    {
        System.out.println("Having earned in 2025 "+flat);
    }
}
public class Property extends Beta {
    float scholer = 2300.5f;
    @Override
    void earning()
    {
        System.out.println("GrandChild earning is :"+scholer);
    }
    @Override
    void property()
    {
        super.property();
        System.out.println("Grandpa Having in Acres ");
    }
    public static void main(String[] args) {
        Property prt = new Property();
        System.out.println("Total property for child "+(prt.flat+ prt.land));
        prt.earning();
        prt.property();

    }
}
