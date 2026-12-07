package com.electromove.charging.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables;

import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.EnergyUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * JPA embeddable representation of the {@code Energy} value object.
 *
 * <p>Column names are prefixed by each owner entity with {@code @AttributeOverride}.</p>
 *
 * @author Juan Diego Flores Rios
 */
@Embeddable
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class EnergyEmbeddable {
    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "unit", nullable = false, length = 3)
    private EnergyUnit unit;

    /**
     * Creates the embeddable energy.
     *
     * @param amount the energy amount
     * @param unit   the energy unit
     */
    public EnergyEmbeddable(BigDecimal amount, EnergyUnit unit) {
        this.amount = amount;
        this.unit = unit;
    }
}
