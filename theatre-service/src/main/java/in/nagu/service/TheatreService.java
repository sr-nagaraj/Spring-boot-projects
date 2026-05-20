package in.nagu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nagu.dto.TheatreRequest;
import in.nagu.dto.TheatreResponse;
import in.nagu.entity.Theatre;
import in.nagu.repository.TheatreRepository;

@Service
public class TheatreService {

    @Autowired
    private TheatreRepository repository;

    public TheatreResponse add(TheatreRequest request) {

        Theatre theatre = new Theatre();
        theatre.setName(request.getName());
        theatre.setLocation(request.getLocation());
        theatre.setMovieId(request.getMovieId());
        theatre.setShowTime(request.getShowTime());

        Theatre saved = repository.save(theatre);

        return new TheatreResponse(
                saved.getId(),
                saved.getName(),
                saved.getLocation(),
                saved.getMovieId(),
                saved.getShowTime()
        );
    }

    public List<TheatreResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(t -> new TheatreResponse(
                        t.getId(),
                        t.getName(),
                        t.getLocation(),
                        t.getMovieId(),
                        t.getShowTime()))
                .toList();
    }
}