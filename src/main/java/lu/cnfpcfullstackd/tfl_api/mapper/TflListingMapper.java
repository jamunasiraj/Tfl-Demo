package lu.cnfpcfullstackd.tfl_api.mapper;

import lu.cnfpcfullstackd.tfl_api.dto.request.TflCreatingListingRequestDTO;
import lu.cnfpcfullstackd.tfl_api.dto.request.TflUpdateListingRequestDTO;
import lu.cnfpcfullstackd.tfl_api.dto.response.TflBusinessSummaryDTO;
import lu.cnfpcfullstackd.tfl_api.dto.response.TflListingResponseDTO;
import lu.cnfpcfullstackd.tfl_api.entity.TflListing;

public class TflListingMapper {
    // Convert Entity -> Response DTO , feeding DTO
    // Convert Entity → Response DTO
    public static TflListingResponseDTO toResponseDTO(TflListing listing) {
        if (listing == null) {
            return null;
        }
        TflListingResponseDTO dto = new TflListingResponseDTO();
        dto.setId(listing.getId());
        dto.setTitle(listing.getTitle());
        dto.setDescription(listing.getDescription());
        dto.setQuantity(listing.getQuantity());
        dto.setExpiryDate(listing.getExpiryDate());
        dto.setPickupTime(listing.getPickupTime());
        dto.setStatus(listing.getStatus());
        // Map business information (if exists)
        if (listing.getBusiness() != null) {
            TflBusinessSummaryDTO businessDTO = new TflBusinessSummaryDTO(
                    listing.getBusiness().getId(),
                    listing.getBusiness().getBusinessName(),
                    listing.getBusiness().getBusinessAddress());
            dto.setBusiness(businessDTO);
        }
        return dto;
    }

    // Convert CreateRequestDTO → Entity
    public static TflListing toEntity(TflCreatingListingRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        TflListing listing = new TflListing();
        listing.setTitle(dto.getTitle());
        listing.setDescription(dto.getDescription());
        listing.setQuantity(dto.getQuantity());
        listing.setExpiryDate(dto.getExpiryDate());
        listing.setPickupTime(dto.getPickupTime());
        // Note: status and business are set in Service layer!
        return listing;
    }

    // Update existing entity from UpdateRequestDTO
    public static void updateEntity(TflListing listing, TflUpdateListingRequestDTO dto) {
        if (listing == null || dto == null) {
            return;
        }
        listing.setTitle(dto.getTitle());
        listing.setDescription(dto.getDescription());
        listing.setQuantity(dto.getQuantity());
        listing.setExpiryDate(dto.getExpiryDate());
        listing.setPickupTime(dto.getPickupTime());
        // Note: status and business NOT updated here (business decision)
    }

}
