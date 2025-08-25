package com.example.demo.entity;

import com.example.demo.Domain.SubscriptionType;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
 
import java.util.ArrayList;
import java.util.List;

@Entity
public class Dealer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // use normal camelCase for Java properties
   
    private String name;

    @Column(unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    private SubscriptionType subscriptionType = SubscriptionType.BASIC; // ✅ camelCase

    @OneToMany(mappedBy="dealer", fetch = FetchType.EAGER)
    private List<Vechiles> vechiles = new ArrayList<>();


    public Dealer() {}

    // --- getters/setters that MATCH the property names exactly ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public SubscriptionType getSubscriptionType() { return subscriptionType; }     // ✅
    public void setSubscriptionType(SubscriptionType subscriptionType) {           // ✅
        this.subscriptionType = subscriptionType;
    }

    public List<Vechiles> getVechiles() { return vechiles; }
    public void setVechiles(List<Vechiles> vechiles) { this.vechiles = vechiles; }
}
