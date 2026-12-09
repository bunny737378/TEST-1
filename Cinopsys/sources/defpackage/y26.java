package defpackage;

import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes2.dex */
public final class y26 extends sz3 implements nh4 {
    public final vu I;
    public final wl4 J;
    public final s1b K;

    public y26(vjg vjgVar, vu vuVar, wl4 wl4Var, s1b s1bVar) {
        this.I = vuVar;
        this.J = wl4Var;
        this.K = s1bVar;
        t1(vjgVar);
    }

    public static boolean w1(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        boolean zW1;
        oy1 oy1Var = ei7Var.q;
        long jI = oy1Var.i();
        vu vuVar = this.I;
        vuVar.j(jI);
        if (ysf.c(oy1Var.i())) {
            ei7Var.a();
            return;
        }
        ei7Var.a();
        vuVar.d.getValue();
        Canvas canvasC = gs.c(oy1Var.t.H());
        wl4 wl4Var = this.J;
        boolean zF = wl4.f(wl4Var.f);
        s1b s1bVar = this.K;
        if (zF) {
            zW1 = w1(270.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)))) << 32) | (((long) Float.floatToRawIntBits(ei7Var.y0(s1bVar.b(ei7Var.getLayoutDirection())))) & 4294967295L), wl4Var.c(), canvasC);
        } else {
            zW1 = false;
        }
        if (wl4.f(wl4Var.d)) {
            zW1 = w1(0.0f, ((long) Float.floatToRawIntBits(ei7Var.y0(s1bVar.b))) & 4294967295L, wl4Var.e(), canvasC) || zW1;
        }
        if (wl4.f(wl4Var.g)) {
            zW1 = w1(90.0f, ((long) Float.floatToRawIntBits(ei7Var.y0(s1bVar.c(ei7Var.getLayoutDirection())) + (-((float) ul8.R(Float.intBitsToFloat((int) (oy1Var.i() >> 32))))))) & 4294967295L, wl4Var.d(), canvasC) || zW1;
        }
        if (wl4.f(wl4Var.e)) {
            EdgeEffect edgeEffectB = wl4Var.b();
            zW1 = w1(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (oy1Var.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L))) + ei7Var.y0(s1bVar.d))) & 4294967295L), edgeEffectB, canvasC) || zW1;
        }
        if (zW1) {
            vuVar.d();
        }
    }
}
