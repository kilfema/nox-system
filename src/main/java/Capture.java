import java.time.*;

/*
 * Representa una captura almacenada en la bandeja de entrada.
 */
    public class Capture {

        private long id;

        private String content;
        
        private LocalDateTime createdAt;
        
        public Capture(long id, String content, LocalDateTime createdAt) {

            this.id = id;

            this.content = content;
            
            this.createdAt = createdAt;
        }
        
        /*public long getId() {
        return id;
        }*/

        public Long getId()  { return id; }

        public String getContent() {
            return content;
        }

        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        @Override
        public String toString() {
            return /*id + " | " +*/ createdAt + " | " + content;
        }
    }
