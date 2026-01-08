package lu.cnfpcfullstackd.tfl_api.exception;

public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String resourceName, String field, String value) {
        super(String.format("%s with %s '%s' already exists", resourceName, field, value));
    }
}
