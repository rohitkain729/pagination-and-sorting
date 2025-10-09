package com.app.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.entity.Actor;
import com.app.service.IActorMgmtService;

//@Component
public class JpaTestRunner implements CommandLineRunner {

	@Autowired
	private IActorMgmtService service;

	@Override
	public void run(String... args) throws Exception {
		try {
			
			

//			String msg = service.removeActorsInBatch(List.of(121, 122, 129,100,200,null));
//			System.out.println(msg);

			System.out.println("------------getReferenceById------------------");
			System.out.println(service.searchActorById(123));
			
//			Actor actor = service.searchActorById(402);
//			System.out.println(" Actor object class name ::" + actor.getClass());
//			System.out.println("---------------find(example,sort)-----------");
//			
//			Actor actor= new Actor("commedean",4444444444l);
//			List<Actor> list = service.searchActorsByActor(actor, true, "aname");
//			list.forEach(System.out::println);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
