package kh.edu.cstad.mobile_banking.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "medias")
public class Media {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(length = 10, nullable = false)
    private String mimeTypeFile;

    @Column(length = 10, nullable = false)
    private String extension;

    @Column(nullable = false)
    private Boolean isDeleted;
}
