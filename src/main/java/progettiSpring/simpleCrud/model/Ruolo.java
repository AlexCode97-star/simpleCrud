package progettiSpring.simpleCrud.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name="ruoli")
public class Ruolo {
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(length=30,nullable=false,unique=true)
	private String nomeRuolo;
	@OneToMany(mappedBy="ruolo", fetch=FetchType.LAZY)
	private List<Account> accounts;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNomeRuolo() {
		return nomeRuolo;
	}
	public void setNomeRuolo(String nomeRuolo) {
		this.nomeRuolo = nomeRuolo;
	}
	public List<Account> getAccounts() {
		return accounts;
	}
	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}
	
	
}
