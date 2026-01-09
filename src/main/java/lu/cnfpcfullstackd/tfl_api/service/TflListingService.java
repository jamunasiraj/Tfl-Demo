package lu.cnfpcfullstackd.tfl_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lu.cnfpcfullstackd.tfl_api.dto.request.TflCreatingListingRequestDTO;
import lu.cnfpcfullstackd.tfl_api.dto.request.TflUpdateListingRequestDTO;
import lu.cnfpcfullstackd.tfl_api.dto.response.TflListingResponseDTO;
import lu.cnfpcfullstackd.tfl_api.entity.ListingStatus;
import lu.cnfpcfullstackd.tfl_api.entity.TflListing;
import lu.cnfpcfullstackd.tfl_api.entity.TflUser;
import lu.cnfpcfullstackd.tfl_api.entity.UserRole;

import lu.cnfpcfullstackd.tfl_api.exception.ResourceNotFoundException;
import lu.cnfpcfullstackd.tfl_api.mapper.TflListingMapper;
import lu.cnfpcfullstackd.tfl_api.repository.TflListingRepository;
import lu.cnfpcfullstackd.tfl_api.repository.TflUserRepository;

@Service
public class TflListingService {
    @Autowired
    private TflListingRepository repository;

    @Autowired
    private TflUserRepository userRepository;

    // Get all listings
    public List<TflListingResponseDTO> getAllListings() {
        return repository.findAll()
                .stream()
                .map(TflListingMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Get listing by ID
    public TflListingResponseDTO getListingById(Long id) {
        TflListing listing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Listing", id));
        return TflListingMapper.toResponseDTO(listing);
    }

    // Create new listing
    public TflListingResponseDTO createListing(TflCreatingListingRequestDTO dto) {

        // find corresponding business TflUser
        TflUser business = userRepository.findById(dto.getBusinessId())
                .orElseThrow(() -> new ResourceNotFoundException("TflUser (Business)", dto.getBusinessId()));
        // veryfy its actually a business
        if (business.getRole() != UserRole.BUSINESS) {
            throw new RuntimeException("User with id " + dto.getBusinessId() + "is not a business");
        }
        // Convert DTO to entity
        TflListing listing = TflListingMapper.toEntity(dto);
        // Set the relationship
        listing.setBusiness(business);

        // if (repository.existsByTitle(listing.getTitle())) {
        // throw new DuplicateResourceException("listing", "Title",
        // listing.getTitle());
        // }

        // Business logic: Always set status to AVAILABLE when creating
        listing.setStatus(ListingStatus.AVAILABLE);
        TflListing savedListing = repository.save(listing);

        return TflListingMapper.toResponseDTO(savedListing);
    }

    // Search by status
    public List<TflListingResponseDTO> searchByStatus(String status) {
        if (status != null) {
            ListingStatus listingStatus = ListingStatus.valueOf(status.toUpperCase());
            return repository.findByStatus(listingStatus)
                    .stream()
                    .map(TflListingMapper::toResponseDTO)
                    .collect(Collectors.toList());
        }
        return repository.findAll().stream()
                .map(TflListingMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // PUT - receives RequestDTO, returns ResponseDTO
    public TflListingResponseDTO updateListing(Long id, TflUpdateListingRequestDTO dto) {
        TflListing listing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Listing", id));

        // Update entity from DTO
        TflListingMapper.updateEntity(listing, dto);

        // Save and return
        TflListing updated = repository.save(listing);
        return TflListingMapper.toResponseDTO(updated);
    }

    // Delete listing
    public void deleteListing(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Listing", id);
        }
        repository.deleteById(id);
    }

}

// public TflListing createListing(TflListing listing) {
// // Business logic: Always set status to AVAILABLE when creating
// listing.setStatus(ListingStatus.AVAILABLE);
// return repository.save(listing);
// }