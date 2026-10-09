package com.estat.web.animal.management.service.service;

import com.estat.web.animal.management.service.model.dto.request.BullRequestDto;
import com.estat.web.animal.management.service.model.entity.BullEntity;
import com.estat.web.animal.management.service.model.mapper.BullMapper;
import com.estat.web.animal.management.service.model.mapper.BullMapperImpl;
import com.estat.web.animal.management.service.model.repository.BullEntityRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.util.UUID;
import java.util.stream.Stream;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringJUnitConfig(classes = BullServiceTest.BullServiceTestContext.class)
class BullServiceTest {

    private static final String ID = "9887c0fd-2cd7-48da-9888-58a41c78d68e";
    private static final String BULL_NAME = "BULL_NAME";
    private static final String BULL_NUMBER = "BULL_NUMBER";

    @Autowired
    private BullService bullService;

    @Autowired
    private BullEntityRepository bullEntityRepository;

    public static Stream<Arguments> testSaveArgs() {
        var bullCreateDto = new BullRequestDto(BULL_NAME, BULL_NUMBER);

        var expectedEntity = new BullEntity();
        expectedEntity.setId(UUID.fromString(ID));
        expectedEntity.setName(BULL_NAME);
        expectedEntity.setNumber(BULL_NUMBER);

        return Stream.of(
                Arguments.of(bullCreateDto, expectedEntity)
        );
    }

    @TestConfiguration
    static class BullServiceTestContext {

        @Bean
        public BullMapper bullMapper() {
            return new BullMapperImpl();
        }

        @Bean
        public BullEntityRepository bullEntityRepository() {
            return Mockito.mock(BullEntityRepository.class);
        }

        @Bean
        public BullService bullService(BullMapper bullMapper, BullEntityRepository bullEntityRepository) {
            return new BullService(bullEntityRepository, bullMapper);
        }
    }

    @ParameterizedTest
    @MethodSource("testSaveArgs")
    void testSave(BullRequestDto bullRequestDto, BullEntity expectedEntity) {
        ArgumentCaptor<BullEntity> bullEntityCaptor = ArgumentCaptor.forClass(BullEntity.class);
        when(bullEntityRepository.save(any(BullEntity.class))).thenAnswer(invocationOnMock ->
                switch (invocationOnMock.getArgument(0)) {
                    case BullEntity bullEntity -> {
                            bullEntity.setId(UUID.fromString(ID));
                            yield bullEntity;
                        }
                        default -> invocationOnMock;
                    }
        );
        //when
        bullService.save(bullRequestDto);
        //then
        verify(bullEntityRepository).save(bullEntityCaptor.capture());
        BullEntity actualEntity = bullEntityCaptor.getValue();
        Assertions.assertThat(actualEntity).isEqualTo(expectedEntity);
    }

    @Test
    void get() {
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
    }
}