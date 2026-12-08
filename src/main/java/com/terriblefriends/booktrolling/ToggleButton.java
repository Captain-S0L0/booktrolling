package com.terriblefriends.booktrolling;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.DrawContext.HoverType;
import net.minecraft.client.gui.widget.ButtonWidget;

public class ToggleButton extends ButtonWidget {
    public ToggleButton(int x, int y, int width, int height, net.minecraft.text.Text message, ButtonWidget.PressAction onPress, boolean active) {
        super(x, y, width, height, message, onPress, ButtonWidget.DEFAULT_NARRATION_SUPPLIER);
        this.active = active;
    }

    @Override
    public boolean isInteractable() {
        return this.visible;
    }

    @Override
    protected void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        this.drawButton(context);
        this.drawLabel(context.getHoverListener(this, HoverType.NONE));
    }

    @Override
    public void onClick(Click click, boolean doubled) {
        this.active = !this.active;
        super.onPress(click);
    }
}
