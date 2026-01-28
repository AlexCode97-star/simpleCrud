package progettiSpring.simpleCrud.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import progettiSpring.simpleCrud.model.*;

@Repository
public interface IRepoAccount extends JpaRepository<Account, Integer>{

}