import com.guidancepro.util.DatabaseUtil;
import com.guidancepro.view.MainDashboard;
import javax.swing.SwingUtilities;

/**
 * Main application class for GuidancePro.
 * Launches the GUI application.
 */
public class GuidanceProApp {
    public static void main(String[] args) {
        // Initialize database
        DatabaseUtil.initializeDatabase();

        // Launch GUI on EDT
        SwingUtilities.invokeLater(() -> {
            MainDashboard dashboard = new MainDashboard();
            dashboard.setVisible(true);
        });
    }
}
