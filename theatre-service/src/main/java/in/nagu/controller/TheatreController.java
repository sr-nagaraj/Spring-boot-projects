package in.nagu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.nagu.dto.TheatreRequest;
import in.nagu.dto.TheatreResponse;
import in.nagu.service.TheatreService;

@RestController
@RequestMapping("/theatres")
public class TheatreController {

    @Autowired
    private TheatreService service;

    @PostMapping
    public TheatreResponse add(@RequestBody TheatreRequest request) {
        return service.add(request);
    }

    @GetMapping
    public List<TheatreResponse> getAll() {
        return service.getAll();
    }
}