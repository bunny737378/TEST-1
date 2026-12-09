package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class cz implements fzi {
    public final ViewConfiguration a;

    public cz(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // defpackage.fzi
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.fzi
    public final long b() {
        return 40L;
    }

    @Override // defpackage.fzi
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // defpackage.fzi
    public final float d() {
        if (Build.VERSION.SDK_INT >= 34) {
            return o4.h(this.a);
        }
        return 2.0f;
    }

    @Override // defpackage.fzi
    public final float f() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.fzi
    public final float g() {
        return this.a.getScaledTouchSlop();
    }

    @Override // defpackage.fzi
    public final float h() {
        if (Build.VERSION.SDK_INT >= 34) {
            return o4.g(this.a);
        }
        return 16.0f;
    }
}
