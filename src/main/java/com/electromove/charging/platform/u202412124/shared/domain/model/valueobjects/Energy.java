package com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects;

import com.electromove.charging.platform.u202412124.shared.domain.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202412124.shared.domain.exceptions.InsufficientEnergyException;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;

/**
 * Value object representing an amount of energy with its unit.
 *
 * <p>
 * It is immutable: every operation returns a new instance. The amount cannot be negative,
 * has at most two decimals and must fit in a DECIMAL(15,2) column; invalid values are rejected,
 * never rounded. Two energies are equal when they have the same numeric amount and unit,
 * regardless of the decimal scale (25.0 KWH equals 25.00 KWH).
 * </p>
 *
 * @param amount The energy amount. Cannot be null or negative, with up to two decimals.
 * @param unit   The energy unit. Cannot be null.
 * @author Juan Diego Flores Rios
 */
@NullMarked
public record Energy(BigDecimal amount, EnergyUnit unit) {

    /**
     * Maximum number of decimals allowed for the amount.
     */
    public static final int MAX_SCALE = 2;

    /**
     * Maximum number of integer digits allowed by DECIMAL(15,2).
     */
    public static final int MAX_INTEGER_DIGITS = 13;

    /**
     * Compact constructor for {@link Energy}.
     *
     * @throws IllegalArgumentException if amount is null, negative, has more than two decimals,
     *                                  does not fit in DECIMAL(15,2), or unit is null.
     */
    public Energy {
        if (amount == null) throw new IllegalArgumentException("energy.amount.required");
        if (amount.signum() < 0) throw new IllegalArgumentException("energy.amount.negative");
        var normalizedAmount = amount.stripTrailingZeros();
        if (normalizedAmount.scale() > MAX_SCALE) throw new IllegalArgumentException("energy.amount.scale");
        if (normalizedAmount.precision() - normalizedAmount.scale() > MAX_INTEGER_DIGITS)
            throw new IllegalArgumentException("energy.amount.too-large");
        if (unit == null) throw new IllegalArgumentException("energy.unit.invalid");
    }

    /**
     * Checks whether the amount is strictly greater than zero.
     *
     * @return {@code true} when the amount is greater than zero; otherwise {@code false}
     */
    public boolean isPositive() {
        return amount.signum() > 0;
    }

    /**
     * Checks whether this energy has the same unit as another energy.
     *
     * @param other the other energy
     * @return {@code true} when both units are the same; otherwise {@code false}
     */
    public boolean hasSameUnitAs(Energy other) {
        return this.unit == other.unit;
    }

    /**
     * Checks whether this energy is enough to cover another energy of the same unit.
     *
     * @param other the requested energy
     * @return {@code true} when this amount is greater than or equal to the other amount
     */
    public boolean covers(Energy other) {
        return hasSameUnitAs(other) && this.amount.compareTo(other.amount) >= 0;
    }

    /**
     * Subtracts another energy from this energy.
     *
     * @param other the energy to subtract
     * @return a new {@link Energy} instance with the remaining amount
     * @throws EnergyUnitMismatchException  if the units are different
     * @throws InsufficientEnergyException if the result would be negative
     */
    public Energy subtract(Energy other) {
        if (!hasSameUnitAs(other)) throw new EnergyUnitMismatchException();
        var remainingAmount = this.amount.subtract(other.amount);
        if (remainingAmount.signum() < 0) throw new InsufficientEnergyException();
        return new Energy(remainingAmount, this.unit);
    }

    /**
     * Compares two energies by numeric amount and unit, ignoring the decimal scale.
     *
     * @param object the object to compare
     * @return {@code true} when both energies have the same numeric amount and unit
     */
    @Override
    public boolean equals(@Nullable Object object) {
        if (this == object) return true;
        if (!(object instanceof Energy other)) return false;
        return this.unit == other.unit && this.amount.compareTo(other.amount) == 0;
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return 31 * amount.stripTrailingZeros().hashCode() + unit.hashCode();
    }
}
