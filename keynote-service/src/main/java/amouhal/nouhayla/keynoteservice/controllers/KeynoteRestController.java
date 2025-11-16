package amouhal.nouhayla.keynoteservice.controllers;

import amouhal.nouhayla.keynoteservice.dto.keynoteDTO;
import amouhal.nouhayla.keynoteservice.services.KeynoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keynotes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class KeynoteRestController {
    private final KeynoteService keynoteService;
    @GetMapping
    public List<keynoteDTO> getAll(){
        return keynoteService.getAllKeynotes();
    }

    @GetMapping("/{id}")
    public keynoteDTO getById(@PathVariable Long id){
        return keynoteService.getKeynoteById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public keynoteDTO create(@RequestBody keynoteDTO keynoteDTO){
        return keynoteService.createKeynote(keynoteDTO);
    }

    @PutMapping("/{id}")
    public keynoteDTO update(@PathVariable Long id, @RequestBody keynoteDTO KeynoteDTO) {
        return keynoteService.updateKeynote(id ,KeynoteDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        keynoteService.deleteKeynote(id);
    }
}
