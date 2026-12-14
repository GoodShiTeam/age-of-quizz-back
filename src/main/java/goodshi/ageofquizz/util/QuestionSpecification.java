package goodshi.ageofquizz.util;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import goodshi.ageofquizz.entity.Question;

public class QuestionSpecification {

	/** Questions de l'un des thèmes donnés ; liste vide ou null = tous les thèmes. */
	public static Specification<Question> hasAnyOfThemes(List<Question.QuestionTheme> themes) {
		return (root, query, cb) -> themes == null || themes.isEmpty() ? cb.conjunction()
				: root.get("theme").in(themes);
	}

	/** Les questions sans thème ne sont pas écartées. */
	public static Specification<Question> hasNoneOfThemes(List<Question.QuestionTheme> themes) {
		return (root, query, cb) -> themes == null || themes.isEmpty() ? cb.conjunction()
				: cb.or(cb.isNull(root.get("theme")), cb.not(root.get("theme").in(themes)));
	}

	public static Specification<Question> hasCivilisation(Question.QuestionCivilisation civilisation) {
		return (root, query, cb) -> civilisation == null ? cb.conjunction()
				: cb.equal(root.get("civilisation"), civilisation);
	}

	public static Specification<Question> hasBuilding(Question.QuestionBuilding building) {
		return (root, query, cb) -> building == null ? cb.conjunction() : cb.equal(root.get("building"), building);
	}

	public static Specification<Question> hasAuthor(String authorUsername) {
		return (root, query, cb) -> authorUsername == null || authorUsername.isBlank() ? cb.conjunction()
				: cb.equal(root.join("author").get("username"), authorUsername);
	}

	public static Specification<Question> isStatus(Question.QuestionStatus status) {
		return (root, query, cb) -> status == null ? cb.conjunction() : cb.equal(root.get("status"), status);
	}
}
