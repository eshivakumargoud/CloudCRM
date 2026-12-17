package com.cloudcrm;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.security.Principal;
import java.util.Optional;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.server.ResponseStatusException;
class ContactControllerTest {
 @Test void tenantDerivedFromIdentity(){assertEquals("alpha",ContactController.tenant(()->"alpha-admin"));}
 @Test void crossTenantAccessDenied(){var repo=mock(ContactRepository.class);when(repo.findByIdAndTenant(9L,"alpha")).thenReturn(Optional.empty());var controller=new ContactController(repo,mock(StringRedisTemplate.class));assertEquals(404,assertThrows(ResponseStatusException.class,()->controller.owned(()->"alpha-admin",9L)).getStatusCode().value());}
 @Test void creationUsesAuthenticatedTenant(){var repo=mock(ContactRepository.class);when(repo.save(any(Contact.class))).thenAnswer(i->i.getArgument(0));var controller=new ContactController(repo,mock(StringRedisTemplate.class));var result=controller.create(()->"beta-admin",new ContactInput("Test","a@example.com","Acme","LEAD"));assertEquals("beta",result.tenant);}
}
