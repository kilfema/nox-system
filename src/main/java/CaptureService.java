import java.util.List;

public class CaptureService {

    private final CaptureRepository repository;

    public CaptureService() {
        this.repository = new CaptureRepository();
    }

    public void addCapture(String content) {
        repository.insertCapture(content);
    }

    public boolean deleteCaptureById(long id) {
        return repository.deleteCaptureById(id);
    }

    public List<Capture> getAllCaptures() {
        return repository.findAll();
    }

    public List<Capture> getCapturesWithText(String text) {
        return repository.findCapturesWithText(text);
    }
}
