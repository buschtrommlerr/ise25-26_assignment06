package de.seuhd.campuscoffee.tests.system;

import de.seuhd.campuscoffee.api.dtos.UserDto;
import de.seuhd.campuscoffee.domain.model.User;
import de.seuhd.campuscoffee.domain.tests.TestFixtures;
import org.junit.jupiter.api.Test;

import java.util.List;

import static de.seuhd.campuscoffee.tests.SystemTestUtils.Requests.userRequests;

public class UsersSystemTests extends AbstractSysTest {

    //TODO: Uncomment once user endpoint is implemented

    @Test
    void createUser() {
        User userToCreate = TestFixtures.getUserListForInsertion().getFirst();
        User createdUser = userDtoMapper.toDomain(userRequests.create(List.of(userDtoMapper.fromDomain(userToCreate))).getFirst());

        assertEqualsIgnoringIdAndTimestamps(createdUser, userToCreate);
    }

    //TODO: Add at least two additional tests for user operations

    @Test
    void getUserById() {
        User userToCreate = TestFixtures.getUserListForInsertion().getFirst();
        User createdUser = userDtoMapper.toDomain(userRequests.create(List.of(userDtoMapper.fromDomain(userToCreate))).getFirst());
        User userGotById = userDtoMapper.toDomain(userRequests.retrieveById(createdUser.id()));

        assertEqualsIgnoringTimestamps(createdUser, userGotById);
    }

    @Test
    void updateUser() {
        User originalUser = TestFixtures.getUserListForInsertion().getFirst();
        UserDto createdDtoUser = userRequests.create(List.of(userDtoMapper.fromDomain(originalUser))).getFirst();
        Long id = createdDtoUser.id();
        UserDto updatedDtoUser = new UserDto (
                id,
                createdDtoUser.createdAt(),
                createdDtoUser.updatedAt(),
                createdDtoUser.loginName(),
                "newemailaddr@gmail.com",
                createdDtoUser.firstName(),
                createdDtoUser.lastName()
        );
        User updatedUser = userDtoMapper.toDomain(userRequests.update(List.of(updatedDtoUser)).getFirst());

        assertEqualsIgnoringTimestamps(updatedUser, userDtoMapper.toDomain(updatedDtoUser));
    }

}