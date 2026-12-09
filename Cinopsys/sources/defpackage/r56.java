package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
public final class r56 implements l56 {
    public static final q56 F = new q56();
    public int A;
    public int B;
    public int C;
    public int D;
    public k5d E;
    public final lh4 a;
    public final py1 b;
    public final nzi c;
    public final Resources d;
    public final Rect e;
    public Paint f;
    public int g;
    public int h;
    public long i;
    public boolean j;
    public boolean k;
    public boolean l;
    public byte m;
    public byte n;
    public float o;
    public boolean p;
    public long q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public long w;
    public long x;
    public float y;
    public float z;

    public r56(lh4 lh4Var) {
        py1 py1Var = new py1();
        oy1 oy1Var = new oy1();
        this.a = lh4Var;
        this.b = py1Var;
        nzi nziVar = new nzi(lh4Var, py1Var, oy1Var);
        this.c = nziVar;
        this.d = lh4Var.getResources();
        this.e = new Rect();
        lh4Var.addView(nziVar);
        nziVar.setClipBounds(null);
        this.i = 0L;
        View.generateViewId();
        this.m = (byte) 3;
        this.n = (byte) 0;
        this.o = 1.0f;
        this.q = 9205357640488583168L;
        this.r = 1.0f;
        this.s = 1.0f;
        this.w = -72057594037927936L;
        this.x = -72057594037927936L;
    }

    @Override // defpackage.l56
    public final void A(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.w = j;
            l50.A(this.c, rn3.Y(j));
        }
    }

    @Override // defpackage.l56
    public final void B() {
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setColorFilter(null);
        S();
    }

    @Override // defpackage.l56
    public final void C(float f) {
        this.r = f;
        this.c.setScaleX(f);
    }

    @Override // defpackage.l56
    public final float D() {
        return this.c.getCameraDistance() / this.d.getDisplayMetrics().densityDpi;
    }

    @Override // defpackage.l56
    public final float E() {
        return this.t;
    }

    @Override // defpackage.l56
    public final void F(boolean z) {
        boolean z2 = false;
        this.l = z && !this.k;
        this.j = true;
        if (z && this.k) {
            z2 = true;
        }
        this.c.setClipToOutline(z2);
    }

    @Override // defpackage.l56
    public final float G() {
        return this.y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l56
    public final void H(int i) {
        this.n = i;
        S();
    }

    @Override // defpackage.l56
    public final void I(float f) {
        this.t = f;
        this.c.setTranslationX(f);
    }

    @Override // defpackage.l56
    public final void J(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.x = j;
            l50.B(this.c, rn3.Y(j));
        }
    }

    @Override // defpackage.l56
    public final Matrix K() {
        return this.c.getMatrix();
    }

    @Override // defpackage.l56
    public final void L(float f) {
        this.c.setCameraDistance(f * this.d.getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.l56
    public final float M() {
        return this.v;
    }

    @Override // defpackage.l56
    public final float N() {
        return this.s;
    }

    @Override // defpackage.l56
    public final void O(float f) {
        this.y = f;
        this.c.setRotationX(f);
    }

    @Override // defpackage.l56
    public final int P() {
        return this.m;
    }

    public final void Q(int i) {
        Paint paint = this.f;
        nzi nziVar = this.c;
        boolean z = true;
        if (i == 1) {
            nziVar.setLayerType(2, paint);
        } else if (i == 2) {
            nziVar.setLayerType(0, paint);
            z = false;
        } else {
            nziVar.setLayerType(0, paint);
        }
        nziVar.setCanUseCompositingLayer$androidx_compose_ui_ui_graphics(z);
    }

    public final void R() {
        boolean z = this.l;
        nzi nziVar = this.c;
        if (z || nziVar.getClipToOutline()) {
            this.j = true;
        }
        int i = this.g;
        int i2 = i - this.A;
        int i3 = this.h;
        int i4 = i3 - this.B;
        long j = this.i;
        nziVar.layout(i2, i4, i + ((int) (j >> 32)) + this.C, i3 + ((int) (j & 4294967295L)) + this.D);
    }

    public final void S() {
        byte b = this.n;
        if (b == 1 || this.m != 3) {
            Q(1);
        } else {
            Q(b);
        }
    }

    public final void T() {
        boolean z = this.p;
        nzi nziVar = this.c;
        if (z || rma.c(this.q, 9205357640488583168L)) {
            nziVar.setPivotX((((int) (this.i >> 32)) / 2.0f) + this.A);
            nziVar.setPivotY((((int) (this.i & 4294967295L)) / 2.0f) + this.B);
        } else {
            nziVar.setPivotX(Float.intBitsToFloat((int) (this.q >> 32)) + this.A);
            nziVar.setPivotY(Float.intBitsToFloat((int) (this.q & 4294967295L)) + this.B);
        }
    }

    @Override // defpackage.l56
    public final float a() {
        return this.o;
    }

    @Override // defpackage.l56
    public final float b() {
        return this.r;
    }

    @Override // defpackage.l56
    public final void c(float f) {
        this.v = f;
        this.c.setElevation(f);
    }

    @Override // defpackage.l56
    public final k5d d() {
        return this.E;
    }

    @Override // defpackage.l56
    public final void e(float f) {
        this.z = f;
        this.c.setRotation(f);
    }

    @Override // defpackage.l56
    public final void f(float f) {
        this.u = f;
        this.c.setTranslationY(f);
    }

    @Override // defpackage.l56
    public final void g(Outline outline, long j) {
        nzi nziVar = this.c;
        nziVar.w = outline;
        nziVar.invalidateOutline();
        if ((this.l || nziVar.getClipToOutline()) && outline != null) {
            nziVar.setClipToOutline(true);
            if (this.l) {
                this.l = false;
                this.j = true;
            }
        }
        this.k = outline != null;
    }

    @Override // defpackage.l56
    public final void h(k5d k5dVar) {
        this.E = k5dVar;
        if (Build.VERSION.SDK_INT >= 31) {
            zt.A(this.c, k5dVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l56
    public final void i(int i) {
        this.m = i;
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(es.q(i)));
        S();
    }

    @Override // defpackage.l56
    public final void j() {
        this.a.removeViewInLayout(this.c);
    }

    @Override // defpackage.l56
    public final void k(my1 my1Var) {
        Rect rect;
        boolean z = this.j;
        nzi nziVar = this.c;
        if (z) {
            if ((this.l || nziVar.getClipToOutline()) && !this.k) {
                rect = this.e;
                rect.left = 0;
                rect.top = 0;
                rect.right = nziVar.getWidth();
                rect.bottom = nziVar.getHeight();
            } else {
                rect = null;
            }
            nziVar.setClipBounds(rect);
        }
        if (gs.c(my1Var).isHardwareAccelerated()) {
            this.a.a(my1Var, nziVar, nziVar.getDrawingTime());
        }
    }

    @Override // defpackage.l56
    public final int l() {
        return this.n;
    }

    @Override // defpackage.l56
    public final dm2 m() {
        return null;
    }

    @Override // defpackage.l56
    public final void n(float f) {
        this.s = f;
        this.c.setScaleY(f);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.l56
    public final void o(w04 w04Var, eh7 eh7Var, j56 j56Var, h56 h56Var) {
        nzi nziVar = this.c;
        ViewParent parent = nziVar.getParent();
        lh4 lh4Var = this.a;
        if (parent == null) {
            lh4Var.addView(nziVar);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.A)) << 32) | (((long) Float.floatToRawIntBits(this.B)) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        nziVar.y = w04Var;
        nziVar.z = eh7Var;
        nziVar.A = h56Var;
        nziVar.B = j56Var;
        nziVar.C = fIntBitsToFloat;
        nziVar.D = fIntBitsToFloat2;
        if (nziVar.isAttachedToWindow()) {
            nziVar.setVisibility(4);
            nziVar.setVisibility(0);
            try {
                fs fsVar = this.b.a;
                q56 q56Var = F;
                Canvas canvas = fsVar.a;
                fsVar.a = q56Var;
                lh4Var.a(fsVar, nziVar, nziVar.getDrawingTime());
                fsVar.a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // defpackage.l56
    public final void p(int i, int i2, long j) {
        if (!a57.b(this.i, j)) {
            this.g = i;
            this.h = i2;
            this.i = j;
            R();
            return;
        }
        int i3 = this.g;
        nzi nziVar = this.c;
        if (i3 != i) {
            nziVar.offsetLeftAndRight(i - i3);
        }
        int i4 = this.h;
        if (i4 != i2) {
            nziVar.offsetTopAndBottom(i2 - i4);
        }
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.l56
    public final float q() {
        return 0.0f;
    }

    @Override // defpackage.l56
    public final float s() {
        return this.z;
    }

    @Override // defpackage.l56
    public final void t(long j) {
        this.q = j;
        this.p = (j & 9223372034707292159L) == 9205357640488583168L;
        T();
    }

    @Override // defpackage.l56
    public final long u() {
        return this.w;
    }

    @Override // defpackage.l56
    public final void v(float f) {
        this.o = f;
        this.c.setAlpha(f);
    }

    @Override // defpackage.l56
    public final void w(int i, int i2, int i3, int i4) {
        if (!(i >= 0 && i2 >= 0 && i3 >= 0 && i4 >= 0)) {
            StringBuilder sbS = cg5.s(i, i2, "Outsets cannot be negative! Left: ", ", Top: ", ", Right: ");
            sbS.append(i3);
            sbS.append(", Bottom: ");
            sbS.append(i4);
            i17.a(sbS.toString());
        }
        int i5 = this.A;
        if (i == i5 && i2 == this.B && i3 == this.C && i4 == this.D) {
            return;
        }
        boolean z = (i == i5 && i2 == this.B) ? false : true;
        this.A = i;
        this.B = i2;
        this.C = i3;
        this.D = i4;
        R();
        if (z) {
            T();
        }
    }

    @Override // defpackage.l56
    public final float x() {
        return this.u;
    }

    @Override // defpackage.l56
    public final void y() {
        this.c.setRotationY(0.0f);
    }

    @Override // defpackage.l56
    public final long z() {
        return this.x;
    }
}
