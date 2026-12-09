package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class n56 implements l56 {
    public static final AtomicBoolean H = new AtomicBoolean(true);
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    public k5d G;
    public final py1 a;
    public final oy1 b;
    public final RenderNode c;
    public long d;
    public Paint e;
    public Matrix f;
    public boolean g;
    public long h;
    public byte i;
    public byte j;
    public float k;
    public boolean l;
    public long m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public long s;
    public long t;
    public float u;
    public float v;
    public float w;
    public boolean x;
    public int y;
    public int z;

    public n56(gt gtVar, py1 py1Var, oy1 oy1Var) {
        this.a = py1Var;
        this.b = oy1Var;
        RenderNode renderNodeCreate = RenderNode.create("Compose", gtVar);
        this.c = renderNodeCreate;
        this.d = 0L;
        this.h = 0L;
        if (H.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                t5d.c(renderNodeCreate, t5d.a(renderNodeCreate));
                t5d.d(renderNodeCreate, t5d.b(renderNodeCreate));
            }
            s5d.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        R(0);
        this.i = (byte) 0;
        this.j = (byte) 3;
        this.k = 1.0f;
        this.m = 9205357640488583168L;
        this.n = 1.0f;
        this.o = 1.0f;
        this.s = -72057594037927936L;
        this.t = -72057594037927936L;
        this.w = 8.0f;
    }

    @Override // defpackage.l56
    public final void A(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.s = j;
            t5d.c(this.c, rn3.Y(j));
        }
    }

    @Override // defpackage.l56
    public final void B() {
        S();
    }

    @Override // defpackage.l56
    public final void C(float f) {
        this.n = f;
        this.c.setScaleX(f);
    }

    @Override // defpackage.l56
    public final float D() {
        return this.w;
    }

    @Override // defpackage.l56
    public final float E() {
        return this.p;
    }

    @Override // defpackage.l56
    public final void F(boolean z) {
        this.x = z;
        Q();
    }

    @Override // defpackage.l56
    public final float G() {
        return this.u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l56
    public final void H(int i) {
        this.i = i;
        S();
    }

    @Override // defpackage.l56
    public final void I(float f) {
        this.p = f;
        this.c.setTranslationX(f);
    }

    @Override // defpackage.l56
    public final void J(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.t = j;
            t5d.d(this.c, rn3.Y(j));
        }
    }

    @Override // defpackage.l56
    public final Matrix K() {
        Matrix matrix = this.f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f = matrix;
        }
        this.c.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.l56
    public final void L(float f) {
        this.w = f;
        this.c.setCameraDistance(-f);
    }

    @Override // defpackage.l56
    public final float M() {
        return this.r;
    }

    @Override // defpackage.l56
    public final float N() {
        return this.o;
    }

    @Override // defpackage.l56
    public final void O(float f) {
        this.u = f;
        this.c.setRotationX(f);
    }

    @Override // defpackage.l56
    public final int P() {
        return this.j;
    }

    public final void Q() {
        boolean z = this.x;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.C) {
            this.C = z3;
            this.c.setClipToBounds(z3);
        }
        if (z2 != this.D) {
            this.D = z2;
            this.c.setClipToOutline(z2);
        }
    }

    public final void R(int i) {
        RenderNode renderNode = this.c;
        if (i == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.e);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.e);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.e);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void S() {
        byte b = this.i;
        if (b == 1 || this.j != 3) {
            R(1);
        } else {
            R(b);
        }
    }

    public final void T() {
        long j = this.m;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.l = true;
            this.c.setPivotX((((int) (this.d >> 32)) / 2.0f) + this.y);
            this.c.setPivotY((((int) (this.d & 4294967295L)) / 2.0f) + this.z);
        } else {
            this.l = false;
            this.c.setPivotX(Float.intBitsToFloat((int) (j >> 32)) + this.y);
            this.c.setPivotY(Float.intBitsToFloat((int) (this.m & 4294967295L)) + this.z);
        }
    }

    public final void U() {
        RenderNode renderNode = this.c;
        int i = this.E;
        int i2 = i - this.y;
        int i3 = this.F;
        int i4 = i3 - this.z;
        long j = this.d;
        renderNode.setLeftTopRightBottom(i2, i4, i + ((int) (j >> 32)) + this.A, i3 + ((int) (j & 4294967295L)) + this.B);
    }

    @Override // defpackage.l56
    public final float a() {
        return this.k;
    }

    @Override // defpackage.l56
    public final float b() {
        return this.n;
    }

    @Override // defpackage.l56
    public final void c(float f) {
        this.r = f;
        this.c.setElevation(f);
    }

    @Override // defpackage.l56
    public final k5d d() {
        return this.G;
    }

    @Override // defpackage.l56
    public final void e(float f) {
        this.v = f;
        this.c.setRotation(f);
    }

    @Override // defpackage.l56
    public final void f(float f) {
        this.q = f;
        this.c.setTranslationY(f);
    }

    @Override // defpackage.l56
    public final void g(Outline outline, long j) {
        this.h = j;
        this.c.setOutline(outline);
        this.g = outline != null;
        Q();
    }

    @Override // defpackage.l56
    public final void h(k5d k5dVar) {
        this.G = k5dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l56
    public final void i(int i) {
        if (this.j == i) {
            return;
        }
        this.j = i;
        Paint paint = this.e;
        if (paint == null) {
            paint = new Paint();
            this.e = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(es.q(i)));
        S();
    }

    @Override // defpackage.l56
    public final void j() {
        s5d.a(this.c);
    }

    @Override // defpackage.l56
    public final void k(my1 my1Var) {
        DisplayListCanvas displayListCanvasC = gs.c(my1Var);
        displayListCanvasC.getClass();
        displayListCanvasC.drawRenderNode(this.c);
    }

    @Override // defpackage.l56
    public final int l() {
        return this.i;
    }

    @Override // defpackage.l56
    public final dm2 m() {
        return null;
    }

    @Override // defpackage.l56
    public final void n(float f) {
        this.o = f;
        this.c.setScaleY(f);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00d4 A[Catch: all -> 0x016b, TRY_LEAVE, TryCatch #4 {all -> 0x016b, blocks: (B:10:0x0086, B:12:0x00a4, B:22:0x0140, B:14:0x00b8, B:15:0x00cb, B:19:0x00d4, B:21:0x0120, B:11:0x00a1), top: B:45:0x0063, inners: #2 }] */
    @Override // defpackage.l56
    public final void o(w04 w04Var, eh7 eh7Var, j56 j56Var, h56 h56Var) throws Throwable {
        DisplayListCanvas displayListCanvas;
        DisplayListCanvas displayListCanvas2;
        w04 w04VarB;
        eh7 eh7VarJ;
        my1 my1VarH;
        long jO;
        j56 j56Var2;
        DisplayListCanvas displayListCanvasStart = this.c.start(Math.max(((int) (this.d >> 32)) + this.y + this.A, (int) (this.h >> 32)), Math.max(((int) (this.d & 4294967295L)) + this.z + this.B, (int) (this.h & 4294967295L)));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.y)) << 32) | (((long) Float.floatToRawIntBits(this.z)) & 4294967295L);
        try {
            py1 py1Var = this.a;
            fs fsVar = py1Var.a;
            Canvas canvas = fsVar.a;
            fsVar.a = (Canvas) displayListCanvasStart;
            float f = this.y;
            oy1 oy1Var = this.b;
            try {
                if (f <= 0.0f) {
                    try {
                        if (this.z <= 0.0f) {
                            long jP = d26.P(this.d);
                            ai2 ai2Var = oy1Var.t;
                            ai2 ai2Var2 = oy1Var.t;
                            w04 w04VarB2 = ai2Var.b();
                            eh7 eh7VarJ2 = ai2Var2.J();
                            my1 my1VarH2 = ai2Var2.H();
                            displayListCanvas2 = displayListCanvasStart;
                            long jO2 = ai2Var2.O();
                            j56 j56Var3 = (j56) ai2Var2.u;
                            ai2Var2.h0(w04Var);
                            ai2Var2.i0(eh7Var);
                            ai2Var2.g0(fsVar);
                            ai2Var2.j0(jP);
                            ai2Var2.u = j56Var;
                            fsVar.j();
                            try {
                                h56Var.j(oy1Var);
                                fsVar.q();
                                ai2Var2.h0(w04VarB2);
                                ai2Var2.i0(eh7VarJ2);
                                ai2Var2.g0(my1VarH2);
                                ai2Var2.j0(jO2);
                                ai2Var2.u = j56Var3;
                            } catch (Throwable th) {
                                fsVar.q();
                                ai2 ai2Var3 = oy1Var.t;
                                ai2Var3.h0(w04VarB2);
                                ai2Var3.i0(eh7VarJ2);
                                ai2Var3.g0(my1VarH2);
                                ai2Var3.j0(jO2);
                                ai2Var3.u = j56Var3;
                                throw th;
                            }
                        } else {
                            displayListCanvas2 = displayListCanvasStart;
                            int i = (int) (jFloatToRawIntBits >> 32);
                            int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                            fsVar.p(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                            long jP2 = d26.P(this.d);
                            ai2 ai2Var4 = oy1Var.t;
                            ai2 ai2Var5 = oy1Var.t;
                            w04VarB = ai2Var4.b();
                            eh7VarJ = ai2Var5.J();
                            my1VarH = ai2Var5.H();
                            jO = ai2Var5.O();
                            j56Var2 = (j56) ai2Var5.u;
                            ai2Var5.h0(w04Var);
                            ai2Var5.i0(eh7Var);
                            ai2Var5.g0(fsVar);
                            ai2Var5.j0(jP2);
                            ai2Var5.u = j56Var;
                            fsVar.j();
                            try {
                                h56Var.j(oy1Var);
                                fsVar.q();
                                ai2Var5.h0(w04VarB);
                                ai2Var5.i0(eh7VarJ);
                                ai2Var5.g0(my1VarH);
                                ai2Var5.j0(jO);
                                ai2Var5.u = j56Var2;
                                fsVar.p(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
                            } catch (Throwable th2) {
                                displayListCanvas = displayListCanvas2;
                                try {
                                    fsVar.q();
                                    ai2 ai2Var6 = oy1Var.t;
                                    ai2Var6.h0(w04VarB);
                                    ai2Var6.i0(eh7VarJ);
                                    ai2Var6.g0(my1VarH);
                                    ai2Var6.j0(jO);
                                    ai2Var6.u = j56Var2;
                                    throw th2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    this.c.end(displayListCanvas);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        displayListCanvas2 = displayListCanvasStart;
                        displayListCanvas = displayListCanvas2;
                        this.c.end(displayListCanvas);
                        throw th;
                    }
                } else {
                    displayListCanvas2 = displayListCanvasStart;
                    int i3 = (int) (jFloatToRawIntBits >> 32);
                    int i4 = (int) (jFloatToRawIntBits & 4294967295L);
                    fsVar.p(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    long jP3 = d26.P(this.d);
                    ai2 ai2Var7 = oy1Var.t;
                    ai2 ai2Var8 = oy1Var.t;
                    w04VarB = ai2Var7.b();
                    eh7VarJ = ai2Var8.J();
                    my1VarH = ai2Var8.H();
                    jO = ai2Var8.O();
                    j56Var2 = (j56) ai2Var8.u;
                    ai2Var8.h0(w04Var);
                    ai2Var8.i0(eh7Var);
                    ai2Var8.g0(fsVar);
                    ai2Var8.j0(jP3);
                    ai2Var8.u = j56Var;
                    fsVar.j();
                    h56Var.j(oy1Var);
                    fsVar.q();
                    ai2Var8.h0(w04VarB);
                    ai2Var8.i0(eh7VarJ);
                    ai2Var8.g0(my1VarH);
                    ai2Var8.j0(jO);
                    ai2Var8.u = j56Var2;
                    fsVar.p(-Float.intBitsToFloat(i3), -Float.intBitsToFloat(i4));
                }
                py1Var.a.a = canvas;
                this.c.end(displayListCanvas2);
            } catch (Throwable th5) {
                th = th5;
                displayListCanvas = displayListCanvas2;
                this.c.end(displayListCanvas);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            displayListCanvas = displayListCanvasStart;
        }
    }

    @Override // defpackage.l56
    public final void p(int i, int i2, long j) {
        this.E = i;
        this.F = i2;
        boolean zB = a57.b(this.d, j);
        this.d = j;
        U();
        if (zB) {
            return;
        }
        if (this.l || rma.c(this.m, 9205357640488583168L)) {
            this.c.setPivotX((((int) (j >> 32)) / 2.0f) + this.y);
            this.c.setPivotY((((int) (j & 4294967295L)) / 2.0f) + this.z);
        }
    }

    @Override // defpackage.l56
    public final float q() {
        return 0.0f;
    }

    @Override // defpackage.l56
    public final boolean r() {
        return this.c.isValid();
    }

    @Override // defpackage.l56
    public final float s() {
        return this.v;
    }

    @Override // defpackage.l56
    public final void t(long j) {
        this.m = j;
        T();
    }

    @Override // defpackage.l56
    public final long u() {
        return this.s;
    }

    @Override // defpackage.l56
    public final void v(float f) {
        this.k = f;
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
        int i5 = this.y;
        if (i == i5 && i2 == this.z && i3 == this.A && i4 == this.B) {
            return;
        }
        boolean z = (i == i5 && i2 == this.z) ? false : true;
        this.y = i;
        this.z = i2;
        this.A = i3;
        this.B = i4;
        U();
        if (z) {
            T();
        }
    }

    @Override // defpackage.l56
    public final float x() {
        return this.q;
    }

    @Override // defpackage.l56
    public final void y() {
        this.c.setRotationY(0.0f);
    }

    @Override // defpackage.l56
    public final long z() {
        return this.t;
    }

    public /* synthetic */ n56(gt gtVar) {
        this(gtVar, new py1(), new oy1());
    }
}
