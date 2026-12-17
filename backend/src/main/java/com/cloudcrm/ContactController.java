package com.cloudcrm;
import java.security.Principal;
import java.util.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.redis.core.StringRedisTemplate;
@RestController @RequestMapping("/api/contacts") class ContactController {
 private final ContactRepository repo; private final StringRedisTemplate redis;
 ContactController(ContactRepository repo,StringRedisTemplate redis){this.repo=repo;this.redis=redis;}
 static String tenant(Principal p){return p.getName().split("-",2)[0];}
 @GetMapping List<Contact> list(Principal p){return repo.findByTenantOrderByIdDesc(tenant(p));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) Contact create(Principal p,@Valid @RequestBody ContactInput input){var result=repo.save(new Contact(tenant(p),input));invalidate(p);return result;}
 Contact owned(Principal p,Long id){return repo.findByIdAndTenant(id,tenant(p)).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PutMapping("/{id}") Contact update(Principal p,@PathVariable Long id,@Valid @RequestBody ContactInput input){var c=owned(p,id);c.update(input);var result=repo.save(c);invalidate(p);return result;}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) void delete(Principal p,@PathVariable Long id){repo.delete(owned(p,id));invalidate(p);}
 @GetMapping("/summary") Map<String,Long> summary(Principal p){String key="crm:count:"+tenant(p);String cached=redis.opsForValue().get(key);if(cached!=null)return Map.of("total",Long.parseLong(cached));long count=list(p).size();redis.opsForValue().set(key,Long.toString(count),java.time.Duration.ofSeconds(30));return Map.of("total",count);}
 void invalidate(Principal p){redis.delete("crm:count:"+tenant(p));}
}
