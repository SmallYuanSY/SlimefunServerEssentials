package me.justahuman.slimefun_server_essentials.api;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockbukkit.mockbukkit.ServerMock;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RecipeBuilderTest {
    private ServerMock server;

    @BeforeEach
    void setUp() {
        server = MockBukkit.mock();
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    /**
     * Stands in for Paper's real CraftItemStack / Slimefun's SlimefunItemStack pairing, where
     * ItemStack#equals() throws ClassCastException when the other operand isn't the same wrapper
     * subtype (CraftItemStack#getCraftStack casts unconditionally). Those real classes only exist
     * on a live Paper server, so this reproduces the same unsafe cross-type contract in a unit test.
     */
    private static final class ThrowingItemStack extends ItemStack {
        ThrowingItemStack(ItemStack copy) {
            super(copy);
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof ThrowingItemStack)) {
                throw new ClassCastException("Cannot cast " + (obj == null ? "null" : obj.getClass().getName()) + " to ThrowingItemStack");
            }
            return super.equals(obj);
        }
    }

    @Test
    void equalsDoesNotThrowWhenComplexListsMixIncompatibleItemStackSubtypes() {
        final ItemStack stone = new ItemStack(Material.STONE, 4);

        final RecipeBuilder a = new RecipeBuilder();
        a.getComplex().add(new ThrowingItemStack(stone));

        final RecipeBuilder b = new RecipeBuilder();
        b.getComplex().add(new ItemStack(stone));

        assertTrue(a.equals(b), "Recipes with equivalent complex items should be equal");
    }

    @Test
    void equalsReturnsFalseWhenComplexItemsDiffer() {
        final RecipeBuilder a = new RecipeBuilder();
        a.getComplex().add(new ItemStack(Material.STONE, 4));

        final RecipeBuilder b = new RecipeBuilder();
        b.getComplex().add(new ItemStack(Material.DIRT, 4));

        assertFalse(a.equals(b));
    }
}
