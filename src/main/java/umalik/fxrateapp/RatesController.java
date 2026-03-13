package umalik.fxrateapp;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class RatesController {

    private Map<String, Object> requestParams = new HashMap<>();

    public void setRequestParams()
    {
        this.requestParams.put("currency", "GBP");
        this.requestParams.put("_limit", 50);
        this.requestParams.put("_page", 1);
    }

    @GetMapping("/api/rates")
    @CrossOrigin(origins = "*")
    @ResponseBody
    public ResponseEntity<String> rates(@RequestParam(value = "_currency", defaultValue = "GBP") String _currency,
                        @RequestParam(value = "_limit", defaultValue = "50") String _limit,
                        @RequestParam(value = "_page", defaultValue = "1") String _page
    )
    {
        int limit = Integer.parseInt(_limit);
        int page  = Integer.parseInt(_page);

        RatesService ratesService = new RatesService();
        String rates = ratesService.getRates(limit, page, _currency);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(rates);
    }

}