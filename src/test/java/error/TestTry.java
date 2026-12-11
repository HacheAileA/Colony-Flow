package error;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import com.hs.error.Try;

public class TestTry {

	private Try<Integer> test1;
	private Try<Integer> test2;
	private Try<Boolean> test3;

	private static Try<Integer> divide(int a, int b) {
		return (b == 0)
				? Try.failure(new ArithmeticException())
				: Try.success(a / b);
	}

	@BeforeEach
	void setUp() {
		test1 = TestTry.divide(1, 0);
		test2 = TestTry.divide(50, 2);
		test3 = Try.of(() -> test1.isSuccess() || !test2.isSuccess());
	}

	@Test
	void testOf() {
		Try<Integer> test4 = Try.of(() -> 2 / 1);
		assertTrue(test4.isSuccess());

		Try<Integer> test5 = Try.of(() -> 2 / 0);
		assertFalse(test5.isSuccess());
	}

	@Test
	void testSuccess() {
		assertTrue(!test1.isSuccess());
		assertTrue(test2.isSuccess());
	}

	@Test
	void testGet() {
		assertThrows(IllegalStateException.class, () -> test1.get());
		assertEquals(25, test2.get());
		assertFalse(test3.get());
	}

	@Test
	void testGetError() {
		assertNotNull(test1.getError());
		assertThrows(IllegalStateException.class, () -> test2.getError());
		assertThrows(IllegalStateException.class, () -> test3.getError());
	}

	@Test
	void testTryCatch() {
		test1.tryCatch(
				result -> assertTrue(false, "Un échec ne doit pas appeler le bloc result"),
				error -> assertTrue(error instanceof ArithmeticException));

		test2.tryCatch(
				result -> assertEquals(25, result),
				error -> assertTrue(false, "Un succès ne doit pas appeler le bloc erreur"));

		test3.tryCatch(
				result -> assertEquals(false, result),
				error -> assertTrue(false, "Un succès ne doit pas appeler le bloc erreur"));
	}

	@Test
	void testMap() {
		Try<Integer> test4 = test2
				.map(x -> x + 12)
				.map(x -> 5 * x);
		assertEquals(185, test4.get());

		Try<Integer> test5 = Try.failure(new IOException());
		assertNotNull(test5.map(x -> x * 2).getError());

		Try<Integer> test6 = Try.success(10).map(x -> {
			throw new IllegalArgumentException();
		});
		assertEquals(IllegalArgumentException.class, test6.getError().getClass());
	}

	@Test
	void testFlatMap() {
		Try<Integer> test4 = test2
				.flatMap(x -> TestTry.divide(x, 9))
				.flatMap(x -> TestTry.divide(x, 2));
		assertEquals(1, test4.get());

		Try<Integer> test5 = Try.failure(new IOException());
		assertNotNull(test5.flatMap(x -> TestTry.divide(x, 2)).getError());

		Try<Integer> test6 = Try.success(10).flatMap(x -> {
			throw new IllegalArgumentException();
		});
		assertEquals(IllegalArgumentException.class, test6.getError().getClass());
	}
}
