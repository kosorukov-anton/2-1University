package org.post;

// Перечисление для пола
enum Gender {
    MALE("He", "His"),
    FEMALE("She", "Her");

    private final String who;
    private final String whos;


    Gender(String who, String whos) {
        this.who = who;
        this.whos = whos;
    }

    public String getSubjectPronoun() {
        return who;
    }
    public String getPossessivePronoun() {
        return whos;
    }
}
