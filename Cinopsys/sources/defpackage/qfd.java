package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class qfd extends View {
    public static final int[] x = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] y = new int[0];
    public rpi q;
    public Boolean t;
    public Long u;
    public cf v;
    public qi w;

    private final void setRippleState(boolean z) {
        int[] iArr;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.v;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.u;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (!z) {
            if (jLongValue < 5) {
                cf cfVar = new cf(this, (byte) 8);
                this.v = cfVar;
                postDelayed(cfVar, 50L);
            } else {
                iArr = y;
            }
            this.u = Long.valueOf(jCurrentAnimationTimeMillis);
        }
        iArr = x;
        rpi rpiVar = this.q;
        if (rpiVar != null) {
            rpiVar.setState(iArr);
        }
        this.u = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(qfd qfdVar) {
        rpi rpiVar = qfdVar.q;
        if (rpiVar != null) {
            rpiVar.setState(y);
        }
        qfdVar.v = null;
    }

    public final void b(oqb oqbVar, boolean z, long j, int i, long j2, float f, qi qiVar) {
        long j3 = oqbVar.a;
        if (this.q == null || !Boolean.valueOf(z).equals(this.t)) {
            rpi rpiVar = new rpi(z);
            setBackground(rpiVar);
            this.q = rpiVar;
            this.t = Boolean.valueOf(z);
        }
        rpi rpiVar2 = this.q;
        rpiVar2.getClass();
        this.w = qiVar;
        e(f, i, j, j2);
        if (z) {
            rpiVar2.setHotspot(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
        } else {
            rpiVar2.setHotspot(rpiVar2.getBounds().centerX(), rpiVar2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.w = null;
        cf cfVar = this.v;
        if (cfVar != null) {
            removeCallbacks(cfVar);
            cf cfVar2 = this.v;
            cfVar2.getClass();
            cfVar2.run();
        } else {
            rpi rpiVar = this.q;
            if (rpiVar != null) {
                rpiVar.setState(y);
            }
        }
        rpi rpiVar2 = this.q;
        if (rpiVar2 == null) {
            return;
        }
        rpiVar2.setVisible(false, false);
        unscheduleDrawable(rpiVar2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(float f, int i, long j, long j2) {
        rpi rpiVar = this.q;
        if (rpiVar == null) {
            return;
        }
        if (rpiVar.getRadius() != i) {
            rpiVar.setRadius(i);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f *= 2.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        long jC = wl2.c(f, j2);
        wl2 wl2Var = rpiVar.t;
        if (!(wl2Var == null ? false : ili.a(wl2Var.a, jC))) {
            rpiVar.t = new wl2(jC);
            rpiVar.setColor(ColorStateList.valueOf(rn3.Y(jC)));
        }
        Rect rect = new Rect(0, 0, ul8.R(Float.intBitsToFloat((int) (j >> 32))), ul8.R(Float.intBitsToFloat((int) (j & 4294967295L))));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        rpiVar.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        qi qiVar = this.w;
        if (qiVar != null) {
            qiVar.b();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
