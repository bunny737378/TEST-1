package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j3b extends rr9 implements qh7, nh4 {
    public h3b G;
    public boolean H;
    public rg1 I;
    public u73 J;
    public float K;
    public dm2 L;

    public static boolean u1(long j) {
        return !ysf.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean v1(long j) {
        return !ysf.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        if (!t1()) {
            return sa9Var.e0(i);
        }
        long jW1 = w1(h63.b(0, i, 0, 0, 13));
        return Math.max(g63.i(jW1), sa9Var.e0(i));
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        oy1 oy1Var = ei7Var.q;
        long jH = this.G.h();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(v1(jH) ? Float.intBitsToFloat((int) (jH >> 32)) : Float.intBitsToFloat((int) (oy1Var.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(u1(jH) ? Float.intBitsToFloat((int) (jH & 4294967295L)) : Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)))) & 4294967295L);
        long jX = (Float.intBitsToFloat((int) (oy1Var.i() >> 32)) == 0.0f || Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)) == 0.0f) ? 0L : rn3.X(jFloatToRawIntBits, this.J.b(jFloatToRawIntBits, oy1Var.i()));
        long jA = this.I.a((((long) Math.round(Float.intBitsToFloat((int) (jX >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jX & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (oy1Var.i() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)))) & 4294967295L), ei7Var.getLayoutDirection());
        float f = (int) (jA >> 32);
        float f2 = (int) (jA & 4294967295L);
        ((p26) oy1Var.t.t).E(f, f2);
        try {
            this.G.g(ei7Var, jX, this.K, this.L);
            ((p26) oy1Var.t.t).E(-f, -f2);
            ei7Var.a();
        } catch (Throwable th) {
            ((p26) oy1Var.t.t).E(-f, -f2);
            throw th;
        }
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        if (!t1()) {
            return sa9Var.u(i);
        }
        long jW1 = w1(h63.b(0, 0, 0, i, 7));
        return Math.max(g63.j(jW1), sa9Var.u(i));
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(w1(j));
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new p0(libVarI, (byte) 7));
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        if (!t1()) {
            return sa9Var.D(i);
        }
        long jW1 = w1(h63.b(0, 0, 0, i, 7));
        return Math.max(g63.j(jW1), sa9Var.D(i));
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        if (!t1()) {
            return sa9Var.d(i);
        }
        long jW1 = w1(h63.b(0, i, 0, 0, 13));
        return Math.max(g63.i(jW1), sa9Var.d(i));
    }

    public final boolean t1() {
        return this.H && this.G.h() != 9205357640488583168L;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.G + ", sizeToIntrinsics=" + this.H + ", alignment=" + this.I + ", alpha=" + this.K + ", colorFilter=" + this.L + ")";
    }

    public final long w1(long j) {
        boolean z = false;
        boolean z2 = g63.d(j) && g63.c(j);
        if (g63.f(j) && g63.e(j)) {
            z = true;
        }
        if ((!t1() && z2) || z) {
            return g63.a(j, g63.h(j), 0, g63.g(j), 0, 10);
        }
        long jH = this.G.h();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(h63.g(v1(jH) ? Math.round(Float.intBitsToFloat((int) (jH >> 32))) : g63.j(j), j))) << 32) | (((long) Float.floatToRawIntBits(h63.f(u1(jH) ? Math.round(Float.intBitsToFloat((int) (jH & 4294967295L))) : g63.i(j), j))) & 4294967295L);
        if (t1()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!v1(this.G.h()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.G.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!u1(this.G.h()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.G.h() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : rn3.X(jFloatToRawIntBits2, this.J.b(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return g63.a(j, h63.g(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j), 0, h63.f(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j), 0, 10);
    }
}
