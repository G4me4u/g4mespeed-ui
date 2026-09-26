package com.g4mesoft.ui.panel.event;

import org.lwjgl.sdl.SDLKeycode;

import com.g4mesoft.ui.panel.GSPanel;

public abstract class GSEvent {
	
	public static final int UNKNOWN_TYPE = 0;
	
	public static final int NO_MODIFIERS = 0;

	public static final int MODIFIER_SHIFT     = SDLKeycode.SDL_KMOD_SHIFT;
	public static final int MODIFIER_CONTROL   = SDLKeycode.SDL_KMOD_CTRL;
	public static final int MODIFIER_ALT       = SDLKeycode.SDL_KMOD_ALT;
	public static final int MODIFIER_SUPER     = SDLKeycode.SDL_KMOD_GUI;
	public static final int MODIFIER_CAPS_LOCK = SDLKeycode.SDL_KMOD_CAPS;
	public static final int MODIFIER_NUM_LOCK  = SDLKeycode.SDL_KMOD_NUM;
	
	public static final int ALL_MODIFIERS = MODIFIER_SHIFT     | MODIFIER_CONTROL | 
	                                        MODIFIER_ALT       | MODIFIER_SUPER |
	                                        MODIFIER_CAPS_LOCK | MODIFIER_NUM_LOCK;
	
	private GSPanel panel;
	
	private boolean consumed;
	
	public GSEvent() {
		panel = null;
		
		consumed = false;
	}
	
	public abstract int getType();
	
	/* Visible for GSEventDispatcher */
	void setPanel(GSPanel panel) {
		this.panel = panel;
	}
	
	public GSPanel getPanel() {
		return panel;
	}
	
	public void consume() {
		consumed = true;
	}
	
	public boolean isConsumed() {
		return consumed;
	}

	private static int resolveModifierPair(int held, int modifier, int pair) {
		// Check if the modifier has the pair. Resolve those bits if any
		// of those are held, i.e. zero both bits from check.
		if ((modifier & pair) == pair && (held & pair) != NO_MODIFIERS) {
			return modifier & ~pair;
		}
		return modifier;
	}
	
	protected static boolean isModifierHeldImpl(int held, int modifier) {
		// Resolve left/right pairs as a single modifier.
		modifier = resolveModifierPair(held, modifier, MODIFIER_SHIFT);
		modifier = resolveModifierPair(held, modifier, MODIFIER_CONTROL);
		modifier = resolveModifierPair(held, modifier, MODIFIER_ALT);
		modifier = resolveModifierPair(held, modifier, MODIFIER_SUPER);
		return (held & modifier) == modifier;
	}

	protected static boolean isAnyModifierHeldImpl(int held, int modifier) {
		return (held & modifier) != NO_MODIFIERS;
	}
}
