package SpringBootJSP.Services.Impl;

import SpringBootJSP.entity.Video;
import SpringBootJSP.Repository.VideoRepository;
import SpringBootJSP.Services.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository videoRepository;

    @Override
    public List<Video> findAll() {
        return videoRepository.findAll();
    }

    @Override
    public Page<Video> findAll(int page, int size) {
        return videoRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public Optional<Video> findById(int id) {
        return videoRepository.findById(id);
    }

    @Override
    public Page<Video> searchByTitle(String keyword, int page, int size) {
        return videoRepository.findByTitleContainingIgnoreCase(keyword, PageRequest.of(page, size));
    }

    @Override
    public Page<Video> findByStatus(boolean status, int page, int size) {
        return videoRepository.findByStatus(status, PageRequest.of(page, size));
    }

    @Override
    public Page<Video> findByUserId(int userId, int page, int size) {
        return videoRepository.findByUser_Id(userId, PageRequest.of(page, size));
    }

    @Override
    public Video save(Video video) {
        return videoRepository.save(video);
    }

    @Override
    public void deleteById(int id) {
        videoRepository.deleteById(id);
    }
}
