package cn.blockforge.generated.gocdeploygocdeploygocd;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class RitualConfig {
    public static final ModConfigSpec COMMON;
    public static final ModConfigSpec CLIENT;
    public static final ModConfigSpec.IntValue MAX_ACTIVE;
    public static final ModConfigSpec.IntValue MAX_RENDER_DISTANCE;
    public static final ModConfigSpec.IntValue REST_MODE;
    public static final ModConfigSpec.BooleanValue PARTICLES;
    public static final ModConfigSpec.BooleanValue SEAL_WAVES;
    public static final ModConfigSpec.BooleanValue SEAL_REFRACTION;
    public static final ModConfigSpec.DoubleValue SEAL_GLOW;
    public static final ModConfigSpec.BooleanValue SHADER_COMPATIBLE_RENDERING;
    public static final ModConfigSpec.BooleanValue STAR_SEA_SOUND;
    public static final ModConfigSpec.BooleanValue SOUND;
    public static final ModConfigSpec.DoubleValue SOUND_VOLUME;

    static {
        ModConfigSpec.Builder common = new ModConfigSpec.Builder();
        MAX_ACTIVE = common.comment("全服务器活动魔法阵与待启动预约的合计上限（所有维度合计）。")
                .defineInRange("maxActiveRituals", 3, 1, 16);
        COMMON = common.build();
        ModConfigSpec.Builder client = new ModConfigSpec.Builder();
        MAX_RENDER_DISTANCE = client.comment("最大渲染距离，同时受游戏视距限制；单位为格。")
                .defineInRange("maxRenderDistance", 256, 64, 512);
        SHADER_COMPATIBLE_RENDERING = client.comment("世界合成后绘制发光阵纹与独立不透明光柱，以兼容 Oculus 光影；关闭可恢复旧粒子阶段加色通道。")
                .define("shaderCompatibleRendering", true);
        SEAL_WAVES = client.comment("法阵成型时的空间波纹。关闭后仍保留分层与悬浮。")
                .define("sealWaves", true);
        SEAL_GLOW = client.comment("蓝色主阵和紫白巨阵的轮廓辉光强度。光影过亮时可降低，0 保留亮芯。")
                .defineInRange("sealGlow", 1.0, 0.0, 1.5);
        SEAL_REFRACTION = client.comment("在兼容渲染的主画面上折射阵边背景，需要可用的颜色和深度纹理。冲突时可单独关闭。")
                .define("sealRefraction", true);
        REST_MODE = client.comment("休止符触地演出 0 完整，1 减弱闪光，2 舒适（无强闪与震动，降低形变）")
                .defineInRange("restMode", 0, 0, 2);
        PARTICLES = client.comment("启用环绕、汇聚和触地碎屑粒子；距离整个仪式包围区域超过128格时关闭。")
                .define("particles", true);
        STAR_SEA_SOUND = client.comment("终末星海低频环境音、远处钟声与和声。").define("starSeaSound", true);
        SOUND = client.comment("启用魔法阵环境音和打击音；落地巨响对所有维度玩家播放，构建环境音限64格。")
                .define("sound", true);
        SOUND_VOLUME = client.comment("魔法阵音量倍率。")
                .defineInRange("soundVolume", 0.6, 0.0, 1.0);
        CLIENT = client.build();
    }

    private RitualConfig() { }
}
