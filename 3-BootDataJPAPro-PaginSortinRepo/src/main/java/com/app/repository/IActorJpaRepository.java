package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Actor;
import com.app.entity.ResultView;

public interface IActorJpaRepository extends JpaRepository<Actor, Integer> {
// select * from  data_jpa_actor where aname=?
	public List<Actor> findByAnameEquals(String name);

	public Iterable<Actor> findByAnameIs(String name);

	public Iterable<Actor> findByAidBetween(int start, int end);

//	public Iterable<Actor> findByCategoryInIgnoreCase(List<String> categories);

//	public Iterable<Actor> findByCategoryInIgnoreCaseOderByAnameAsc(List<String> categories);

	public Iterable<ResultView> findByCategoryEqualsIgnoreCase(String Name);

}
