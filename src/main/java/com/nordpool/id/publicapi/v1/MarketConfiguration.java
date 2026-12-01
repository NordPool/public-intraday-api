/**
 * Copyright 2026 Nord Pool.
 * This library is intended to aid integration with Nord Pool’s Intraday API and comes without any warranty. Users of this library are responsible for separately testing and ensuring that it works according to their own standards.
 * Please send feedback to idapi@nordpoolgroup.com.
 */


package com.nordpool.id.publicapi.v1;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;


/**
 * Market configuration for a single market type. See documentation from: https://developers.nordpoolgroup.com/reference/configuration
 * 
 */
public class MarketConfiguration {

    /**
     * Tick size (minimum price increment) for the market type
     * 
     */
    private long tickSize;
    /**
     * Lot size (minimum quantity increment) for the market type
     * 
     */
    private long lotSize;

    /**
     * No args constructor for use in serialization
     * 
     */
    public MarketConfiguration() {
    }

    /**
     * 
     * @param tickSize
     * @param lotSize
     */
    public MarketConfiguration(long tickSize, long lotSize) {
        super();
        this.tickSize = tickSize;
        this.lotSize = lotSize;
    }

    /**
     * Tick size (minimum price increment) for the market type
     * 
     */
    public long getTickSize() {
        return tickSize;
    }

    /**
     * Tick size (minimum price increment) for the market type
     * 
     */
    public void setTickSize(long tickSize) {
        this.tickSize = tickSize;
    }

    public MarketConfiguration withTickSize(long tickSize) {
        this.tickSize = tickSize;
        return this;
    }

    /**
     * Lot size (minimum quantity increment) for the market type
     * 
     */
    public long getLotSize() {
        return lotSize;
    }

    /**
     * Lot size (minimum quantity increment) for the market type
     * 
     */
    public void setLotSize(long lotSize) {
        this.lotSize = lotSize;
    }

    public MarketConfiguration withLotSize(long lotSize) {
        this.lotSize = lotSize;
        return this;
    }

    @Override
    public java.lang.String toString() {
        return new ToStringBuilder(this).append("tickSize", tickSize).append("lotSize", lotSize).toString();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder().append(tickSize).append(lotSize).toHashCode();
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof MarketConfiguration) == false) {
            return false;
        }
        MarketConfiguration rhs = ((MarketConfiguration) other);
        return new EqualsBuilder().append(tickSize, rhs.tickSize).append(lotSize, rhs.lotSize).isEquals();
    }

}
