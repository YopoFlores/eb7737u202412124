package com.electromove.charging.platform.u202412124.charging.domain.model.valueobjects;

/**
 * Status of a charging session.
 *
 * @author Juan Diego Flores Rios
 */
public enum SessionStatus {
    /**
     * The session was registered and its energy was reserved.
     */
    PENDING,
    /**
     * The session was completed.
     */
    COMPLETED,
    /**
     * The session was cancelled.
     */
    CANCELLED,
    /**
     * The session was rejected.
     */
    REJECTED
}
