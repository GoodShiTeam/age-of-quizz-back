package goodshi.ageofquizz.dto;

import java.time.LocalDate;
import java.util.List;

/**
 * Classement de l'énigme du jour : les joueurs qui l'ont trouvée, par nombre
 * d'indices utilisés puis par durée de résolution.
 */
public record DailyRiddleRankingDTO(LocalDate date, int number, int totalHints, List<Entry> entries) {

	/**
	 * @param rank            ex aequo (mêmes indices, même durée) = même rang
	 * @param hintsUsed       indices affichés au moment de la bonne réponse
	 * @param attempts        propositions faites, bonne réponse comprise
	 * @param durationSeconds de la première ouverture de l'énigme à la bonne
	 *                        réponse ; null si inconnue (partie commencée avant
	 *                        le suivi du chrono)
	 */
	public record Entry(int rank, Long userProfileId, String pseudo, String avatar, int hintsUsed, int attempts,
			Long durationSeconds) {
	}
}
