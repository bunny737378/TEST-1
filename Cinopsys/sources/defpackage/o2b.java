package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o2b implements qyf {
    public final /* synthetic */ u2b a;
    public final /* synthetic */ n20 b;

    public o2b(u2b u2bVar, n20 n20Var, n2b n2bVar) {
        this.a = u2bVar;
        this.b = n20Var;
    }

    @Override // defpackage.qyf
    public final float a(float f, float f2) {
        u2b u2bVar = this.a;
        int iN = u2bVar.n();
        f4b f4bVar = u2bVar.n;
        int i = ((k2b) f4bVar.getValue()).c + iN;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = u2bVar.f;
        if (f < 0.0f) {
            i2++;
        }
        int iU = zsk.u(((int) (f2 / i)) + i2, 0, u2bVar.m());
        u2bVar.n();
        int i3 = ((k2b) f4bVar.getValue()).c;
        long j = i2;
        long j2 = j - 1;
        if (j2 < 0) {
            j2 = 0;
        }
        int i4 = (int) j2;
        long j3 = j + 1;
        if (j3 > 2147483647L) {
            j3 = 2147483647L;
        }
        int iAbs = Math.abs((zsk.u(zsk.u(iU, i4, (int) j3), 0, u2bVar.m()) - i2) * i) - i;
        int i5 = iAbs >= 0 ? iAbs : 0;
        float f3 = i5;
        return i5 == 0 ? f3 : Math.signum(f) * f3;
    }

    @Override // defpackage.qyf
    public final float b(float f) {
        u2b u2bVar = this.a;
        akd akdVar = u2bVar.l().n;
        List list = u2bVar.l().a;
        int size = list.size();
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        for (int i = 0; i < size; i++) {
            bb9 bb9Var = (bb9) list.get(i);
            int iU = gk7.u(u2bVar.l());
            int i2 = -u2bVar.l().f;
            int i3 = u2bVar.l().d;
            int i4 = u2bVar.l().b;
            int i5 = bb9Var.j;
            u2bVar.m();
            float fQ = i5 - akdVar.q(iU, i4, i2, i3);
            if (fQ <= 0.0f && fQ > f3) {
                f3 = fQ;
            }
            if (fQ >= 0.0f && fQ < f2) {
                f2 = fQ;
            }
        }
        if (f3 == Float.NEGATIVE_INFINITY) {
            f3 = f2;
        }
        if (f2 == Float.POSITIVE_INFINITY) {
            f2 = f3;
        }
        if (!u2bVar.d()) {
            if (ul8.H(u2bVar, f)) {
                f3 = 0.0f;
                f2 = 0.0f;
            } else {
                f2 = 0.0f;
            }
        }
        if (!u2bVar.c()) {
            f3 = 0.0f;
            if (!ul8.H(u2bVar, f)) {
                f2 = 0.0f;
            }
        }
        Float fValueOf = Float.valueOf(f3);
        Float fValueOf2 = Float.valueOf(f2);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = ((Number) this.b.g(Float.valueOf(f), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
        if (fFloatValue3 != fFloatValue && fFloatValue3 != fFloatValue2 && fFloatValue3 != 0.0f) {
            m17.c("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
        }
        if (fFloatValue3 == Float.POSITIVE_INFINITY || fFloatValue3 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return fFloatValue3;
    }
}
