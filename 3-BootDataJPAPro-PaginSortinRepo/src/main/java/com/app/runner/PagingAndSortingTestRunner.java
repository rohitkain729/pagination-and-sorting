package com.app.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.app.entity.Actor;
import com.app.repository.IActorRepo;
import com.app.service.IActorMgmtService;

//@Component
public class PagingAndSortingTestRunner implements CommandLineRunner {

	@Autowired
	private IActorMgmtService service;

	@Override
	public void run(String... args) throws Exception {

//		true asc , false desc

//		service.showActorsByOrder(true, "aid").forEach(System.out::println);
//		service.showActorsByOrder(true, "aname","aid").forEach(System.out::println);

		Page<Actor> page = service.showPageRecords(2, 3);

		List<Actor> list = page.getContent();

		list.forEach(System.out::println);
		
		System.out.println("other information about page");
		
		System.out.println("current  page no."+page.getNumber());
		System.out.println("TotalPages "+page.getTotalPages());
		System.out.println("TotalElements "+page.getTotalElements());
		System.out.println("isFirst "+page.isFirst());
		System.out.println("isLast "+page.isLast());
//		System.out.println("current  page no."+page.getTotalElements());
		
		
		service.showActorsByPage(3);
	}

}
