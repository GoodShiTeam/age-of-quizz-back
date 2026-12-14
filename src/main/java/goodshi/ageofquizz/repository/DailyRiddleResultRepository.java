package goodshi.ageofquizz.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goodshi.ageofquizz.entity.DailyRiddleResult;
import goodshi.ageofquizz.entity.User;

public interface DailyRiddleResultRepository extends JpaRepository<DailyRiddleResult, Long> {

	Optional<DailyRiddleResult> findByUserAndDate(User user, LocalDate date);

	List<DailyRiddleResult> findByUserOrderByDateAsc(User user);

	/** Parties du jour dans ce statut, avec joueur et profil (classement du jour). */
	@Query("""
			SELECT r FROM DailyRiddleResult r
			JOIN FETCH r.user u
			LEFT JOIN FETCH u.userProfile
			WHERE r.date = :date AND r.status = :status
			""")
	List<DailyRiddleResult> findByDateAndStatusWithProfile(@Param("date") LocalDate date,
			@Param("status") DailyRiddleResult.Status status);

	/** Joueurs ayant au moins une énigme enregistrée, pour le classement. */
	@Query("SELECT DISTINCT r.user FROM DailyRiddleResult r")
	List<User> findDistinctUsers();
}
