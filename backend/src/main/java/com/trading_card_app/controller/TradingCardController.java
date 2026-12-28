import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/cards")
public class TradingCardController {
    
    private final TradingCardService service;
    
    public TradingCardController(TradingCardService service){
        this.service = service;
    }
    
    @GetMapping
    public List<TradingCard> getAllCards(){
        return service.getAllCards();
    }

    @PostMapping
    public TradingCard createCard(@RequestBody TradingCard card){
        return service.createCard(card);
    }
}
