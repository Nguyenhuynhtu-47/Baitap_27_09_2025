package vn.iostar.service.impl;

import vn.iostar.entity.User;
import vn.iostar.repository.UserRepository;
import vn.iostar.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;

    public UserServiceImpl(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepo.findById(id);
    }

    @Override
    public User createUser(User user) {
        return userRepo.save(user);
    }

    @Override
    public User updateUser(Long id, User user) {
        Optional<User> opt = userRepo.findById(id);
        if(opt.isPresent()){
            User u = opt.get();
            if(user.getFullname() != null) u.setFullname(user.getFullname());
            if(user.getEmail() != null) u.setEmail(user.getEmail());
            if(user.getPassword() != null) u.setPassword(user.getPassword());
            if(user.getPhone() != null) u.setPhone(user.getPhone());
            return userRepo.save(u);
        }
        return null;
    }

    @Override
    public boolean deleteUser(Long id) {
        if(userRepo.existsById(id)){
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
