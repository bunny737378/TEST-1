package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class xh4 extends h3b implements w2d {
    public final Drawable x;
    public final f4b z;
    public final f4b y = tl8.B(0);
    public final cvg A = new cvg(new qi((Object) this, (byte) 26));

    public xh4(Drawable drawable) {
        this.x = drawable;
        this.z = tl8.B(new ysf(yh4.a(drawable)));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // defpackage.w2d
    public final void a() {
        d();
    }

    @Override // defpackage.h3b
    public final boolean b(float f) {
        this.x.setAlpha(zsk.u(ul8.R(f * 255.0f), 0, 255));
        return true;
    }

    @Override // defpackage.h3b
    public final boolean c(dm2 dm2Var) {
        this.x.setColorFilter(dm2Var != null ? dm2Var.a : null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w2d
    public final void d() {
        Drawable drawable = this.x;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w2d
    public final void e() {
        Drawable.Callback callback = (Drawable.Callback) this.A.getValue();
        Drawable drawable = this.x;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // defpackage.h3b
    public final void f(eh7 eh7Var) {
        int i;
        eh7Var.getClass();
        int iOrdinal = eh7Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                qp3.c();
                return;
            }
        } else {
            i = 0;
        }
        this.x.setLayoutDirection(i);
    }

    @Override // defpackage.h3b
    public final long h() {
        return ((ysf) this.z.getValue()).a;
    }

    @Override // defpackage.h3b
    public final void i(ei7 ei7Var) {
        oy1 oy1Var = ei7Var.q;
        my1 my1VarH = oy1Var.t.H();
        ((Number) this.y.getValue()).intValue();
        try {
            my1VarH.j();
            int i = Build.VERSION.SDK_INT;
            Drawable drawable = this.x;
            if (i < 28 || i >= 31 || !(drawable instanceof AnimatedImageDrawable)) {
                drawable.setBounds(0, 0, ul8.R(Float.intBitsToFloat((int) (oy1Var.i() >> 32))), ul8.R(Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L))));
            } else {
                my1VarH.a(Float.intBitsToFloat((int) (oy1Var.i() >> 32)) / Float.intBitsToFloat((int) (h() >> 32)), Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)) / Float.intBitsToFloat((int) (h() & 4294967295L)));
            }
            Canvas canvas = gs.a;
            drawable.draw(((fs) my1VarH).a);
        } finally {
            my1VarH.q();
        }
    }
}
