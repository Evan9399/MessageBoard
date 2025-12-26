package com.example.messageboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.messageboard.entity.MemberEntity;

public interface MemberRepository extends JpaRepository<MemberEntity, Long> {

}
