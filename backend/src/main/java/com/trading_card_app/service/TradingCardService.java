import org.springframework.stereotype.Service;

@Service
public class TradingCardService {
    
    private final TradingCardRepository repository;

    public TradingCardService(TradingCardRepository repository){
        this.repository = repository;
    }
    public List<TradingCard> getAllCards(){
        return repository.findAll();
    }
    public TradingCard createCard(TradingCard card){
        return repository.save(card);
    }
}
