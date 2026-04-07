package com.brokersystem.repository;

import com.brokersystem.entity.agent.AgentPost;
import com.brokersystem.enums.PostType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentPostRepository extends JpaRepository<AgentPost, Long> {
    List<AgentPost> findAllByOrderByCreatedAtDesc();
    List<AgentPost> findByPostTypeOrderByCreatedAtDesc(PostType postType);
}
