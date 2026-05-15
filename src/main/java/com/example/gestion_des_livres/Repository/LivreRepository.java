package com.example.gestion_des_livres.Repository;

import com.example.gestion_des_livres.model.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepository extends JpaRepository<Livre, Long> {


}
