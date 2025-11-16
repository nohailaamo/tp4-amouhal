package amouhal.nouhayla.conferenceservice.controllers;

import amouhal.nouhayla.conferenceservice.dto.ConferenceDTO;
import amouhal.nouhayla.conferenceservice.feign.KeynoteRestClient;
import amouhal.nouhayla.conferenceservice.services.ConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/conferences")
@CrossOrigin(origins = "*")
public class ConferenceRestController {

    @Autowired
    private ConferenceService conferenceService;

    @Autowired
    private KeynoteRestClient keynoteRestClient;

    @GetMapping
    public List<ConferenceDTO> getAll() {
        return conferenceService.getAll();
    }

    @GetMapping("/{id}")
    public ConferenceDTO getById(@PathVariable Long id) {
        return conferenceService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConferenceDTO create(@RequestBody ConferenceDTO dto) {
        return conferenceService.create(dto);
    }

    @PutMapping("/{id}")
    public ConferenceDTO update(@PathVariable Long id, @RequestBody ConferenceDTO dto) {
        return conferenceService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        conferenceService.delete(id);
    }

    // Exemple d'utilisation d'OpenFeign : récupérer tous les keynotes
    @GetMapping("/keynotes")
    public List<Map<String, Object>> getKeynotesFromKeynoteService() {
        return keynoteRestClient.getAllKeynotes();
    }
}
