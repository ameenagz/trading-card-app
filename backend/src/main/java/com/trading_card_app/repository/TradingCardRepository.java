import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TradingCardRepository extends JpaRepository<TradingCard, Long>{

}
