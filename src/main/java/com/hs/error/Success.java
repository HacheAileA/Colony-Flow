package com.hs.error;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Classe Success permettant de savoir qu'il n'y a pas d'erreur.
 * 
 * @param <R> Type de retour
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public class Success<R> extends Try<R> {
	
	// ==================== ATTRIBUTS ==================== //

	/** Résultat de l'exécution */private final R result;

	// ================== CONSTRUCTEURS ================== //

	/**
	 * Constructeur de Success.
	 * 
	 * @param result Résultat de l'exécution.
	 * 
	 * @since 0.2
	 */
	protected Success(R result) {
		this.result = result;
	}

	// ==================== ACCESSEURS =================== //

	// ==================== METHODES ===================== //

	// =============== METHODES REDEFINIES =============== //

	@Override
	public boolean isSuccess() {
		return true;
	}

	@Override
	public R get() {
		return this.result;
	}

	@Override
	public Throwable getError() {
		throw new IllegalStateException("Aucune erreur");
	}

	@Override
	public void tryCatch(Consumer<R> onSuccess, Consumer<Throwable> onFailure) {
		onSuccess.accept(this.result);
	}

	@Override
	public <U> Try<U> map(Function<R, U> onSuccess) {
		try {
			return new Success<U>(onSuccess.apply(this.result));
		} catch (Exception e) {
			return new Failure<U>(e);
		}
	}

	@Override
	public <U> Try<U> flatMap(Function<R, Try<U>> onSuccess) {
		try {
			return onSuccess.apply(this.result);
		} catch (Exception e) {
			return new Failure<U>(e);
		}
	}
}
