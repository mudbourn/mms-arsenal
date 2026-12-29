package info.mudbourn.mmsarsenal.armory;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public final class ArsenalSpellSounds {

    public static final SoundEvent CARVE = register("carve");
    public static final SoundEvent DECAPITATE_IMPACT = register("decapitate_impact");
    public static final SoundEvent DECAPITATE_RELEASE = register("decapitate_release");
    public static final SoundEvent DECAPITATE_SWING = register("decapitate_swing");
    public static final SoundEvent FIST_ATTACK = register("fist_attack");
    public static final SoundEvent FROST_CRACKLE_LONG = register("frost_crackle_long");
    public static final SoundEvent PUNCTURE_CHARGE = register("puncture_charge");
    public static final SoundEvent PUNCTURE_IMPACT = register("puncture_impact");

    private ArsenalSpellSounds() {
    }

    public static void register() {
    }

    private static SoundEvent register(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(
                "mrpg_lib",
                name);

        return Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id));
    }
}
