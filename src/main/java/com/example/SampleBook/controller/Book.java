package com.example.SampleBook.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "booksapp")
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long id;

	@NotBlank(message = "タイトルを入力してください")//バリデーション
	@Column(length = 50, nullable = false)
	private String title;

	@NotBlank(message = "ジャンルを入力してください")
	@Column
	private String category;

	@NotNull(message = "価格を入力してください")
	@Min(value = 0, message = "価格は0以上で入力してください")
	@Column
	private Integer price;

	@NotNull(message = "在庫数を入力してください")
	@Min(value = 0, message = "在庫数は0以上で入力してください")
	@Column
	private Integer stock;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "register_date")//DBにはregister_dateなっているため
	private LocalDate registerDate;
	

	// getter・setter
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public LocalDate getRegisterDate() {
		return registerDate;
	}

	public void setRegisterDate(LocalDate registerDate) {
		this.registerDate = registerDate;
	}

}
