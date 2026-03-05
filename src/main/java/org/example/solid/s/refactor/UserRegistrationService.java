package org.example.solid.s.refactor;

public class UserRegistrationService {

    private final UserValidator validator;
    private final UserStore store;
    private final UserRepository repository;
    private final UserNotifier notifier;

    public UserRegistrationService(
            UserValidator validator,
            UserStore store,
            UserRepository repository,
            UserNotifier notifier
    ) {
        this.validator = validator;
        this.store = store;
        this.repository = repository;
        this.notifier = notifier;
    }

    public void register(String username, String email) {
        if (!validator.isValidUsername(username)) {
            throw new IllegalArgumentException("Invalid username");
        }
        if (!validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email");
        }

        store.add(username);
        repository.save(username);
        notifier.notify(username, "Welcome!");
    }
}