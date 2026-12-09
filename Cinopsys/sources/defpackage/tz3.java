package defpackage;

import android.view.Choreographer;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tz3 implements ViewTreeObserver.OnPreDrawListener {
    public static final Field q;

    static {
        Field declaredField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
        declaredField.getClass();
        q = declaredField;
        declaredField.setAccessible(true);
    }
}
