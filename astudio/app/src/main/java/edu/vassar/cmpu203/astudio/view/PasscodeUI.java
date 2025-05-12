package edu.vassar.cmpu203.astudio.view;

/**
 * Interface for handling user interactions from the Passcode fragment.
 * Implemented by classes that respond to passcode submission and navigation actions.
 */
public interface PasscodeUI {

    /**
     * Called when the user submits a passcode.
     *
     * @param passcode The passcode entered by the user.
     */
    void onPasscodeSubmitted(String passcode);

    /**
     * Called when the user chooses to return to the welcome screen.
     */
    void onReturnToWelcomeFragment();
}
