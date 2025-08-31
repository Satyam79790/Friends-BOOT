package com.boot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boot.Dao.PersistenceLogic;

public interface FriendsRepo extends JpaRepository<PersistenceLogic,Integer> {

}

