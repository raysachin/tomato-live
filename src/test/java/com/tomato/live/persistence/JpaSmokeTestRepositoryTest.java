package com.tomato.live.persistence;

import com.tomato.live.persistence.entity.JpaSmokeTestEntity;
import com.tomato.live.persistence.repository.JpaSmokeTestRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class JpaSmokeTestRepositoryTest {

    @Autowired
    private JpaSmokeTestRepository repository;

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Test
    void shouldSaveAndRetrieveEntity() {

        // Arrange
        JpaSmokeTestEntity entity = new JpaSmokeTestEntity("Tomato Live");

        // Act
        JpaSmokeTestEntity savedEntity = repository.save(entity);

        // Assert
        assertThat(savedEntity.getId()).isNotNull();
        assertThat(savedEntity.getName()).isEqualTo("Tomato Live");

        JpaSmokeTestEntity retrievedEntity = repository
                .findById(savedEntity.getId())
                .orElseThrow();

        assertThat(retrievedEntity.getName()).isEqualTo("Tomato Live");
    }

    @Test
    void shouldRollbackTransactionWhenExceptionOccurs() {

        // Arrange
        TransactionTemplate transactionTemplate =
                new TransactionTemplate(transactionManager);

        transactionTemplate.setPropagationBehavior(
                TransactionDefinition.PROPAGATION_REQUIRES_NEW
        );

        // Act & Assert
        assertThatThrownBy(() ->
                transactionTemplate.execute(status -> {

                    repository.saveAndFlush(new JpaSmokeTestEntity("Rollback Test"));

                    throw new RuntimeException("Simulated failure");
                })
        ).isInstanceOf(RuntimeException.class)
                .hasMessage("Simulated failure");

        // Verify
        assertThat(repository.count()).isZero();
    }
}
