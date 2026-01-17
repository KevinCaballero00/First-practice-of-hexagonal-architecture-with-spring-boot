package com.kevcaballero.Spring_Hexagonal.domain.pojos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class User {
    private Long id;
    private String userName;
    private String email;
}
