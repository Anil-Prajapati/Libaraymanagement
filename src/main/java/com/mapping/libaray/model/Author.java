package com.mapping.libaray.model;


import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="author")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Author {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="author_id")
	private int id;
	
	@Column(name="author_name")
	private String authorName;
	
	@Column(name="author_email")
	private String authorEmail;
	
	@ManyToOne
	@JoinColumn(name="books_id")
	@JsonBackReference
	private Books books;

	public Author(String authorName, String authorEmail, Books books) {
		super();
		this.authorName = authorName;
		this.authorEmail = authorEmail;
		this.books = books;
	}

	
	

}
