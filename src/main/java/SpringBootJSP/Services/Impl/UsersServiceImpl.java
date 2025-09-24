package SpringBootJSP.Services.Impl;

import SpringBootJSP.entity.Users;
import SpringBootJSP.Repository.UsersRepository;
import SpringBootJSP.Services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public List<Users> findAll() {
        return usersRepository.findAll();
    }

    @Override
    public Page<Users> findAll(int page, int size) {
        return usersRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public Optional<Users> findById(int id) {
        return usersRepository.findById(id);
    }

    @Override
    public Optional<Users> findByUsername(String username) {
        return usersRepository.findByUsername(username);
    }

    @Override
    public Page<Users> findByRole(int role, int page, int size) {
        return usersRepository.findByRole(role, PageRequest.of(page, size));
    }

    @Override
    public Page<Users> findByStatus(boolean status, int page, int size) {
        return usersRepository.findByStatus(status, PageRequest.of(page, size));
    }

    @Override
    public Users save(Users user) {
        return usersRepository.save(user);
    }

    @Override
    public void deleteById(int id) {
        usersRepository.deleteById(id);
    }
}
