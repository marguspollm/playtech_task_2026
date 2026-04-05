package model;

import java.util.List;

public class Viewer {
    private SubscriptionStatus subscribed;
    private AgeBracket age;
    private Gender gender;
    private List<Category> interests;

    public Viewer() {
    }

    public SubscriptionStatus getSubscribed() {
        return subscribed;
    }

    public void setSubscribed(SubscriptionStatus subscribed) {
        this.subscribed = subscribed;
    }

    public AgeBracket getAge() {
        return age;
    }

    public void setAge(AgeBracket age) {
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public List<Category> getInterests() {
        return interests;
    }

    public void setInterests(List<Category> interests) {
        this.interests = interests;
    }
}
