package com.tomato.live.user;

import com.tomato.live.customer.entity.Customer;
import com.tomato.live.customer.repository.CustomerRepository;
import com.tomato.live.restaurant.entity.Restaurant;
import com.tomato.live.restaurant.repository.RestaurantRepository;
import com.tomato.live.rider.entity.Rider;
import com.tomato.live.rider.entity.RiderAvailabilityStatus;
import com.tomato.live.rider.repository.RiderRepository;
import com.tomato.live.user.entity.User;
import com.tomato.live.user.entity.UserRole;
import com.tomato.live.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserProfileRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private RiderRepository riderRepository;

    @Test
    void shouldSaveAndFindUserByEmail() {
        User user = new User(
                "customer@test.com",
                "hashed-password",
                UserRole.CUSTOMER
        );

        userRepository.saveAndFlush(user);

        assertThat(userRepository.findByEmail("customer@test.com"))
                .isPresent();

        assertThat(userRepository.existsByEmail("customer@test.com"))
                .isTrue();
    }

    @Test
    void shouldSaveAndFindCustomerByUserId() {
        User user = userRepository.saveAndFlush(
                new User("customer2@test.com", "hashed-password", UserRole.CUSTOMER)
        );

        Customer customer = new Customer(user, "Test Customer", "9876543210");

        customerRepository.saveAndFlush(customer);

        assertThat(customerRepository.findByUserId(user.getId()))
                .isPresent();

        assertThat(customerRepository.findByPhone("9876543210"))
                .isPresent();
    }

    @Test
    void shouldSaveAndFindRestaurantByUserId() {
        User user = userRepository.saveAndFlush(
                new User("restaurant@test.com", "hashed-password", UserRole.RESTAURANT)
        );

        Restaurant restaurant = new Restaurant(
                user,
                "Test Restaurant",
                "Delhi",
                new BigDecimal("28.613900"),
                new BigDecimal("77.209000")
        );

        restaurantRepository.saveAndFlush(restaurant);

        assertThat(restaurantRepository.findByUserId(user.getId()))
                .isPresent();

        assertThat(restaurantRepository.existsByUserId(user.getId()))
                .isTrue();
    }

    @Test
    void shouldSaveAndFindRiderByAvailabilityStatus() {
        User user = userRepository.saveAndFlush(
                new User("rider@test.com", "hashed-password", UserRole.RIDER)
        );

        Rider rider = new Rider(user, "Test Rider", "9876543211", (short) 2);
        rider.markAvailable();

        riderRepository.saveAndFlush(rider);

        assertThat(riderRepository.findByUserId(user.getId()))
                .isPresent();

        assertThat(riderRepository.findAllByAvailabilityStatus(
                RiderAvailabilityStatus.AVAILABLE
        )).hasSize(1);
    }
}