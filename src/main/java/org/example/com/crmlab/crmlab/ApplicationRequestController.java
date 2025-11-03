package org.example.com.crmlab.crmlab;

import lombok.RequiredArgsConstructor;
import org.example.com.crmlab.crmlab.ApplicationRequest;
import org.example.com.crmlab.crmlab.AppRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
public class ApplicationRequestController {

    private final AppRepo repo;

    @GetMapping
    public List<ApplicationRequest> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApplicationRequest> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ApplicationRequest create(@RequestBody ApplicationRequest req) {
        return repo.save(req);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationRequest> update(@PathVariable Long id,
                                                     @RequestBody ApplicationRequest upd) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setUserName(upd.getUserName());
                    existing.setCourse(upd.getCourse());
                    existing.setCommentary(upd.getCommentary());
                    existing.setPhone(upd.getPhone());
                    existing.setHandled(upd.isHandled());
                    return ResponseEntity.ok(repo.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}