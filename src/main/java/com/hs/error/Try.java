package com.hs.error;

import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.logging.Logger;

/**
 * Classe Try permettant de gérer les exceptions.
 * 
 * @param <R> Type de retour
 * 
 * @since 0.2
 * 
 * @version 0.2
 */
public abstract class Try<R> {

	// ==================== ATTRIBUTS ==================== //

	/** Logger de la classe */private static final Logger LOGGER = Logger.getLogger(Try.class.getName());

	// ================== CONSTRUCTEURS ================== //

	/**
	 * Fabrique statique d'un Success.
	 * 
	 * @param <R> 		Type de retour
	 * @param result	Valeur de retour
	 * 
	 * @return Success
	 * 
	 * @since 0.2
	 */
	public static <R> Success<R> success(R result) {
		return new Success<R>(result);
	}

	/**
	 * Fabrique statique d'un Success.
	 * 
	 * @param <R> 		Type de retour
	 * @param error 	Erreur enregistrée
	 * 
	 * @return Failure
	 * 
	 * @since 0.2
	 */
	public static <R> Failure<R> failure(Throwable error) {
		LOGGER.severe(error.getMessage());
		return new Failure<R>(error);
	}

	// ==================== ACCESSEURS =================== //

	// ==================== METHODES ===================== //

	/**
	 * Méthode pour exécuter des instructions et récupérer le résultat.
	 * 
	 * @param <R> 	Type de retour
	 * @param block Instructions à exécuter
	 * 
	 * @return Success ou Failure
	 * 
	 * @since 0.2
	 */
	public static <R> Try<R> of(Callable<R> block) {
		try {
			return Try.success(block.call());
		} catch (Exception e) {
			return Try.failure(e);
		}
	}

	/**
	 * Méthode pour récupérer le résultat du récepteur.
	 * 
	 * @return True si succès, false sinon
	 * 
	 * @since 0.2
	 */
	public abstract boolean isSuccess();

	/**
	 * Méthode pour retourner le résultat du calcul si applicable.
	 * 
	 * @return Résultat du calcul ou IllegalStateException
	 * 
	 * @since 0.2
	 */
	public abstract R get();

	/**
	 * Méthode pour retourner l'erreur enregistrée si applicable.
	 * 
	 * @return Erreur enregistrée ou IllegalStateException
	 * 
	 * @since 0.2
	 */
	public abstract Throwable getError();

	/**
	 * Méthode pour exécuter une fonction en fonction du cas.
	 * 
	 * @param onSuccess Fonction en cas de succès
	 * @param onFailure Fonction en cas d'erreur
	 * 
	 * @since 0.2
	 */
	public abstract void tryCatch(Consumer<R> onSuccess, Consumer<Throwable> onFailure);

	/**
	 * Méthode pour exécuter une fonction et retourner le résultat.
	 * 
	 * @param <U> 		Type de retour
	 * @param onSuccess Fonction en cas de succès
	 * 
	 * @return Nouveau résultat
	 * 
	 * @since 0.2
	 */
	public abstract <U> Try<U> map(Function<R, U> onSuccess);

	/**
	 * Méthode pour exécuter une fonction et retourner le résultat.
	 * 
	 * @param <U> 		Type de retour
	 * @param onSuccess Fonction en cas de succès
	 * 
	 * @return Nouveau résultat
	 * 
	 * @since 0.2
	 */
	public abstract <U> Try<U> flatMap(Function<R, Try<U>> onSuccess);

	// =============== METHODES REDEFINIES =============== //
}
