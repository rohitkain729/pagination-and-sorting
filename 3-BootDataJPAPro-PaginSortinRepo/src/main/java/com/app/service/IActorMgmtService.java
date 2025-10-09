package com.app.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.app.entity.Actor;

public interface IActorMgmtService {

	public Iterable<Actor> showActorsByOrder(boolean asc, String... properties);

	public Page<Actor> showPageRecords(int pageno, int pagesize);

	public void showActorsByPage(int pagesize);

	public Actor searchActorById(int i) throws Exception;

	public List<Actor> searchActorsByActor(Actor actor, boolean order, String... properties);
	
//	public Actor searchActorById(int aid);
	
	public String  removeActorsInBatch(List<Integer> ids);
	
	
}
