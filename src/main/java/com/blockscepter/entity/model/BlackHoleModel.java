package com.blockscepter.entity.model;

import com.blockscepter.entity.type.BlackHoleEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;

// Made with Blockbench 4.12.5
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class BlackHoleModel<T extends BlackHoleEntity> extends SinglePartEntityModel<T> {

	private final ModelPart black_hole;

	public BlackHoleModel(ModelPart root) {
		this.black_hole = root.getChild("black_hole");
	}

	/**
	 * 球形黑洞模型。
	 * 以半径 8 的球体为基准，沿 Y 轴切 7 层水平截面，
	 * 各层半宽 = sqrt(64 - y_center^2)，向赤道逐渐变宽。
	 *
	 *   y范围     | 半宽推导             | cuboid 尺寸
	 *   -8 ~ -6  | sqrt(64-49) ≈ 4     |  8 x  2 x  8
	 *   -6 ~ -4  | sqrt(64-25) ≈ 6     | 12 x  2 x 12
	 *   -4 ~ -2  | sqrt(64- 9) ≈ 7     | 14 x  2 x 14
	 *   -2 ~ +2  | sqrt(64- 0) =  8    | 16 x  4 x 16  （赤道）
	 *   +2 ~ +4  | sqrt(64- 9) ≈ 7     | 14 x  2 x 14
	 *   +4 ~ +6  | sqrt(64-25) ≈ 6     | 12 x  2 x 12
	 *   +6 ~ +8  | sqrt(64-49) ≈ 4     |  8 x  2 x  8
	 */
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		modelPartData.addChild(
				"black_hole",
				ModelPartBuilder.create()
						.uv(0, 0)
						// 顶小圆
						.cuboid(-4.0F, -8.0F, -4.0F,  8.0F, 2.0F,  8.0F, new Dilation(0.0F))
						// 次上层
						.cuboid(-6.0F, -6.0F, -6.0F, 12.0F, 2.0F, 12.0F, new Dilation(0.0F))
						// 中上层
						.cuboid(-7.0F, -4.0F, -7.0F, 14.0F, 2.0F, 14.0F, new Dilation(0.0F))
						// 赤道层
						.cuboid(-8.0F, -2.0F, -8.0F, 16.0F, 4.0F, 16.0F, new Dilation(0.0F))
						// 中下层
						.cuboid(-7.0F,  2.0F, -7.0F, 14.0F, 2.0F, 14.0F, new Dilation(0.0F))
						// 次下层
						.cuboid(-6.0F,  4.0F, -6.0F, 12.0F, 2.0F, 12.0F, new Dilation(0.0F))
						// 底小圆
						.cuboid(-4.0F,  6.0F, -4.0F,  8.0F, 2.0F,  8.0F, new Dilation(0.0F)),
				ModelTransform.pivot(0.0F, 0.0F, 0.0F)
		);
		return TexturedModelData.of(modelData, 64,32);
	}


	@Override
	public ModelPart getPart() {
		return this.black_hole;
	}

	@Override
	public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
		// 绕自身 Y 轴随 age 缓慢自转，模拟吸积盘旋转
		this.black_hole.yaw   = entity.age * 0.05F;
		this.black_hole.pitch = 0.0F;
		this.black_hole.roll  = 0.0F;
	}

	@Override
	public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color){
		black_hole.render(matrices,vertices,light,overlay,color);
	}

}