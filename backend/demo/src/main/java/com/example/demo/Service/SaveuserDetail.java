package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Controller.UserEntity;
import com.example.demo.Repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class SaveuserDetail {
  @Autowired
  public UserRepository repository1;

  @Transactional
  public void saveUser(UserEntity entity) {
    repository1.save(entity);
  }

  public UserEntity findbyemial(String email) {
    return repository1.findByEmail(email);
  }

}
