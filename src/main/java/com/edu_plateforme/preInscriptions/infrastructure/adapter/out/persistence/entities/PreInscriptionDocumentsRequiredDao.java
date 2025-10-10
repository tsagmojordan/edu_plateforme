package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "Pre_Inscription_Documents_Required")
public class PreInscriptionDocumentsRequiredDao {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String documentsName;
    private String documentsType;
//    @Column(unique = true)
    private String documentsLink;
    private boolean isAuthentified;

}
