package ru.hellannie.clientspringapplication;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {

    List<Client> findByNameStartingWith(String prefix);

    List<Client> findAllByOrderByCreatedDescIdDesc(Limit limit);
}
