import application.NavigationService;
import config.CompositionRoot;
import domain.Route;

public class Main {
    public static void main(String[] args) {
        NavigationService navigation = CompositionRoot.createNavigationService();

        Route route = navigation.createDeliveryRoute("Hyderabad Delivery Hub", 12.5);
        System.out.println("\n--- ROUTE DETAILS ---");
        route.displayRoute();
    }
}
