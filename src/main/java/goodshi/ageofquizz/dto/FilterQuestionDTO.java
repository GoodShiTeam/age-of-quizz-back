package goodshi.ageofquizz.dto;

import java.util.List;

import goodshi.ageofquizz.entity.Question.QuestionBuilding;
import goodshi.ageofquizz.entity.Question.QuestionCivilisation;
import goodshi.ageofquizz.entity.Question.QuestionTheme;

public class FilterQuestionDTO {

	private QuestionBuilding building;
	private QuestionCivilisation civilisation;
	/** Thèmes retenus (l'un ou l'autre) ; null ou vide = tous les thèmes. */
	private List<QuestionTheme> themes;
	/** Pseudo de l'auteur des questions ; null = tous les auteurs. */
	private String authorUsername;
	/** Thèmes à écarter, y compris des questions aléatoires de complément. */
	private List<QuestionTheme> excludedThemes;
	private int numberOfQuestions;

	public QuestionBuilding getBuilding() {
		return building;
	}

	public void setBuilding(QuestionBuilding building) {
		this.building = building;
	}

	public QuestionCivilisation getCivilisation() {
		return civilisation;
	}

	public void setCivilisation(QuestionCivilisation civilisation) {
		this.civilisation = civilisation;
	}

	public List<QuestionTheme> getThemes() {
		return themes;
	}

	public void setThemes(List<QuestionTheme> themes) {
		this.themes = themes;
	}

	/**
	 * Ancien champ à thème unique, encore envoyé par un front pas à jour (cache
	 * navigateur) : équivaut à une liste d'un seul thème.
	 */
	public void setTheme(QuestionTheme theme) {
		if (theme != null && (themes == null || themes.isEmpty())) {
			this.themes = List.of(theme);
		}
	}

	public String getAuthorUsername() {
		return authorUsername;
	}

	public void setAuthorUsername(String authorUsername) {
		this.authorUsername = authorUsername;
	}

	public List<QuestionTheme> getExcludedThemes() {
		return excludedThemes;
	}

	public void setExcludedThemes(List<QuestionTheme> excludedThemes) {
		this.excludedThemes = excludedThemes;
	}

	public int getNumberOfQuestions() {
		return numberOfQuestions;
	}

	public void setNumberOfQuestions(int numberOfQuestions) {
		this.numberOfQuestions = numberOfQuestions;
	}

}
