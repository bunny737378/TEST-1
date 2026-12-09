package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class nzi extends View {
    public static final x64 E = new x64((byte) 3);
    public gt5 A;
    public j56 B;
    public float C;
    public float D;
    public final lh4 q;
    public final py1 t;
    public final oy1 u;
    public boolean v;
    public Outline w;
    public boolean x;
    public w04 y;
    public eh7 z;

    public nzi(lh4 lh4Var, py1 py1Var, oy1 oy1Var) {
        super(lh4Var.getContext());
        this.q = lh4Var;
        this.t = py1Var;
        this.u = oy1Var;
        setOutlineProvider(E);
        this.x = true;
        this.y = rn3.a;
        this.z = eh7.q;
        this.A = akd.G;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.C;
        oy1 oy1Var = this.u;
        py1 py1Var = this.t;
        if (f > 0.0f || this.D > 0.0f) {
            int iSave = canvas.save();
            canvas.translate(this.C, this.D);
            fs fsVar = py1Var.a;
            Canvas canvas2 = fsVar.a;
            fsVar.a = canvas;
            w04 w04Var = this.y;
            eh7 eh7Var = this.z;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(getWidth())) << 32) | (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L);
            j56 j56Var = this.B;
            gt5 gt5Var = this.A;
            ai2 ai2Var = oy1Var.t;
            ai2 ai2Var2 = oy1Var.t;
            w04 w04VarB = ai2Var.b();
            eh7 eh7VarJ = ai2Var2.J();
            my1 my1VarH = ai2Var2.H();
            long jO = ai2Var2.O();
            j56 j56Var2 = (j56) ai2Var2.u;
            ai2Var2.h0(w04Var);
            ai2Var2.i0(eh7Var);
            ai2Var2.g0(fsVar);
            ai2Var2.j0(jFloatToRawIntBits);
            ai2Var2.u = j56Var;
            fsVar.j();
            try {
                gt5Var.j(oy1Var);
                fsVar.q();
                ai2Var2.h0(w04VarB);
                ai2Var2.i0(eh7VarJ);
                ai2Var2.g0(my1VarH);
                ai2Var2.j0(jO);
                ai2Var2.u = j56Var2;
                py1Var.a.a = canvas2;
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                fsVar.q();
                ai2Var2.h0(w04VarB);
                ai2Var2.i0(eh7VarJ);
                ai2Var2.g0(my1VarH);
                ai2Var2.j0(jO);
                ai2Var2.u = j56Var2;
                throw th;
            }
        } else {
            fs fsVar2 = py1Var.a;
            Canvas canvas3 = fsVar2.a;
            fsVar2.a = canvas;
            w04 w04Var2 = this.y;
            eh7 eh7Var2 = this.z;
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(getWidth())) << 32) | (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L);
            j56 j56Var3 = this.B;
            gt5 gt5Var2 = this.A;
            ai2 ai2Var3 = oy1Var.t;
            ai2 ai2Var4 = oy1Var.t;
            w04 w04VarB2 = ai2Var3.b();
            eh7 eh7VarJ2 = ai2Var4.J();
            my1 my1VarH2 = ai2Var4.H();
            long jO2 = ai2Var4.O();
            j56 j56Var4 = (j56) ai2Var4.u;
            ai2Var4.h0(w04Var2);
            ai2Var4.i0(eh7Var2);
            ai2Var4.g0(fsVar2);
            ai2Var4.j0(jFloatToRawIntBits2);
            ai2Var4.u = j56Var3;
            fsVar2.j();
            try {
                gt5Var2.j(oy1Var);
                fsVar2.q();
                ai2Var4.h0(w04VarB2);
                ai2Var4.i0(eh7VarJ2);
                ai2Var4.g0(my1VarH2);
                ai2Var4.j0(jO2);
                ai2Var4.u = j56Var4;
                py1Var.a.a = canvas3;
            } catch (Throwable th2) {
                fsVar2.q();
                ai2Var4.h0(w04VarB2);
                ai2Var4.i0(eh7VarJ2);
                ai2Var4.g0(my1VarH2);
                ai2Var4.j0(jO2);
                ai2Var4.u = j56Var4;
                throw th2;
            }
        }
        this.v = false;
    }

    public final boolean getCanUseCompositingLayer$androidx_compose_ui_ui_graphics() {
        return this.x;
    }

    public final py1 getCanvasHolder() {
        return this.t;
    }

    public final View getOwnerView() {
        return this.q;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.x;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.v) {
            return;
        }
        this.v = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$androidx_compose_ui_ui_graphics(boolean z) {
        if (this.x != z) {
            this.x = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.v = z;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
