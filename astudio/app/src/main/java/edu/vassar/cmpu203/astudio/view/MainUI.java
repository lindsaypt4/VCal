package edu.vassar.cmpu203.astudio.view;

import android.view.LayoutInflater;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import edu.vassar.cmpu203.astudio.databinding.MainBinding;

/**
 * MainUI manages the root user interface of the application.
 * It sets up the root layout and handles fragment transitions within the app.
 */
public class MainUI {
    private final MainBinding binding;
    private final FragmentManager fmanager;

    /**
     * Constructs the MainUI, initializing view bindings and enabling edge-to-edge layout.
     *
     * @param factivity The activity that hosts this UI and manages fragments.
     */
    public MainUI(@NonNull FragmentActivity factivity) {
        this.binding = MainBinding.inflate(LayoutInflater.from(factivity));
        this.fmanager = factivity.getSupportFragmentManager();

        // Enables full-screen layout by removing default system UI padding
        EdgeToEdge.enable(factivity);
        ViewCompat.setOnApplyWindowInsetsListener(this.binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    /**
     * Displays the given fragment by replacing the current one in the fragment container.
     *
     * @param frag The fragment to display in the main content area.
     */
    public void displayFragment(@NonNull Fragment frag) {
        FragmentTransaction ftrans = this.fmanager.beginTransaction();
        ftrans.replace(this.binding.fragmentContainerView.getId(), frag);
        ftrans.commit();
    }

    /**
     * Returns the root view of this UI for use in setContentView().
     *
<<<<<<< HEAD
     * @return the screAen's root android view (widget)
=======
     * @return The root android view representing this UI.
>>>>>>> 7abe1f176e50bcc46b532304bfd219c1edaed5f3
     */
    @NonNull
    public View getRootView() {
        return this.binding.getRoot();
    }
}
