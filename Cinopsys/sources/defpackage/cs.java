package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cs {
    public static final Method a;

    static {
        Method method;
        try {
            method = RenderNode.class.getMethod("setBackdropRenderEffect", RenderEffect.class);
        } catch (ReflectiveOperationException unused) {
            method = null;
        }
        a = method;
    }

    public static boolean a() {
        return a != null;
    }
}
