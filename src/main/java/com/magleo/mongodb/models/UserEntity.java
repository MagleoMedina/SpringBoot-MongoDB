package com.magleo.mongodb.models;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
                    //nombre de la tabla
@Document(collection = "users")

public class UserEntity {

    @Id
    private ObjectId id;

    @NotBlank
    private String name;


    @NotBlank
    @Email
    private String email;
    
    @NotBlank
    private Object address;

    @NotBlank
    private List<String> hobbies;

    @NotBlank
    private Integer age;
    
    @NotBlank
    private Boolean active;

}
