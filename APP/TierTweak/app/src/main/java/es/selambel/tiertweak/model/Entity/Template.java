package es.selambel.tiertweak.model.Entity;

import java.time.LocalDateTime;
import java.util.List;

public class Template {
        private Long id;
        private String name;
        private LocalDateTime date_creation;
        private User userCreator;
        private List<Tier> tiersMadeWithTemplate;
        private List<Field> fields;
}
