package com.brokersystem.service.agent;

import com.brokersystem.dto.request.agent.AgentPostRequest;
import com.brokersystem.dto.response.agent.AgentPostResponse;
import com.brokersystem.entity.agent.AgentPost;
import com.brokersystem.entity.location.Location;
import com.brokersystem.entity.user.User;
import com.brokersystem.enums.PostType;
import com.brokersystem.exceptions.BusinessException;
import com.brokersystem.helper.mapper.AgentPostMapper;
import com.brokersystem.repository.AgentPostRepository;
import com.brokersystem.repository.LocationRepository;
import com.brokersystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AgentPostService {

    private final AgentPostRepository agentPostRepository;
    private final LocationRepository locationRepository;
    private final UserRepository userRepository;
    private final AgentPostMapper agentPostMapper;

    public AgentPostResponse createPost(Long userId, AgentPostRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found", HttpStatus.NOT_FOUND));

        Location location = locationRepository.findById(request.getLocationId())
                .orElseThrow(() -> new BusinessException("Location not found", HttpStatus.NOT_FOUND));

        AgentPost agentPost = AgentPost.builder()
                .user(user)
                .postType(request.getPostType())
                .listingType(request.getListingType())
                .propertyType(request.getPropertyType())
                .location(location)
                .phone(request.getPhone())
                .budgetOrPrice(request.getBudgetOrPrice())
                .minimalDescription(request.getMinimalDescription())
                .build();

        AgentPost saved = agentPostRepository.save(agentPost);
        return agentPostMapper.toResponse(saved);
    }

    public List<AgentPostResponse> getAllPosts(PostType postType) {
        List<AgentPost> posts;
        if (postType != null) {
            posts = agentPostRepository.findByPostTypeOrderByCreatedAtDesc(postType);
        } else {
            posts = agentPostRepository.findAllByOrderByCreatedAtDesc();
        }
        return posts.stream()
                .map(agentPostMapper::toResponse)
                .collect(Collectors.toList());
    }
}
