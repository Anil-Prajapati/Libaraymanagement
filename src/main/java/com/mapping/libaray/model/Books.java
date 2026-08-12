package com.mapping.libaray.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name="books")
@Setter
@Getter
@ToString
@NoArgsConstructor
public class Books {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="book_id")
	private int id;
	
	@Column(name="book_name")
	private String bookName;
	
	@Column(name="book_title")
	private String bookTitle;
	
	@Column(name="book_publication")
	private String bootPublication;
	
	@Column(name="book_edition")
	private String bookEdition;
	
	@Column(name="book_language")
	private String language;
	
	@ManyToOne
	@JoinColumn(name="student_id")
	@JsonBackReference
	private Student student;
	
	
	@OneToMany(mappedBy = "books", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JsonManagedReference
	private List<Author> authors;


	public Books(String bookName, String bookTitle, String bootPublication, String bookEdition, String language,
			Student student, List<Author> authors) {
		super();
		this.bookName = bookName;
		this.bookTitle = bookTitle;
		this.bootPublication = bootPublication;
		this.bookEdition = bookEdition;
		this.language = language;
		this.student = student;
		this.authors = authors;
	}

	
}
