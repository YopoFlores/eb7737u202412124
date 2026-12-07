package com.electromove.charging.platform.u202412124.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202412124.shared.domain.model.valueobjects.EnergyUnit;
import com.electromove.charging.platform.u202412124.shared.interfaces.rest.resources.EnergyResource;

/**
 * Assembler between the {@link Energy} value object and its REST {@link EnergyResource}.
 *
 * @author Juan Diego Flores Rios
 */
public class EnergyAssembler {
    /**
     * Converts an energy resource into an {@link Energy} value object.
     *
     * @param resource the energy resource
     * @return the energy value object
     * @throws IllegalArgumentException if the resource is missing or has invalid values
     */
    public static Energy toValueObjectFromResource(EnergyResource resource) {
        if (resource == null) throw new IllegalArgumentException("energy.required");
        return new Energy(resource.amount(), EnergyUnit.fromName(resource.unit()));
    }

    /**
     * Converts an {@link Energy} value object into its REST representation.
     *
     * @param energy the energy value object
     * @return the energy resource
     */
    public static EnergyResource toResourceFromValueObject(Energy energy) {
        return new EnergyResource(energy.amount(), energy.unit().name());
    }
}
