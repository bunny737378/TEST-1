package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.view.DisplayCutout;
import com.cinopsys.movieshows.notification.NotificationAlarmReceiver;

/* JADX INFO: loaded from: classes.dex */
public abstract class ad4 {
    public static boolean a(Context context) {
        AlarmManager alarmManager;
        context.getClass();
        return Build.VERSION.SDK_INT < 31 || ((alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class)) != null && alarmManager.canScheduleExactAlarms());
    }

    public static RenderEffect b(int i, RenderEffect renderEffect, RenderEffect renderEffect2) {
        renderEffect.getClass();
        renderEffect2.getClass();
        RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffect, renderEffect2, es.o(i));
        renderEffectCreateBlendModeEffect.getClass();
        return renderEffectCreateBlendModeEffect;
    }

    public static RenderEffect c(float f, float f2, int i, RenderEffect renderEffect, int i2) {
        Shader.TileMode tileMode;
        if ((i2 & 8) != 0) {
            renderEffect = null;
        }
        if (f <= 0.0f && f2 <= 0.0f) {
            return null;
        }
        if (i == 0) {
            tileMode = Shader.TileMode.CLAMP;
        } else if (i == 1) {
            tileMode = Shader.TileMode.REPEAT;
        } else if (i == 2) {
            tileMode = Shader.TileMode.MIRROR;
        } else {
            tileMode = i == 3 ? Shader.TileMode.DECAL : Shader.TileMode.CLAMP;
        }
        try {
            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f, f2, tileMode);
            renderEffectCreateBlurEffect.getClass();
            return renderEffect != null ? RenderEffect.createChainEffect(renderEffectCreateBlurEffect, renderEffect) : renderEffectCreateBlurEffect;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(lra.o("Error whilst creating blur effect. This is likely because this device does not support a blur radius of x=", f, "px, y=", f2, "px"), e);
        }
    }

    public static RenderEffect d(ColorFilter colorFilter, RenderEffect renderEffect) {
        if (renderEffect != null) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(colorFilter, renderEffect);
            renderEffectCreateColorFilterEffect.getClass();
            return renderEffectCreateColorFilterEffect;
        }
        RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(colorFilter);
        renderEffectCreateColorFilterEffect2.getClass();
        return renderEffectCreateColorFilterEffect2;
    }

    public static RenderEffect e(float f, float f2, RenderEffect renderEffect, int i) {
        if ((i & 4) != 0) {
            renderEffect = null;
        }
        if (renderEffect != null) {
            RenderEffect renderEffectCreateOffsetEffect = RenderEffect.createOffsetEffect(f, f2, renderEffect);
            renderEffectCreateOffsetEffect.getClass();
            return renderEffectCreateOffsetEffect;
        }
        RenderEffect renderEffectCreateOffsetEffect2 = RenderEffect.createOffsetEffect(f, f2);
        renderEffectCreateOffsetEffect2.getClass();
        return renderEffectCreateOffsetEffect2;
    }

    public static RenderEffect f(Shader shader) {
        shader.getClass();
        RenderEffect renderEffectCreateShaderEffect = RenderEffect.createShaderEffect(shader);
        renderEffectCreateShaderEffect.getClass();
        return renderEffectCreateShaderEffect;
    }

    public static Path g(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    public static void h(Context context, o37 o37Var) {
        context.getClass();
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 7301, new Intent(context, (Class<?>) NotificationAlarmReceiver.class).setAction("com.cinopsys.movieshows.action.NOTIFICATION_ALARM"), 201326592);
        broadcast.getClass();
        if (o37Var == null) {
            alarmManager.cancel(broadcast);
            return;
        }
        long jE = o37Var.e();
        if (a(context)) {
            alarmManager.setExactAndAllowWhileIdle(0, jE, broadcast);
        } else {
            alarmManager.setAndAllowWhileIdle(0, jE, broadcast);
        }
    }

    public static void i(RenderNode renderNode, k5d k5dVar) {
        renderNode.setRenderEffect(k5dVar != null ? k5dVar.a() : null);
    }
}
