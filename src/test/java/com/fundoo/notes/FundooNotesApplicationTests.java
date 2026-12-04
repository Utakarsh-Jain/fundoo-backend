package com.fundoo.notes;

/*
 * Class Name  : FundooNotesApplicationTests
 * Description : Tests FundooNotesApplication behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.controller.NoteController;
import com.fundoo.notes.controller.UserController;
import com.fundoo.notes.service.TokenService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class FundooNotesApplicationTests {

	@Autowired
	private ApplicationContext applicationContext;

	// Verifies context loads.
	@Test
	void contextLoads() {
		assertNotNull(applicationContext);
	}

	// Verifies has spring boot application annotation.
	@Test
	void hasSpringBootApplicationAnnotation() {
		assertTrue(FundooNotesApplication.class.isAnnotationPresent(SpringBootApplication.class));
	}

	// Verifies registers controllers in application context.
	@Test
	void registersControllersInApplicationContext() {
		assertNotNull(applicationContext.getBean(NoteController.class));
		assertNotNull(applicationContext.getBean(UserController.class));
	}

	// Verifies registers security and token beans.
	@Test
	void registersSecurityAndTokenBeans() {
		assertNotNull(applicationContext.getBean(PasswordEncoder.class));
		assertNotNull(applicationContext.getBean(TokenService.class));
	}

	// Verifies application class has public main method.
	@Test
	void applicationClassHasPublicMainMethod() throws NoSuchMethodException {
		assertNotNull(FundooNotesApplication.class.getMethod("main", String[].class));
	}

}

