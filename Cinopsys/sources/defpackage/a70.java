package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class a70 {
    public final View a;
    public xbh d;
    public xbh e;
    public xbh f;
    public int c = -1;
    public final w70 b = w70.a();

    public a70(View view) {
        this.a = view;
    }

    public final void a() {
        View view = this.a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.d != null) {
                xbh xbhVar = this.f;
                if (xbhVar == null) {
                    xbhVar = new xbh();
                    this.f = xbhVar;
                }
                xbhVar.u = null;
                xbhVar.t = false;
                xbhVar.v = null;
                xbhVar.q = false;
                WeakHashMap weakHashMap = dzi.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    xbhVar.t = true;
                    xbhVar.u = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    xbhVar.q = true;
                    xbhVar.v = backgroundTintMode;
                }
                if (xbhVar.t || xbhVar.q) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = w70.b;
                    hbd.i(background, xbhVar, drawableState);
                    return;
                }
            }
            xbh xbhVar2 = this.e;
            if (xbhVar2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = w70.b;
                hbd.i(background, xbhVar2, drawableState2);
            } else {
                xbh xbhVar3 = this.d;
                if (xbhVar3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = w70.b;
                    hbd.i(background, xbhVar3, drawableState3);
                }
            }
        }
    }

    public final ColorStateList b() {
        xbh xbhVar = this.e;
        if (xbhVar != null) {
            return (ColorStateList) xbhVar.u;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        xbh xbhVar = this.e;
        if (xbhVar != null) {
            return (PorterDuff.Mode) xbhVar.v;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListG;
        View view = this.a;
        Context context = view.getContext();
        int[] iArr = ppc.y;
        fsc fscVarN = fsc.n(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) fscVarN.u;
        View view2 = this.a;
        dzi.g(view2, view2.getContext(), iArr, attributeSet, (TypedArray) fscVarN.u, i);
        try {
            if (typedArray.hasValue(0)) {
                this.c = typedArray.getResourceId(0, -1);
                w70 w70Var = this.b;
                Context context2 = view.getContext();
                int i2 = this.c;
                synchronized (w70Var) {
                    try {
                        colorStateListG = w70Var.a.g(context2, i2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (colorStateListG != null) {
                    g(colorStateListG);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(fscVarN.f(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(zh4.b(typedArray.getInt(2, -1), null));
            }
            fscVarN.p();
        } catch (Throwable th2) {
            fscVarN.p();
            throw th2;
        }
    }

    public final void e() {
        this.c = -1;
        g(null);
        a();
    }

    public final void f(int i) {
        ColorStateList colorStateListG;
        this.c = i;
        w70 w70Var = this.b;
        if (w70Var != null) {
            Context context = this.a.getContext();
            synchronized (w70Var) {
                colorStateListG = w70Var.a.g(context, i);
            }
        } else {
            colorStateListG = null;
        }
        g(colorStateListG);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            xbh xbhVar = this.d;
            if (xbhVar == null) {
                xbhVar = new xbh();
                this.d = xbhVar;
            }
            xbhVar.u = colorStateList;
            xbhVar.t = true;
        } else {
            this.d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        xbh xbhVar = this.e;
        if (xbhVar == null) {
            xbhVar = new xbh();
            this.e = xbhVar;
        }
        xbhVar.u = colorStateList;
        xbhVar.t = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        xbh xbhVar = this.e;
        if (xbhVar == null) {
            xbhVar = new xbh();
            this.e = xbhVar;
        }
        xbhVar.v = mode;
        xbhVar.q = true;
        a();
    }
}
