package br.com.sistema.model;

public class Email {

	private Integer id;
	private String email, emailNFS;

	public Email() {
		this(null, null, null);
	}

	public Email(Integer id, String email, String emailNFS) {
		super();
		this.id = id;
		this.email = email;
		this.emailNFS = emailNFS;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getEmailNFS() {
		return emailNFS;
	}

	public void setEmailNFS(String emailNFS) {
		this.emailNFS = emailNFS;
	}

}
