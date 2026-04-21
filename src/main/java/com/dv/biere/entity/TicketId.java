package com.dv.biere.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Objects;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Getter
@Setter
@NoArgsConstructor // Constructeur sans argument
@Embeddable
public class TicketId implements Serializable {
    private static final long serialVersionUID = -7138586903128937256L;

    @Column(name = "ANNEE", nullable = false)
    private Integer annee;

    @Column(name = "NUMERO_TICKET", nullable = false)
    private Integer numeroTicket;

    // Constructeur avec arguments
    public TicketId(Integer annee, Integer numeroTicket) {
        this.annee = annee;
        this.numeroTicket = numeroTicket;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        TicketId entity = (TicketId) o;
        return Objects.equals(this.annee, entity.annee) &&
                Objects.equals(this.numeroTicket, entity.numeroTicket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(annee, numeroTicket);
    }

    @Override
    public String toString() {
        return "TicketId{" +
                "annee=" + annee +
                ", numeroTicket=" + numeroTicket +
                '}';
    }
}
