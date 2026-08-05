package com.musalo.birthBackend.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.musalo.birthBackend.other.ValidStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "verifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Verification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User user;
    @Enumerated(EnumType.STRING)
    private ValidStatus status = ValidStatus.PENDING;
    private String description;
    private String staffDescription;
    //attachment
    private String filePath;
    private String mimeType;
    private String url;
}
