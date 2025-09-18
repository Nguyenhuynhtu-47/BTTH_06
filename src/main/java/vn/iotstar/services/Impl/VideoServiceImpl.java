package vn.iotstar.services.Impl;

import java.util.List;
import vn.iotstar.dao.VideoDao;
import vn.iotstar.dao.Impl.VideoDaoImpl;
import vn.iotstar.entity.Video;
import vn.iotstar.services.VideoService;

public class VideoServiceImpl implements VideoService {
    private VideoDao videoDao = new VideoDaoImpl();

    @Override
    public void insert(Video video) { videoDao.insert(video); }

    @Override
    public void update(Video video) { videoDao.update(video); }

    @Override
    public void delete(int videoId) { videoDao.delete(videoId); }

    @Override
    public Video findById(int videoId) { return videoDao.findById(videoId); }

    @Override
    public List<Video> findAll() { return videoDao.findAll(); }

    @Override
    public List<Video> findByTitle(String keyword) { return videoDao.findByTitle(keyword); }
}
