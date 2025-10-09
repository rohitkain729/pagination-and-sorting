package com.app.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.app.entity.Actor;

public interface IActorCrudRepo extends CrudRepository<Actor, Integer> {


}

