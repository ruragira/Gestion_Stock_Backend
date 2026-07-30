package bi.pds_gl4_g4.gestion_vente.feature.stock.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bi.pds_gl4_g4.gestion_vente.feature.stock.dto.StockDTO;
import bi.pds_gl4_g4.gestion_vente.feature.stock.dto.InStockDTO;
import bi.pds_gl4_g4.gestion_vente.feature.stock.service.StockService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/stocks", produces = MediaType.APPLICATION_JSON_VALUE)
public class StockResource {

    private final StockService stockService;

    public StockResource(final StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping
    public ResponseEntity<List<StockDTO>> getAllStocks() {
        return ResponseEntity.ok(stockService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockDTO> getStock(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(stockService.get(id));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<StockDTO> createStock(@RequestBody @Valid final InStockDTO stockDTO) {
        final StockDTO createdId = stockService.create(stockDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockDTO> updateStock(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final StockDTO stockDTO) {
        final StockDTO updatedDto = stockService.update(id, stockDTO);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteStock(@PathVariable(name = "id") final Integer id) {
        stockService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
