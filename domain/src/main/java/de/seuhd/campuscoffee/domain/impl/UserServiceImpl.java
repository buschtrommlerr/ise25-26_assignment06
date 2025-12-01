package de.seuhd.campuscoffee.domain.impl;

import de.seuhd.campuscoffee.domain.model.User;
import de.seuhd.campuscoffee.domain.ports.UserDataService;
import de.seuhd.campuscoffee.domain.ports.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.jspecify.annotations.NonNull;

import java.util.List;



@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    // TODO: Implement user service

    private final UserDataService userDataService;

    @Override
    public void clear() {
        log.warn("Clearing all users");
        userDataService.clear();
    }

    @Override
    public @NonNull List<User> getAll() {
        log.debug("Retrieving all Users");
        return userDataService.getAll();
    }

    @Override
    public @NonNull User getById(@NonNull Long id) {
        log.debug("Retrieving user by ID: {}", id);
        return userDataService.getById(id);
    }

    @Override
    public @NonNull User getByLoginName(@NonNull String name) {
        log.debug("Retrieving user by login name: {}", name);
        return userDataService.getByLoginName(name);
    }

    @Override
    public @NonNull User upsert(@NonNull User user) {
        if(user.id() == null) {
            // creating user
            log.info("Creating user: {}", user);
        } else {
            //updating user
            log.info("Updating user: {}", user);
        }
        return userDataService.upsert(user);
    }

    @Override
    public void delete(@NonNull Long id) {
        log.info("Deleting user by ID: {}", id);
        userDataService.delete(id);
        log.info("Deleted user by ID: {}", id);
    }

}
