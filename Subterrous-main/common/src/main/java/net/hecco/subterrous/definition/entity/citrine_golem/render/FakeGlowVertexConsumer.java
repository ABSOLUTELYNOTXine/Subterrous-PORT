package net.hecco.subterrous.definition.entity.citrine_golem.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.phys.Vec3;

public class FakeGlowVertexConsumer implements VertexConsumer {
    protected final VertexConsumer consumer;
    private final Vec3 normal;

    public FakeGlowVertexConsumer(VertexConsumer consumer) {
        this.consumer = consumer;
        this.normal = new Vec3(0, 1, 0);
    }

    public FakeGlowVertexConsumer(VertexConsumer consumer, Vec3 normal) {
        this.consumer = consumer;
        this.normal = normal;
    }

    @Override
    public VertexConsumer addVertex(float v, float v1, float v2) {
        return consumer.addVertex(v, v1, v2);
    }

    @Override
    public VertexConsumer setColor(int i, int i1, int i2, int i3) {
        return consumer.setColor(i, i1, i2, i3);
    }

    @Override
    public VertexConsumer setUv(float v, float v1) {
        return consumer.setUv(v, v1);
    }

    @Override
    public VertexConsumer setUv1(int i, int i1) {
        return consumer.setUv1(i, i1);
    }

    @Override
    public VertexConsumer setUv2(int i, int i1) {
        return consumer.setUv2(i, i1);
    }

    @Override
    public VertexConsumer setNormal(float v, float v1, float v2) {
        return consumer.setNormal((float) normal.x, (float) normal.y, (float) normal.z);
    }
}
