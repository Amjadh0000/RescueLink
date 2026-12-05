package rescuelink;
import rescuelink.services.RescueService;
import rescuelink.ui.MainMenu;
public class Main {
    public static void main(String[] args){RescueService service=new RescueService();service.seed();new MainMenu(service).run();}
}
