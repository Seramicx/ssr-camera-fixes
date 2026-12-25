package com.ssrcamerafixes.compat;

public final class OverheadView {

    public static final OverheadView INSTANCE = new OverheadView();

    private boolean active;

    private OverheadView() {}

    public boolean isActive() {
        return active;
    }

    // SSR's key only flips between the two shoulders, so overhead comes after the left one and skips that flip
    public boolean enterAfterLeft() {
        active = !active && ShoulderSurfingHelper.getStoredShoulderX() >= 0.0;
        return active;
    }
}
