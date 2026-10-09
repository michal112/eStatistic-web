package com.estat.web.animal.management.service.model.mapper;

import com.estat.web.animal.management.service.model.dto.request.BullRequestDto;
import com.estat.web.animal.management.service.model.dto.response.BullResponseDto;
import com.estat.web.animal.management.service.model.dto.BullUpdateDto;
import com.estat.web.animal.management.service.model.entity.BullEntity;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.util.UUID;
import java.util.stream.Stream;

@SpringJUnitConfig(BullMapperImpl.class)
class BullMapperTest {

    private static final String BULL_NAME = "NAME";
    private static final String BULL_UPDATED_NAME = "UPDATED_NAME";
    private static final String BULL_NUMBER = "028943209488";
    private static final String BULL_UPDATED_NUMBER = "028943209489";
    private static final String BULL_UUID = "73e9f932-df83-4e32-af85-ca5b339b95b7";

    @Autowired
    private BullMapper bullMapper;

    public static Stream<Arguments> testToDtoArgs() {
        var bullEntity = new BullEntity();
        bullEntity.setId(UUID.fromString(BULL_UUID));
        bullEntity.setName(BULL_NAME);
        bullEntity.setNumber(BULL_NUMBER);

        var bullDto = new BullResponseDto(BULL_UUID, BULL_NAME, BULL_NUMBER);
        return Stream.of(
                   Arguments.of(bullEntity, bullDto)
        );
    }

    public static Stream<Arguments> testToEntityArgs() {
        var bullEntity = new BullEntity();
        bullEntity.setName(BULL_NAME);
        bullEntity.setNumber(BULL_NUMBER);

        var bullDto = new BullRequestDto(BULL_NAME, BULL_NUMBER);
        return Stream.of(
                   Arguments.of(bullDto, bullEntity)
        );
    }

    public static Stream<Arguments> testUpdateBullArgs() {
        var bullEntity = new BullEntity();
        bullEntity.setName(BULL_NAME);
        bullEntity.setNumber(BULL_NUMBER);
        var updatedEntity = new BullEntity();
        updatedEntity.setName(BULL_UPDATED_NAME);
        updatedEntity.setNumber(BULL_UPDATED_NUMBER);

        var bullDto = new BullUpdateDto(BULL_UPDATED_NAME, BULL_UPDATED_NUMBER);
        return Stream.of(
                   Arguments.of(bullDto, bullEntity, updatedEntity)
        );
    }

    @ParameterizedTest
    @MethodSource("testToDtoArgs")
    void testToDto(BullEntity entity, BullResponseDto expected) {
        //when
        var actual = bullMapper.toDto(entity);
        //then
        Assertions.assertThat(actual).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("testToEntityArgs")
    void testToEntity(BullRequestDto bullDto, BullEntity expected) {
        //when
        var actual = bullMapper.toEntity(bullDto);
        //then
        Assertions.assertThat(actual).isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("testUpdateBullArgs")
    void testUpdateBull(BullUpdateDto bullDto, BullEntity bullEntity, BullEntity expected) {
        //when
        bullMapper.updateBull(bullDto, bullEntity);
        //then
        Assertions.assertThat(bullEntity).isEqualTo(expected);
    }
}