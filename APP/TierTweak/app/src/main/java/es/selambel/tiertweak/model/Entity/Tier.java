package es.selambel.tiertweak.Model.Entity;

import java.util.List;

public class Tier {
    private Long id;
    private User userCreator;
    private Template madeWithTemplate;
    private List<TierValue> values;
}
