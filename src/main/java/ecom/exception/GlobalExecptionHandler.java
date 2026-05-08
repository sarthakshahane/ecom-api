package ecom.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExecptionHandler {
	// exception handler methods
	
//	@ExceptionHandler(NotFoundException.class)
//	public ResponseEntity<ErrorResponseDto> handleNotFound(NotFoundException ex, HttpServletRequest req)
//	{
//		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
//				ErrorResponseDto.faliure(HttpStatus.NOT_FOUND.value(), "NOT_FOUND", ex.getMessage()  , req)
//				);
//	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseDto> handleGeneralException(Exception ex){
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
				ErrorResponseDto.faliure(HttpStatus.INTERNAL_SERVER_ERROR.value(), "INTERNAL_SERVER_ERROR", ex.getMessage()  , null)
				);
	}
	
	
}
