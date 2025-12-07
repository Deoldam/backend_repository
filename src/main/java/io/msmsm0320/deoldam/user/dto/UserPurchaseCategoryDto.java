package io.msmsm0320.deoldam.user.dto;

public class UserPurchaseCategoryDto {

    private Long id;
    private String name;

    public UserPurchaseCategoryDto() {
    }

    public UserPurchaseCategoryDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
}

