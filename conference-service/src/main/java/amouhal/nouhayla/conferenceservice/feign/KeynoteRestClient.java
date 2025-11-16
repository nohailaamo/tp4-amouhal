package amouhal.nouhayla.conferenceservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@FeignClient(name = "keynote-service")
public interface KeynoteRestClient {

    @GetMapping("/api/keynotes")
    List<Map<String, Object>> getAllKeynotes();

    @GetMapping("/api/keynotes/{id}")
    Map<String, Object> getKeynoteById(@PathVariable("id") Long id);
}
