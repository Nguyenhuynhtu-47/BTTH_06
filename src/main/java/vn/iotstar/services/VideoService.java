package vn.iotstar.services;

import java.util.List;
import vn.iotstar.entity.Video;

public interface VideoService {
    void insert(Video video);
    void update(Video video);
    void delete(int videoId);
    Video findById(int videoId);
    List<Video> findAll();
    List<Video> findByTitle(String keyword);
}
