package com.app.repository;

import com.app.entity.Actor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IActorRepo extends PagingAndSortingRepository<Actor, Integer> {
}
