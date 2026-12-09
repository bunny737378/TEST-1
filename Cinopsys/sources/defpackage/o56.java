package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class o56 implements l56 {
    public boolean A;
    public int B;
    public int C;
    public k5d D;
    public byte E;
    public final py1 a;
    public final oy1 b;
    public final RenderNode c;
    public long d;
    public Paint e;
    public Matrix f;
    public boolean g;
    public float h;
    public byte i;
    public long j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public long p;
    public long q;
    public float r;
    public float s;
    public float t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public int y;
    public boolean z;

    public o56() {
        py1 py1Var = new py1();
        oy1 oy1Var = new oy1();
        this.a = py1Var;
        this.b = oy1Var;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.c = renderNode;
        this.d = 0L;
        renderNode.setClipToBounds(false);
        R(renderNode, 0);
        this.h = 1.0f;
        this.i = (byte) 3;
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        this.p = -72057594037927936L;
        this.q = -72057594037927936L;
        this.t = 8.0f;
        this.E = (byte) 0;
    }

    @Override // defpackage.l56
    public final void A(long j) {
        this.p = j;
        this.c.setAmbientShadowColor(rn3.Y(j));
    }

    @Override // defpackage.l56
    public final void B() {
        Paint paint = this.e;
        if (paint == null) {
            paint = new Paint();
            this.e = paint;
        }
        paint.setColorFilter(null);
        S();
    }

    @Override // defpackage.l56
    public final void C(float f) {
        this.k = f;
        this.c.setScaleX(f);
    }

    @Override // defpackage.l56
    public final float D() {
        return this.t;
    }

    @Override // defpackage.l56
    public final float E() {
        return this.m;
    }

    @Override // defpackage.l56
    public final void F(boolean z) {
        this.u = z;
        Q();
    }

    @Override // defpackage.l56
    public final float G() {
        return this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l56
    public final void H(int i) {
        this.E = i;
        S();
    }

    @Override // defpackage.l56
    public final void I(float f) {
        this.m = f;
        this.c.setTranslationX(f);
    }

    @Override // defpackage.l56
    public final void J(long j) {
        this.q = j;
        this.c.setSpotShadowColor(rn3.Y(j));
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
        this.t = f;
        this.c.setCameraDistance(f);
    }

    @Override // defpackage.l56
    public final float M() {
        return this.o;
    }

    @Override // defpackage.l56
    public final float N() {
        return this.l;
    }

    @Override // defpackage.l56
    public final void O(float f) {
        this.r = f;
        this.c.setRotationX(f);
    }

    @Override // defpackage.l56
    public final int P() {
        return this.i;
    }

    public final void Q() {
        boolean z = this.u;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.z) {
            this.z = z3;
            this.c.setClipToBounds(z3);
        }
        if (z2 != this.A) {
            this.A = z2;
            this.c.setClipToOutline(z2);
        }
    }

    public final void R(RenderNode renderNode, int i) {
        Paint paint = this.e;
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, paint);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void S() {
        byte b = this.E;
        if (b != 1 && this.i == 3 && this.D == null) {
            R(this.c, b);
        } else {
            R(this.c, 1);
        }
    }

    public final void T() {
        long j = this.j;
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.c;
        if (j2 == 9205357640488583168L) {
            renderNode.setPivotX((Float.intBitsToFloat((int) (this.d >> 32)) / 2.0f) + this.v);
            this.c.setPivotY((Float.intBitsToFloat((int) (this.d & 4294967295L)) / 2.0f) + this.w);
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)) + this.v);
            this.c.setPivotY(Float.intBitsToFloat((int) (this.j & 4294967295L)) + this.w);
        }
    }

    public final void U() {
        RenderNode renderNode = this.c;
        int i = this.B;
        renderNode.setPosition(i - this.v, this.C - this.w, i + ((int) Float.intBitsToFloat((int) (this.d >> 32))) + this.x, this.C + ((int) Float.intBitsToFloat((int) (this.d & 4294967295L))) + this.y);
    }

    @Override // defpackage.l56
    public final float a() {
        return this.h;
    }

    @Override // defpackage.l56
    public final float b() {
        return this.k;
    }

    @Override // defpackage.l56
    public final void c(float f) {
        this.o = f;
        this.c.setElevation(f);
    }

    @Override // defpackage.l56
    public final k5d d() {
        return this.D;
    }

    @Override // defpackage.l56
    public final void e(float f) {
        this.s = f;
        this.c.setRotationZ(f);
    }

    @Override // defpackage.l56
    public final void f(float f) {
        this.n = f;
        this.c.setTranslationY(f);
    }

    @Override // defpackage.l56
    public final void g(Outline outline, long j) {
        this.c.setOutline(outline);
        this.g = outline != null;
        Q();
    }

    @Override // defpackage.l56
    public final void h(k5d k5dVar) {
        this.D = k5dVar;
        if (Build.VERSION.SDK_INT >= 31) {
            ad4.i(this.c, k5dVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l56
    public final void i(int i) {
        this.i = i;
        Paint paint = this.e;
        if (paint == null) {
            paint = new Paint();
            this.e = paint;
        }
        paint.setBlendMode(es.n(i));
        S();
    }

    @Override // defpackage.l56
    public final void j() {
        this.c.discardDisplayList();
    }

    @Override // defpackage.l56
    public final void k(my1 my1Var) {
        gs.c(my1Var).drawRenderNode(this.c);
    }

    @Override // defpackage.l56
    public final int l() {
        return this.E;
    }

    @Override // defpackage.l56
    public final dm2 m() {
        return null;
    }

    @Override // defpackage.l56
    public final void n(float f) {
        this.l = f;
        this.c.setScaleY(f);
    }

    @Override // defpackage.l56
    public final void o(w04 w04Var, eh7 eh7Var, j56 j56Var, h56 h56Var) {
        oy1 oy1Var = this.b;
        RecordingCanvas recordingCanvasBeginRecording = this.c.beginRecording();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.v)) << 32) | (((long) Float.floatToRawIntBits(this.w)) & 4294967295L);
        try {
            py1 py1Var = this.a;
            fs fsVar = py1Var.a;
            Canvas canvas = fsVar.a;
            fsVar.a = recordingCanvasBeginRecording;
            ai2 ai2Var = oy1Var.t;
            ai2Var.h0(w04Var);
            ai2Var.i0(eh7Var);
            ai2Var.u = j56Var;
            ai2Var.j0(this.d);
            ai2Var.g0(fsVar);
            if (this.v > 0.0f || this.w > 0.0f) {
                int i = (int) (jFloatToRawIntBits >> 32);
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                fsVar.p(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                h56Var.j(oy1Var);
                fsVar.p(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            } else {
                h56Var.j(oy1Var);
            }
            py1Var.a.a = canvas;
        } finally {
            this.c.endRecording();
        }
    }

    @Override // defpackage.l56
    public final void p(int i, int i2, long j) {
        this.B = i;
        this.C = i2;
        boolean zA = ysf.a(this.d, d26.P(j));
        this.d = d26.P(j);
        U();
        if (zA || !rma.c(this.j, 9205357640488583168L)) {
            return;
        }
        this.c.setPivotX((((int) (j >> 32)) / 2.0f) + this.v);
        this.c.setPivotY((((int) (j & 4294967295L)) / 2.0f) + this.w);
    }

    @Override // defpackage.l56
    public final float q() {
        return 0.0f;
    }

    @Override // defpackage.l56
    public final boolean r() {
        return this.c.hasDisplayList();
    }

    @Override // defpackage.l56
    public final float s() {
        return this.s;
    }

    @Override // defpackage.l56
    public final void t(long j) {
        this.j = j;
        T();
    }

    @Override // defpackage.l56
    public final long u() {
        return this.p;
    }

    @Override // defpackage.l56
    public final void v(float f) {
        this.h = f;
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
        int i5 = this.v;
        if (i == i5 && i2 == this.w && i3 == this.x && i4 == this.y) {
            return;
        }
        boolean z = (i == i5 && i2 == this.w) ? false : true;
        this.v = i;
        this.w = i2;
        this.x = i3;
        this.y = i4;
        U();
        if (z) {
            T();
        }
    }

    @Override // defpackage.l56
    public final float x() {
        return this.n;
    }

    @Override // defpackage.l56
    public final void y() {
        this.c.setRotationY(0.0f);
    }

    @Override // defpackage.l56
    public final long z() {
        return this.q;
    }
}
