package net.hecco.subterrous.registry.misc;

import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class STBlockItemRegistries {
    private STBlockItemRegistries() {
    }

    public static final class BlockSetTypes {
        public static final BlockSetType ROOTWOOD = BlockSetType.OAK;
        public static final BlockSetType VIRID = BlockSetType.OAK;

        private BlockSetTypes() {
        }
    }

    public static final class WoodTypes {
        public static final WoodType ROOTWOOD = WoodType.register(new WoodType("rootwood", BlockSetTypes.ROOTWOOD));
        public static final WoodType VIRID = WoodType.register(new WoodType("virid", BlockSetTypes.VIRID));

        private WoodTypes() {
        }
    }
}
