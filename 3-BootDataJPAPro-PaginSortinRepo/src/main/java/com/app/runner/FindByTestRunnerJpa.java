package com.app.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.entity.ResultView;
import com.app.repository.IActorJpaRepository;

@Component
public class FindByTestRunnerJpa implements CommandLineRunner {

	@Autowired
	private IActorJpaRepository repo;

	@Override
	public void run(String... args) throws Exception {

//		List<Actor> list = repo.findByAnameEquals("meeta kain");
//		Iterable<Actor> data = repo.findByAnameIs("meeta kain");

//		list.forEach(System.out::println);

//		List<Actor> listData = (List<Actor>) data;

//		listData.forEach(System.out::println);
		
//		List<Actor> d = (List<Actor>) repo.findByAidBetween(200, 500);
//		d.forEach(System.out::println);
		

//		repo.findByCategoryInIgnoreCase(List.of("hero","villian","comedian"))
//		.forEach(System.out::println);
		
		Iterable<ResultView> it = repo.findByCategoryEqualsIgnoreCase("villian");
		
		it.forEach(view->{
			
			System.out.println(view.getClass());
			System.out.println(view.getAid()+" "+view.getAname());
		}
		
);
		
		System.out.println("repository class name ::  "+repo.getClass());
	}

}
