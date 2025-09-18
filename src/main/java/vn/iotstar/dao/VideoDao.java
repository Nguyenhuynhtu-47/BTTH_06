package vn.iotstar.dao;

import java.util.List;
import vn.iotstar.entity.Video;

public interface VideoDao {
    void insert(Video video);
    void update(Video video);
    void delete(int videoId);
    Video findById(int videoId);
    List<Video> findAll();
    List<Video> findByTitle(String keyword);
}
