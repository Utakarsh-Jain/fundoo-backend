package com.fundoo.notes.dto.response;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime; import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : ApiErrorResponseDtoTest
 * Description : Verifies ApiErrorResponseDto constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class ApiErrorResponseDtoTest {
    // Stores constructor values.
    @Test void shouldCreateDtoWithConstructor(){ LocalDateTime now=LocalDateTime.now(); ApiErrorResponseDto dto=new ApiErrorResponseDto(now,400,"Bad Request","msg","/api",Map.of("f","e")); assertEquals(400,dto.getStatus()); assertEquals("Bad Request",dto.getError()); }
    /* Stores timestamp and path. */
    @Test void shouldStoreTimestampAndPath(){ LocalDateTime now=LocalDateTime.now(); ApiErrorResponseDto dto=new ApiErrorResponseDto(now,404,"Not Found","missing","/x",null); assertEquals(now,dto.getTimestamp()); assertEquals("/x",dto.getPath()); }
    // Setters update fields.
    @Test void shouldUpdateFieldsUsingSetters(){ ApiErrorResponseDto dto=new ApiErrorResponseDto(); dto.setStatus(500); dto.setMessage("boom"); dto.setError("Internal Server Error"); assertEquals(500,dto.getStatus()); assertEquals("boom",dto.getMessage()); }
    /* Stores validation errors. */
    @Test void shouldStoreValidationErrors(){ ApiErrorResponseDto dto=new ApiErrorResponseDto(); dto.setValidationErrors(Map.of("email","invalid")); assertEquals("invalid", dto.getValidationErrors().get("email")); }
    // Default constructor creates empty dto.
    @Test void shouldCreateEmptyDto(){ ApiErrorResponseDto dto=new ApiErrorResponseDto(); assertNull(dto.getMessage()); assertEquals(0,dto.getStatus()); } // inline: default status
}