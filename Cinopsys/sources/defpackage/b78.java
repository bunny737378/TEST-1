package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class b78 implements View.OnTouchListener {
    public static final int I = ViewConfiguration.getTapTimeout();
    public final float[] A;
    public final float[] B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final dk4 H;
    public final bo0 q;
    public final AccelerateInterpolator t;
    public final dk4 u;
    public m70 v;
    public final float[] w;
    public final float[] x;
    public final int y;
    public final float[] z;

    public b78(dk4 dk4Var) {
        bo0 bo0Var = new bo0();
        bo0Var.d = Long.MIN_VALUE;
        bo0Var.f = -1L;
        bo0Var.e = 0L;
        this.q = bo0Var;
        this.t = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.w = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.x = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.z = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.A = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.B = fArr5;
        this.u = dk4Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.y = I;
        bo0Var.a = (short) 500;
        bo0Var.b = (short) 500;
        this.H = dk4Var;
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(float f, float f2, float f3, int i) {
        float fB;
        float interpolation;
        float fB2 = b(this.w[i] * f2, 0.0f, this.x[i]);
        float fC = c(f2 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.t;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f4 = this.z[i];
            float f5 = this.A[i];
            float f6 = this.B[i];
            float f7 = f4 * f3;
            return fB > 0.0f ? b(fB * f7, f5, f6) : -b((-fB) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f8 = this.z[i];
        float f9 = this.A[i];
        float f10 = this.B[i];
        float f11 = f8 * f3;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 != 0.0f && f < f2) {
            if (f >= 0.0f) {
                return 1.0f - (f / f2);
            }
            if (this.F) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i = 0;
        if (this.D) {
            this.F = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        bo0 bo0Var = this.q;
        int i2 = (int) (jCurrentAnimationTimeMillis - bo0Var.d);
        short s = bo0Var.b;
        if (i2 > s) {
            i = s;
        } else if (i2 >= 0) {
            i = i2;
        }
        bo0Var.h = i;
        bo0Var.g = bo0Var.a(jCurrentAnimationTimeMillis);
        bo0Var.f = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        dk4 dk4Var;
        int count;
        float f = this.q.c;
        int iAbs = (int) (f / Math.abs(f));
        if (iAbs != 0 && (count = (dk4Var = this.H).getCount()) != 0) {
            int childCount = dk4Var.getChildCount();
            int firstVisiblePosition = dk4Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && dk4Var.getChildAt(0).getTop() >= 0)) : !(i >= count && dk4Var.getChildAt(childCount - 1).getBottom() <= dk4Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r0 == 3) goto L10;
     */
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
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            boolean r0 = r8.G
            r1 = 0
            if (r0 == 0) goto L72
            int r0 = r10.getActionMasked()
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L18
            if (r0 == r3) goto L14
            if (r0 == r2) goto L1c
            r9 = 3
            if (r0 != r9) goto L72
        L14:
            r8.d()
            return r1
        L18:
            r8.E = r3
            r8.C = r1
        L1c:
            float r0 = r10.getX()
            int r4 = r9.getWidth()
            float r4 = (float) r4
            dk4 r5 = r8.u
            int r6 = r5.getWidth()
            float r6 = (float) r6
            r8.a(r0, r4, r6, r1)
            float r10 = r10.getY()
            int r9 = r9.getHeight()
            float r9 = (float) r9
            int r0 = r5.getHeight()
            float r0 = (float) r0
            float r9 = r8.a(r10, r9, r0, r3)
            bo0 r10 = r8.q
            r10.c = r9
            boolean r9 = r8.F
            if (r9 != 0) goto L72
            boolean r9 = r8.e()
            if (r9 == 0) goto L72
            m70 r9 = r8.v
            if (r9 != 0) goto L5a
            m70 r9 = new m70
            r9.<init>(r8, r2)
            r8.v = r9
        L5a:
            r8.F = r3
            r8.D = r3
            boolean r10 = r8.C
            if (r10 != 0) goto L6d
            int r10 = r8.y
            if (r10 <= 0) goto L6d
            long r6 = (long) r10
            java.util.WeakHashMap r10 = defpackage.dzi.a
            r5.postOnAnimationDelayed(r9, r6)
            goto L70
        L6d:
            r9.run()
        L70:
            r8.C = r3
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b78.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
