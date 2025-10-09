package org.example.com.crmlab.crmlab;

import org.example.com.crmlab.crmlab.AppRepo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppRepo extends JpaRepository<ApplicationRequest, Long> {
    List<ApplicationRequest> findByHandled(boolean handled);
}