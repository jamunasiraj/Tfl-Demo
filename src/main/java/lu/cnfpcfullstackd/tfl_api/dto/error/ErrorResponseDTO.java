package lu.cnfpcfullstackd.tfl_api.dto.error;
// deffine what our error ressponses should look like

//Data Transfer Object(custom response)

import java.time.LocalDateTime;

public class ErrorResponseDTO {
    private int status;
    private String message;
    private LocalDateTime timeStamp;

    public ErrorResponseDTO(int status, String message) {
        this.status = status;
        this.message = message;
        this.timeStamp = LocalDateTime.now();
    }

    // gtters and Setters
    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

}
