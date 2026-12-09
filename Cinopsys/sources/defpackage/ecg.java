package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class ecg extends sz3 implements nh4 {
    public final vu I;
    public final wl4 J;
    public RenderNode K;

    public ecg(vjg vjgVar, vu vuVar, wl4 wl4Var) {
        this.I = vuVar;
        this.J = wl4Var;
        t1(vjgVar);
    }

    public static boolean w1(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        boolean zW1;
        float f;
        oy1 oy1Var = ei7Var.q;
        long jI = oy1Var.i();
        vu vuVar = this.I;
        vuVar.j(jI);
        Canvas canvasC = gs.c(oy1Var.t.H());
        vuVar.d.getValue();
        if (ysf.c(oy1Var.i())) {
            ei7Var.a();
            return;
        }
        boolean zIsHardwareAccelerated = canvasC.isHardwareAccelerated();
        wl4 wl4Var = this.J;
        if (!zIsHardwareAccelerated) {
            EdgeEffect edgeEffect = wl4Var.d;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = wl4Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = wl4Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = wl4Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = wl4Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = wl4Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = wl4Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = wl4Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            ei7Var.a();
            return;
        }
        float fN0 = oy1Var.N0(30.0f);
        boolean z = wl4.f(wl4Var.d) || wl4.g(wl4Var.h) || wl4.f(wl4Var.e) || wl4.g(wl4Var.i);
        boolean z2 = wl4.f(wl4Var.f) || wl4.g(wl4Var.j) || wl4.f(wl4Var.g) || wl4.g(wl4Var.k);
        if (z) {
            if (z2) {
                x1().setPosition(0, 0, canvasC.getWidth(), canvasC.getHeight());
            } else {
                x1().setPosition(0, 0, canvasC.getWidth() + (ul8.R(fN0) << 1), canvasC.getHeight());
            }
        } else {
            if (!z2) {
                ei7Var.a();
                return;
            }
            x1().setPosition(0, 0, canvasC.getWidth(), canvasC.getHeight() + (ul8.R(fN0) << 1));
        }
        RecordingCanvas recordingCanvasBeginRecording = x1().beginRecording();
        boolean zG = wl4.g(wl4Var.j);
        dsa dsaVar = dsa.t;
        if (zG) {
            EdgeEffect edgeEffectA = wl4Var.j;
            if (edgeEffectA == null) {
                edgeEffectA = wl4Var.a(dsaVar);
                wl4Var.j = edgeEffectA;
            }
            w1(90.0f, edgeEffectA, recordingCanvasBeginRecording);
            edgeEffectA.finish();
        }
        if (wl4.f(wl4Var.f)) {
            EdgeEffect edgeEffectC = wl4Var.c();
            zW1 = w1(270.0f, edgeEffectC, recordingCanvasBeginRecording);
            if (wl4.g(wl4Var.f)) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (vuVar.c() & 4294967295L));
                EdgeEffect edgeEffectA2 = wl4Var.j;
                if (edgeEffectA2 == null) {
                    edgeEffectA2 = wl4Var.a(dsaVar);
                    wl4Var.j = edgeEffectA2;
                }
                hz1.n0(edgeEffectA2, hz1.e0(edgeEffectC), 1.0f - fIntBitsToFloat);
            }
        } else {
            zW1 = false;
        }
        boolean zG2 = wl4.g(wl4Var.h);
        dsa dsaVar2 = dsa.q;
        if (zG2) {
            EdgeEffect edgeEffectA3 = wl4Var.h;
            if (edgeEffectA3 == null) {
                edgeEffectA3 = wl4Var.a(dsaVar2);
                wl4Var.h = edgeEffectA3;
            }
            w1(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
            edgeEffectA3.finish();
        }
        if (wl4.f(wl4Var.d)) {
            EdgeEffect edgeEffectE = wl4Var.e();
            zW1 = w1(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zW1;
            if (wl4.g(wl4Var.d)) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (vuVar.c() >> 32));
                EdgeEffect edgeEffectA4 = wl4Var.h;
                if (edgeEffectA4 == null) {
                    edgeEffectA4 = wl4Var.a(dsaVar2);
                    wl4Var.h = edgeEffectA4;
                }
                hz1.n0(edgeEffectA4, hz1.e0(edgeEffectE), fIntBitsToFloat2);
            }
        }
        if (wl4.g(wl4Var.k)) {
            EdgeEffect edgeEffectA5 = wl4Var.k;
            if (edgeEffectA5 == null) {
                edgeEffectA5 = wl4Var.a(dsaVar);
                wl4Var.k = edgeEffectA5;
            }
            w1(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
            edgeEffectA5.finish();
        }
        if (wl4.f(wl4Var.g)) {
            EdgeEffect edgeEffectD = wl4Var.d();
            zW1 = w1(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zW1;
            if (wl4.g(wl4Var.g)) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (vuVar.c() & 4294967295L));
                EdgeEffect edgeEffectA6 = wl4Var.k;
                if (edgeEffectA6 == null) {
                    edgeEffectA6 = wl4Var.a(dsaVar);
                    wl4Var.k = edgeEffectA6;
                }
                hz1.n0(edgeEffectA6, hz1.e0(edgeEffectD), fIntBitsToFloat3);
            }
        }
        if (wl4.g(wl4Var.i)) {
            EdgeEffect edgeEffectA7 = wl4Var.i;
            if (edgeEffectA7 == null) {
                edgeEffectA7 = wl4Var.a(dsaVar2);
                wl4Var.i = edgeEffectA7;
            }
            f = 0.0f;
            w1(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
            edgeEffectA7.finish();
        } else {
            f = 0.0f;
        }
        if (wl4.f(wl4Var.e)) {
            EdgeEffect edgeEffectB = wl4Var.b();
            boolean z3 = w1(180.0f, edgeEffectB, recordingCanvasBeginRecording) || zW1;
            if (wl4.g(wl4Var.e)) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (vuVar.c() >> 32));
                EdgeEffect edgeEffectA8 = wl4Var.i;
                if (edgeEffectA8 == null) {
                    edgeEffectA8 = wl4Var.a(dsaVar2);
                    wl4Var.i = edgeEffectA8;
                }
                hz1.n0(edgeEffectA8, hz1.e0(edgeEffectB), 1.0f - fIntBitsToFloat4);
            }
            zW1 = z3;
        }
        if (zW1) {
            vuVar.d();
        }
        float f2 = z2 ? f : fN0;
        if (z) {
            fN0 = f;
        }
        eh7 layoutDirection = ei7Var.getLayoutDirection();
        fs fsVarB = gs.b(recordingCanvasBeginRecording);
        long jI2 = oy1Var.i();
        w04 w04VarB = oy1Var.t.b();
        eh7 eh7VarJ = oy1Var.t.J();
        my1 my1VarH = oy1Var.t.H();
        long jO = oy1Var.t.O();
        ai2 ai2Var = oy1Var.t;
        j56 j56Var = (j56) ai2Var.u;
        ai2Var.h0(ei7Var);
        ai2Var.i0(layoutDirection);
        ai2Var.g0(fsVarB);
        ai2Var.j0(jI2);
        ai2Var.u = null;
        fsVarB.j();
        try {
            ((p26) oy1Var.t.t).E(f2, fN0);
            try {
                ei7Var.a();
                float f3 = -f2;
                float f4 = -fN0;
                ((p26) oy1Var.t.t).E(f3, f4);
                fsVarB.q();
                ai2 ai2Var2 = oy1Var.t;
                ai2Var2.h0(w04VarB);
                ai2Var2.i0(eh7VarJ);
                ai2Var2.g0(my1VarH);
                ai2Var2.j0(jO);
                ai2Var2.u = j56Var;
                x1().endRecording();
                int iSave = canvasC.save();
                canvasC.translate(f3, f4);
                canvasC.drawRenderNode(x1());
                canvasC.restoreToCount(iSave);
            } catch (Throwable th) {
                ((p26) oy1Var.t.t).E(-f2, -fN0);
                throw th;
            }
        } catch (Throwable th2) {
            fsVarB.q();
            ai2 ai2Var3 = oy1Var.t;
            ai2Var3.h0(w04VarB);
            ai2Var3.i0(eh7VarJ);
            ai2Var3.g0(my1VarH);
            ai2Var3.j0(jO);
            ai2Var3.u = j56Var;
            throw th2;
        }
    }

    public final RenderNode x1() {
        RenderNode renderNode = this.K;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeA = a56.a();
        this.K = renderNodeA;
        return renderNodeA;
    }
}
