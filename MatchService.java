package com.skillswap.service;

import com.skillswap.entity.User;
import com.skillswap.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService {

    @Autowired
    private UserRepository userRepository;

    public List<User> findMatches(String skill) {
        return userRepository.findByTeachSkill(skill);
    }
}