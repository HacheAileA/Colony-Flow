package com.hs.error;

import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.logging.Logger;

public abstract class Try<R> {

	// ==================== ATTRIBUTS ==================== //

	private static final Logger LOGGER = Logger.getLogger(Try.class.getName());

	// ================== CONSTRUCTEURS ================== //

	// ==================== ACCESSEURS =================== //

	// ==================== METHODES ===================== //
	 
	public static <R> Success<R> success(R result) {
		return new Success<R>(result);
	}

	public static <R> Failure<R> failure(Throwable error) {
		LOGGER.severe(error.getMessage());
		return new Failure<R>(error);
	}

	public static <R> Try<R> of(Callable<R> block) {
		try {
			return Try.success(block.call());
		} catch (Exception e) {
			return Try.failure(e);
		}
	}

	public abstract boolean isSuccess();

	public abstract R get();

	public abstract Throwable getError();

	public abstract void tryCatch(Consumer<R> onSuccess, Consumer<Throwable> onFailure);

	public abstract <U> Try<U> map(Function<R, U> onSuccess);

	public abstract <U> Try<U> flatMap(Function<R, Try<U>> onSuccess);

	// =============== METHODES REDEFINIES =============== //
}
