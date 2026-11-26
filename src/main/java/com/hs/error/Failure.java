package com.hs.error;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Classe Failure permettant de savoir qu'il y a une erreur.
 * 
 * @param <R> Type de retour
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public class Failure<R> extends Try<R> {
	
	// ==================== ATTRIBUTS ==================== //

	/** Erreur de l'exécution */private final Throwable error;

	// ================== CONSTRUCTEURS ================== //

	/**
	 * Constructeur de Failure.
	 * 
	 * @param error Erreur enregistrée
	 * 
	 * @since 0.2
	 */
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
