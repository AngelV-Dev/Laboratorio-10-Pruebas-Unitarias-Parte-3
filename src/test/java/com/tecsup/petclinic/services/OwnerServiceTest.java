package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Owner;
import com.tecsup.petclinic.exception.OwnerNotFoundException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;

@SpringBootTest
public class OwnerServiceTest {

    @Autowired
    private OwnerService ownerService;

    @Test
    public void testFindOwnerById() {

        long ID = 1;

        try {
            Owner owner = ownerService.findById(ID);
            assertThat(owner.getId(), is(ID));
        } catch (OwnerNotFoundException e) {
            assertThat(false, is(true));
        }
    }

    @Test
    public void testFindOwnerByLastName() {

        String LASTNAME = "Perez";

        List<Owner> owners =
                ownerService.findByLastName(LASTNAME);

        assertThat(owners.size(), is(2));
    }

    @Test
    public void testCreateOwner() {

        Owner owner = new Owner(
                "Mario",
                "Gomez",
                "Tacna",
                "999888777"
        );

        Owner created = ownerService.create(owner);

        assertThat(created.getId(), notNullValue());
    }

    @Test
    public void testUpdateOwner() {

        Owner owner = new Owner(
                "Juan",
                "Torres",
                "Puno",
                "111222333"
        );

        Owner created = ownerService.create(owner);

        created.setCity("Moquegua");

        Owner updated =
                ownerService.update(created);

        assertThat(updated.getCity(),
                is("Moquegua"));
    }

    @Test
    public void testDeleteOwner() {

        Owner owner = new Owner(
                "Pedro",
                "Rojas",
                "Lima",
                "999000111"
        );

        owner = ownerService.create(owner);

        try {

            ownerService.delete(owner.getId());

            try {
                ownerService.findById(owner.getId());
                assertThat(true, is(false));

            } catch (OwnerNotFoundException e) {
                assertThat(true, is(true));
            }

        } catch (OwnerNotFoundException e) {
            assertThat(false, is(true));
        }
    }
}