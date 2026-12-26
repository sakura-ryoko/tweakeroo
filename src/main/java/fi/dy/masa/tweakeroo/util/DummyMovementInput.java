package fi.dy.masa.tweakeroo.util;

import net.minecraft.client.Options;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;

import javax.annotation.Nullable;

public class DummyMovementInput extends KeyboardInput
{
    @Nullable private ClientInput realInput;

    public DummyMovementInput(Options options)
    {
        super(options);
    }

    @Nullable
    public ClientInput getRealInput()
    {
        return this.realInput;
    }

    public void setRealInput(@Nullable ClientInput realInput)
    {
        this.realInput = realInput;
    }

    @Override
    public void tick()
    {
        if (this.realInput != null)
        {
            this.realInput.tick();
        }
    }
}
