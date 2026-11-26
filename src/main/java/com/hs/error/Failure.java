package com.hs.error;

import java.util.function.Consumer;
import java.util.function.Function;

public class Failure<R> extends Try<R> {
	
	// ==================== ATTRIBUTS ==================== //

	private final Throwable error;

	// ================== CONSTRUCTEURS ================== //

	protected Failure(Throwable error) {
		this.error = error;
	}

	// ==================== ACCESSEURS =================== //

	// ==================== METHODES ===================== //

	// =============== METHODES REDEFINIES =============== //

	@Override
	public boolean isSuccess() {
		return false;
	}

	@Override
	public R get() {
		throw new IllegalStateException(this.error);
	}

	@Override
	public Throwable getError() {
		return this.error;
	}

	@Override
	public void tryCatch(Consumer<R> onSuccess, Consumer<Throwable> onFailure) {
		onFailure.accept(this.error);
	}

	@Override
	public <U> Try<U> map(Function<R, U> onSuccess) {
		return new Failure<U>(this.error);
	}

	@Override
	public <U> Try<U> flatMap(Function<R, Try<U>> onSuccess) {
		return new Failure<U>(this.error);
	}
}
