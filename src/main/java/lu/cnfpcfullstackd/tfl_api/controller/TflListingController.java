package lu.cnfpcfullstackd.tfl_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lu.cnfpcfullstackd.tfl_api.dto.request.TflCreatingListingRequestDTO;
import lu.cnfpcfullstackd.tfl_api.dto.request.TflUpdateListingRequestDTO;
import lu.cnfpcfullstackd.tfl_api.dto.response.TflListingResponseDTO;

import lu.cnfpcfullstackd.tfl_api.service.TflListingService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/listings")

public class TflListingController {
    @Autowired
    private TflListingService listingService;

    // Get all listings
    @GetMapping
    public List<TflListingResponseDTO> getAllListings() {
        return listingService.getAllListings();
    }

    // Get listing by Id
    @GetMapping("/{id}")
    public TflListingResponseDTO getListingById(@PathVariable Long id) {

        return listingService.getListingById(id);
    }

    // POST -Creatig new Listing //request parameter

    @PostMapping
    public ResponseEntity<TflListingResponseDTO> creaListing(@Valid @RequestBody TflCreatingListingRequestDTO dto) {
        TflListingResponseDTO created = listingService.createListing(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET - Search by status
    @GetMapping("/search")
    public List<TflListingResponseDTO> getListingbyStatus(@RequestParam String status) {
        return listingService.searchByStatus(status);
    }

    // PUT - Update listing
    @PutMapping("/{id}")
    public TflListingResponseDTO updateListing(@PathVariable Long id,
            @Valid @RequestBody TflUpdateListingRequestDTO updatedListing) {
        return listingService.updateListing(id, updatedListing);
    }

    // DELETE - Remove listing
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteListing(@PathVariable Long id) {
        listingService.deleteListing(id);
        return ResponseEntity.noContent().build();
    }

}
