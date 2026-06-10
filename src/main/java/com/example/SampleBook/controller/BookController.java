package com.example.SampleBook.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.SampleBook.reposities.BookRepository;

@Controller
public class BookController {

	@Autowired
	BookRepository repository;

	// 一覧表示
	@RequestMapping("/")
	public ModelAndView index(@ModelAttribute("formModel") Book book, // HTMLフォームで使うための Person オブジェクト
			ModelAndView mav) {

		mav.setViewName("index");
		mav.addObject("title1", "Book page"); // index.html に title1を渡します
		mav.addObject("msg", "新規登録"); // index.html に msg を渡します
		List<Book> list = repository.findAll();// Book テーブルのデータを全部取得します//で最新データを取得して表示する
		mav.addObject("books", list);// index.html 側で ${data} として一覧表示できます

		return mav;// index.html が表示されます
	}

	@RequestMapping(value = "/", method = RequestMethod.POST) // index.html のフォームで送信すると、POSTで / に送られます
	@Transactional // データベース処理を一つのトランザクションとして実行する
	public ModelAndView form(
			@ModelAttribute("formModel")@Validated Book book, // フォームに入力した値が Book オブジェクトに自動で入ります
			BindingResult result, ModelAndView mav) {
		ModelAndView res = null;
		System.out.println(result.getFieldErrors());
		if (!result.hasErrors()) {
			repository.saveAndFlush(book);
			res = new ModelAndView("redirect:/");
		} else {
			mav.setViewName("index");
			mav.addObject("title1", "Hello,Book page");
			mav.addObject("msg", "入力内容を確認してください");
			//mav.addObject("books", repository.findAll());
			Iterable<Book> list = repository.findAll();//データベースの本データを取得して、画面(index.html)へ渡す
			mav.addObject("books",list);
		    res = mav;
			
		}
		return res;
		// repository.saveAndFlush(book);// 入力された Item データをDBに保存します
		// return new ModelAndView("redirect:/"); // 保存したあと、もう一度 /b に移動します(or) /b
		// にリダイレクトする
	}

	// 編集画面表示
	@RequestMapping(value = "/edit/{id}", method = RequestMethod.GET)
	public ModelAndView edit(@PathVariable Long id, ModelAndView mav) {// 例えば/edit/1ならid = 1になる
		mav.setViewName("edit");// templates/edit.htmlを表示します。
		mav.addObject("title1", "edit Book.");// タイトルを渡す画面側で<h1 th:text="${title}"></h1>などに表示できる
		Optional<Book> data = repository.findById((long) id);// 例えばid = 1ならSELECT * FROM person WHERE id = 1のような処理になります
		mav.addObject("formModel", data.get());// 取得したBookをformModelという名前で画面へ渡します。

		return mav;
	}

	// 更新処理
	@RequestMapping(value = "/edit", method = RequestMethod.POST) // update() が呼ばれると実行されます
	@Transactional
	public ModelAndView update(@ModelAttribute("formModel") @Validated Book book, 
			BindingResult result, ModelAndView mav) {
		
	    if (!result.hasErrors()) {
	        repository.saveAndFlush(book);
	        return new ModelAndView("redirect:/");
	    } else {

	        mav.setViewName("edit");
	        mav.addObject("title1", "Edit Book");
	        mav.addObject("msg", "入力内容を確認してください");
	        mav.addObject("formModel", book);//入力内容を保持
	        
	        return mav;
	    }
	    
		//repository.saveAndFlush(book);// ここがDB更新IDが存在しているのでINSERTではなくUPDATEになります
		//return new ModelAndView("redirect:/");// へリダイレクト
	}

	// 削除処理
	@RequestMapping(value = "/delete/{id}", method = RequestMethod.GET)
	public ModelAndView delete(@PathVariable int id, ModelAndView mav) {
		mav.setViewName("delete");
		mav.addObject("title1", "Delete Book.");
		mav.addObject("msg", "Can I delete this record?");
		Optional<Book> data = repository.findById((long) id);
		mav.addObject("formModel", data.get());
		return mav;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	@Transactional
	public ModelAndView remove(@RequestParam long id, ModelAndView mav) {
		repository.deleteById(id);
		return new ModelAndView("redirect:/");
	}

}
