package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.app.entity.Actor;
import com.app.repository.IActorCrudRepo;
import com.app.repository.IActorJpaRepository;
import com.app.repository.IActorRepo;

@Service("ActorService")
public class ActorMgmtServiceImpl implements IActorMgmtService {

	@Autowired
	private IActorRepo repo;

	@Autowired
	private IActorCrudRepo crudRepo;

	@Autowired
	private IActorJpaRepository jpaRepo;

	@Override
	public Iterable<Actor> showActorsByOrder(boolean asc, String... properties) {
//		prepares sort object
		Sort sort = Sort.by(asc ? Direction.ASC : Direction.DESC, properties);
		// get record by applying sorting
		Iterable<Actor> it = repo.findAll(sort);
		return it;
	}

	@Override
	public Page<Actor> showPageRecords(int pageno, int pagesize) {
		// create pageable object
		Pageable pageable = PageRequest.of(pageno, pagesize);
		// get given paege record
		Page<Actor> page = repo.findAll(pageable);
		return page;
	}

	@Override
	public void showActorsByPage(int pagesize) {

		long recordCount = crudRepo.count();
		System.out.println("record count  " + recordCount);
		long pagesCount = recordCount / pagesize;

		pagesCount = (recordCount % pagesize == 0 ? pagesCount : ++pagesCount);

		for (int i = 0; i < pagesCount; ++i) {
			Pageable pageable = PageRequest.of(i, pagesize);
			Page<Actor> page = repo.findAll(pageable);

			System.out.println((i + 1) + "  page records::");
			page.getContent().forEach(System.out::println);
		}

	}

	@Override
	public Actor searchActorById(int id) throws Exception {

//		return crudRepo.findById(i).orElseThrow(() -> new Exception());
		return jpaRepo.getReferenceById(id);

	}

	@Override
	public List<Actor> searchActorsByActor(Actor actor, boolean order, String... properties) {
		// example object dont consider the null values like new
		// Actor(null,null,"rohit",3943984L);
//		 it will find by only name,phone no.
		Example example = Example.of(actor);
		Sort sort = Sort.by(order ? Direction.ASC : Direction.DESC, properties);

		List<Actor> list = jpaRepo.findAll(example, sort);
		return list;
	}

	@Override
	public String removeActorsInBatch(List<Integer> ids) {
		List<Actor> list = jpaRepo.findAllById(ids);
		int count = list.size();
		jpaRepo.deleteAllByIdInBatch(ids);
		return count+" no. of records are deleted in batch";
	}

}
