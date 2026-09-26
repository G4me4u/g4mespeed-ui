package com.g4mesoft.ui.panel.event;

import org.lwjgl.sdl.SDLKeyboard;
import org.lwjgl.sdl.SDLKeycode;
import org.lwjgl.sdl.SDLScancode;

import com.mojang.blaze3d.platform.InputConstants;

public final class GSKeyEvent extends GSEvent {

	public static final int KEY_PRESSED_TYPE  = 200;
	public static final int KEY_REPEATED_TYPE = 201;
	public static final int KEY_RELEASED_TYPE = 202;
	public static final int KEY_TYPED_TYPE    = 203;
	
	public static final int FIRST_TYPE = KEY_PRESSED_TYPE;
	public static final int LAST_TYPE  = KEY_TYPED_TYPE;
	
	public static final int UNKNOWN_KEY = SDLKeycode.SDLK_UNKNOWN;
	public static final int UNKNOWN_CODE_POINT = '\0'; /* NULL char */
	
	/** Printable keys. */
	public static final int KEY_SPACE         = SDLKeycode.SDLK_SPACE;
	public static final int KEY_APOSTROPHE    = SDLKeycode.SDLK_APOSTROPHE;
	public static final int KEY_COMMA         = SDLKeycode.SDLK_COMMA;
	public static final int KEY_MINUS         = SDLKeycode.SDLK_MINUS;
	public static final int KEY_PERIOD        = SDLKeycode.SDLK_PERIOD;
	public static final int KEY_SLASH         = SDLKeycode.SDLK_SLASH;
	public static final int KEY_0             = SDLKeycode.SDLK_0;
	public static final int KEY_1             = SDLKeycode.SDLK_1;
	public static final int KEY_2             = SDLKeycode.SDLK_2;
	public static final int KEY_3             = SDLKeycode.SDLK_3;
	public static final int KEY_4             = SDLKeycode.SDLK_4;
	public static final int KEY_5             = SDLKeycode.SDLK_5;
	public static final int KEY_6             = SDLKeycode.SDLK_6;
	public static final int KEY_7             = SDLKeycode.SDLK_7;
	public static final int KEY_8             = SDLKeycode.SDLK_8;
	public static final int KEY_9             = SDLKeycode.SDLK_9;
	public static final int KEY_SEMICOLON     = SDLKeycode.SDLK_SEMICOLON;
	public static final int KEY_EQUAL         = SDLKeycode.SDLK_EQUALS;
	public static final int KEY_A             = SDLKeycode.SDLK_A;
	public static final int KEY_B             = SDLKeycode.SDLK_B;
	public static final int KEY_C             = SDLKeycode.SDLK_C;
	public static final int KEY_D             = SDLKeycode.SDLK_D;
	public static final int KEY_E             = SDLKeycode.SDLK_E;
	public static final int KEY_F             = SDLKeycode.SDLK_F;
	public static final int KEY_G             = SDLKeycode.SDLK_G;
	public static final int KEY_H             = SDLKeycode.SDLK_H;
	public static final int KEY_I             = SDLKeycode.SDLK_I;
	public static final int KEY_J             = SDLKeycode.SDLK_J;
	public static final int KEY_K             = SDLKeycode.SDLK_K;
	public static final int KEY_L             = SDLKeycode.SDLK_L;
	public static final int KEY_M             = SDLKeycode.SDLK_M;
	public static final int KEY_N             = SDLKeycode.SDLK_N;
	public static final int KEY_O             = SDLKeycode.SDLK_O;
	public static final int KEY_P             = SDLKeycode.SDLK_P;
	public static final int KEY_Q             = SDLKeycode.SDLK_Q;
	public static final int KEY_R             = SDLKeycode.SDLK_R;
	public static final int KEY_S             = SDLKeycode.SDLK_S;
	public static final int KEY_T             = SDLKeycode.SDLK_T;
	public static final int KEY_U             = SDLKeycode.SDLK_U;
	public static final int KEY_V             = SDLKeycode.SDLK_V;
	public static final int KEY_W             = SDLKeycode.SDLK_W;
	public static final int KEY_X             = SDLKeycode.SDLK_X;
	public static final int KEY_Y             = SDLKeycode.SDLK_Y;
	public static final int KEY_Z             = SDLKeycode.SDLK_Z;
	public static final int KEY_LEFT_BRACKET  = SDLKeycode.SDLK_LEFTBRACKET;
	public static final int KEY_BACKSLASH     = SDLKeycode.SDLK_BACKSLASH;
	public static final int KEY_RIGHT_BRACKET = SDLKeycode.SDLK_RIGHTBRACKET;
	public static final int KEY_GRAVE_ACCENT  = SDLKeycode.SDLK_GRAVE;
	
	/** Function keys. */
	public static final int KEY_ESCAPE        = SDLKeycode.SDLK_ESCAPE;
	public static final int KEY_ENTER         = SDLKeycode.SDLK_RETURN;
	public static final int KEY_TAB           = SDLKeycode.SDLK_TAB;
	public static final int KEY_BACKSPACE     = SDLKeycode.SDLK_BACKSPACE;
	public static final int KEY_INSERT        = SDLKeycode.SDLK_INSERT;
	public static final int KEY_DELETE        = SDLKeycode.SDLK_DELETE;
	public static final int KEY_RIGHT         = SDLKeycode.SDLK_RIGHT;
	public static final int KEY_LEFT          = SDLKeycode.SDLK_LEFT;
	public static final int KEY_DOWN          = SDLKeycode.SDLK_DOWN;
	public static final int KEY_UP            = SDLKeycode.SDLK_UP;
	public static final int KEY_PAGE_UP       = SDLKeycode.SDLK_PAGEUP;
	public static final int KEY_PAGE_DOWN     = SDLKeycode.SDLK_PAGEDOWN;
	public static final int KEY_HOME          = SDLKeycode.SDLK_HOME;
	public static final int KEY_END           = SDLKeycode.SDLK_END;
	public static final int KEY_CAPS_LOCK     = SDLKeycode.SDLK_CAPSLOCK;
	public static final int KEY_SCROLL_LOCK   = SDLKeycode.SDLK_SCROLLLOCK;
	public static final int KEY_NUM_LOCK      = SDLKeycode.SDLK_NUMLOCKCLEAR;
	public static final int KEY_PRINT_SCREEN  = SDLKeycode.SDLK_PRINTSCREEN;
	public static final int KEY_PAUSE         = SDLKeycode.SDLK_PAUSE;
	public static final int KEY_F1            = SDLKeycode.SDLK_F1;
	public static final int KEY_F2            = SDLKeycode.SDLK_F2;
	public static final int KEY_F3            = SDLKeycode.SDLK_F3;
	public static final int KEY_F4            = SDLKeycode.SDLK_F4;
	public static final int KEY_F5            = SDLKeycode.SDLK_F5;
	public static final int KEY_F6            = SDLKeycode.SDLK_F6;
	public static final int KEY_F7            = SDLKeycode.SDLK_F7;
	public static final int KEY_F8            = SDLKeycode.SDLK_F8;
	public static final int KEY_F9            = SDLKeycode.SDLK_F9;
	public static final int KEY_F10           = SDLKeycode.SDLK_F10;
	public static final int KEY_F11           = SDLKeycode.SDLK_F11;
	public static final int KEY_F12           = SDLKeycode.SDLK_F12;
	public static final int KEY_F13           = SDLKeycode.SDLK_F13;
	public static final int KEY_F14           = SDLKeycode.SDLK_F14;
	public static final int KEY_F15           = SDLKeycode.SDLK_F15;
	public static final int KEY_F16           = SDLKeycode.SDLK_F16;
	public static final int KEY_F17           = SDLKeycode.SDLK_F17;
	public static final int KEY_F18           = SDLKeycode.SDLK_F18;
	public static final int KEY_F19           = SDLKeycode.SDLK_F19;
	public static final int KEY_F20           = SDLKeycode.SDLK_F20;
	public static final int KEY_F21           = SDLKeycode.SDLK_F21;
	public static final int KEY_F22           = SDLKeycode.SDLK_F22;
	public static final int KEY_F23           = SDLKeycode.SDLK_F23;
	public static final int KEY_F24           = SDLKeycode.SDLK_F24;
	public static final int KEY_KP_0          = SDLKeycode.SDLK_KP_0;
	public static final int KEY_KP_1          = SDLKeycode.SDLK_KP_1;
	public static final int KEY_KP_2          = SDLKeycode.SDLK_KP_2;
	public static final int KEY_KP_3          = SDLKeycode.SDLK_KP_3;
	public static final int KEY_KP_4          = SDLKeycode.SDLK_KP_4;
	public static final int KEY_KP_5          = SDLKeycode.SDLK_KP_5;
	public static final int KEY_KP_6          = SDLKeycode.SDLK_KP_6;
	public static final int KEY_KP_7          = SDLKeycode.SDLK_KP_7;
	public static final int KEY_KP_8          = SDLKeycode.SDLK_KP_8;
	public static final int KEY_KP_9          = SDLKeycode.SDLK_KP_9;
	public static final int KEY_KP_DECIMAL    = SDLKeycode.SDLK_KP_PERIOD;
	public static final int KEY_KP_DIVIDE     = SDLKeycode.SDLK_KP_DIVIDE;
	public static final int KEY_KP_MULTIPLY   = SDLKeycode.SDLK_KP_MULTIPLY;
	public static final int KEY_KP_SUBTRACT   = SDLKeycode.SDLK_KP_MINUS;
	public static final int KEY_KP_ADD        = SDLKeycode.SDLK_KP_PLUS;
	public static final int KEY_KP_ENTER      = SDLKeycode.SDLK_KP_ENTER;
	public static final int KEY_KP_EQUAL      = SDLKeycode.SDLK_KP_EQUALS;
	public static final int KEY_LEFT_SHIFT    = SDLKeycode.SDLK_LSHIFT;
	public static final int KEY_LEFT_CONTROL  = SDLKeycode.SDLK_LCTRL;
	public static final int KEY_LEFT_ALT      = SDLKeycode.SDLK_LALT;
	public static final int KEY_LEFT_SUPER    = SDLKeycode.SDLK_LGUI;
	public static final int KEY_RIGHT_SHIFT   = SDLKeycode.SDLK_RSHIFT;
	public static final int KEY_RIGHT_CONTROL = SDLKeycode.SDLK_RCTRL;
	public static final int KEY_RIGHT_ALT     = SDLKeycode.SDLK_RALT;
	public static final int KEY_RIGHT_SUPER   = SDLKeycode.SDLK_RGUI;
	public static final int KEY_MENU          = SDLKeycode.SDLK_APPLICATION;

	public static final int UNKNOWN_SCANCODE  = SDLScancode.SDL_SCANCODE_UNKNOWN;
	
	private final int type;
	
	/* The Key Code for PRESSED, REPEATED, and RELEASED. The CodePoint for TYPED. */
	private final int keyCode;
	/* The Scan Code used when keyCode is UNKNOWN_KEY for PRESSED, REPEATED, and RELEASED. */
	private final int scanCode;
	/* The Modifiers for PRESSED, REPEATED, and RELEASED. NO_MODIFIERS for TYPED. */
	private final int modifiers;
	
	public GSKeyEvent(int type, int keyCode, int scanCode, int modifiers) {
		if (type < FIRST_TYPE || type > LAST_TYPE)
			type = UNKNOWN_TYPE;
		
		this.type = type;
		
		this.keyCode = keyCode;
		this.scanCode = scanCode;
		this.modifiers = modifiers & ALL_MODIFIERS;
	}
	
	@Override
	public int getType() {
		return type;
	}
	
	public int getKeyCode() {
		return (type != KEY_TYPED_TYPE) ? keyCode : UNKNOWN_KEY;
	}

	public int getScanCode() {
		return (type != KEY_TYPED_TYPE) ? scanCode : UNKNOWN_SCANCODE;
	}

	public int getCodePoint() {
		return (type == KEY_TYPED_TYPE) ? keyCode : UNKNOWN_CODE_POINT;
	}
	
	public int getModifiers() {
		return modifiers;
	}

	public boolean isModifierHeld(int modifier) {
		return isModifierHeldImpl(modifiers, modifier);
	}

	public boolean isAnyModifierHeld(int modifier) {
		return isAnyModifierHeldImpl(modifiers, modifier);
	}
	
	public boolean isRepeating() {
		return (type == KEY_REPEATED_TYPE);
	}

	public boolean isPrintableKey() {
		if (type == KEY_TYPED_TYPE)
			return true;
		
		// Key pad keys have scancode-based key codes, but are printable.
		switch (keyCode) {
		case KEY_KP_0:
		case KEY_KP_1:
		case KEY_KP_2:
		case KEY_KP_3:
		case KEY_KP_4:
		case KEY_KP_5:
		case KEY_KP_6:
		case KEY_KP_7:
		case KEY_KP_8:
		case KEY_KP_9:
		case KEY_KP_DECIMAL:
		case KEY_KP_DIVIDE:
		case KEY_KP_MULTIPLY:
		case KEY_KP_SUBTRACT:
		case KEY_KP_ADD:
		case KEY_KP_EQUAL:
			return true;
		default:
			break;
		}
		
		// SDL documents that key codes without a mask bit set are the Unicode
		// character the key produces. Anything with a mask bit is not a character.
		if ((keyCode & (SDLKeycode.SDLK_SCANCODE_MASK | SDLKeycode.SDLK_EXTENDED_MASK)) != 0)
			return false;
		
		// Exclude the control characters.
		return !Character.isISOControl(keyCode);
	}

	public static boolean isKeyHeld(int keyCode) {
		int scanCode = SDLKeyboard.SDL_GetScancodeFromKey(keyCode, null);
		if (scanCode == UNKNOWN_SCANCODE)
			return false;
		return InputConstants.isKeyDown(scanCode);
	}

	public static GSKeyEvent createKeyPressedEvent(int keyCode, int scanCode, int modifiers) {
		return new GSKeyEvent(KEY_PRESSED_TYPE, keyCode, scanCode, modifiers);
	}

	public static GSKeyEvent createKeyRepeatedEvent(int keyCode, int scanCode, int modifiers) {
		return new GSKeyEvent(KEY_REPEATED_TYPE, keyCode, scanCode, modifiers);
	}

	public static GSKeyEvent createKeyReleasedEvent(int keyCode, int scanCode, int modifiers) {
		return new GSKeyEvent(KEY_RELEASED_TYPE, keyCode, scanCode, modifiers);
	}

	public static GSKeyEvent createKeyTypedEvent(int codePoint) {
		return new GSKeyEvent(KEY_TYPED_TYPE, codePoint, UNKNOWN_SCANCODE, NO_MODIFIERS);
	}
}
