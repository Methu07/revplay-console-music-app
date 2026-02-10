package com.revplay.service;

import com.revplay.dao.UserDAO;
import com.revplay.dao.ArtistDAO;
import com.revplay.model.Artist;
import com.revplay.model.UserType;
import com.revplay.util.PasswordUtil;
import com.revplay.util.ValidationUtil;

public class AuthService {

	private UserDAO userDAO = new UserDAO();
	private ArtistDAO artistDAO = new ArtistDAO();

	public void register(UserType type, String name, String email,
			String password, String bio, String genre,String instagramLink, String youtubeLink,
			String securityQuestion, String securityAnswer) {

		email = email.trim().toLowerCase();
    	password = password.trim();

		if (!ValidationUtil.isValidEmail(email)) {
			System.out.println("❌ Invalid email format!");
			return;
		}

		if (!ValidationUtil.isStrongPassword(password)) {
			System.out.println("❌ Weak password!");
			System.out.println("Password must contain uppercase, lowercase, digit & min 8 chars");
			return;
		}

		String hashedPassword = PasswordUtil.hashPassword(password);

		if (type == UserType.USER) {
			userDAO.registerUser(
					name,
					email,
					hashedPassword,
					securityQuestion,
					securityAnswer
					);
			System.out.println("✅ User registration successful!");
		} 
		else {
			Artist artist = new Artist();
			artist.setArtistName(name);
			artist.setEmail(email);
			artist.setPassword(hashedPassword);
			artist.setBio(bio);
			artist.setGenre(genre);
			artist.setInstagramLink(instagramLink);
	        artist.setYoutubeLink(youtubeLink);
			artist.setSecurityQuestion(securityQuestion);
			artist.setSecurityAnswer(securityAnswer);

			artistDAO.registerArtist(artist);
			//System.out.println("✅ Artist registration successful!");
		}
	}



	public Integer login(UserType type, String email, String password) {
		String hashedPassword = PasswordUtil.hashPassword(password);
		email = email.trim().toLowerCase();
    	password = password.trim();

		if (type == UserType.USER) {
			return userDAO.loginUser(email, hashedPassword);
		} else {
			return artistDAO.loginArtist(email, hashedPassword);
		}
	}
	public String getSecurityQuestion(UserType type, String email) {
		if (type == UserType.USER) {
			return userDAO.getSecurityQuestionByEmail(email);
		} else {
			return artistDAO.getSecurityQuestionByEmail(email);
		}
	}
	public boolean verifySecurityAnswer(UserType type, String email, String answer) {

		if (type == UserType.USER) {
			return userDAO.verifySecurityAnswer(email, answer);
		} else {
			return artistDAO.verifySecurityAnswer(email, answer);
		}
	}
	public void resetPassword(UserType type, String email, String newPassword) {
		String hashedPassword = PasswordUtil.hashPassword(newPassword);

		if (type == UserType.USER) {
			userDAO.resetPassword(email, hashedPassword);
		} else {
			artistDAO.resetPassword(email, hashedPassword);
		}
	}
}
