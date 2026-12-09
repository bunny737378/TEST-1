package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ox3 implements p8a {
    public final u2b q;
    public final eh7 t;

    public ox3(u2b u2bVar, eh7 eh7Var) {
        this.q = u2bVar;
        this.t = eh7Var;
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        if (i == 2 && Float.intBitsToFloat((int) (j2 >> 32)) != 0.0f) {
            throw new CancellationException("Scroll cancelled");
        }
        if (this.q.d || Float.intBitsToFloat((int) (j2 >> 32)) == 0.0f) {
            return 0L;
        }
        return rma.a(0.0f, 1, j2);
    }

    @Override // defpackage.p8a
    public final Object O(long j, long j2, ja3 ja3Var) {
        return qxi.a(qxi.b(j2, 0.0f, 0.0f, 1));
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        if (i != 1) {
            return 0L;
        }
        u2b u2bVar = this.q;
        m2b m2bVar = u2bVar.e;
        m2b m2bVar2 = u2bVar.e;
        if (Math.abs(((b4b) m2bVar.v).h()) <= 1.0E-6d) {
            return 0L;
        }
        int i2 = (int) (j >> 32);
        if (Math.abs(Float.intBitsToFloat(i2)) <= 0.0f) {
            return 0L;
        }
        k2b k2bVarL = u2bVar.l();
        float fH = ((b4b) m2bVar2.v).h() * u2bVar.n();
        float f = ((k2bVarL.b + k2bVarL.c) * (-Math.signum(((b4b) m2bVar2.v).h()))) + fH;
        if (((b4b) m2bVar2.v).h() > 0.0f) {
            fH = f;
            f = fH;
        }
        float fT = zsk.t(Float.intBitsToFloat(i2), fH, f);
        boolean z = this.t == eh7.t;
        dy3 dy3Var = u2bVar.l;
        return (((long) Float.floatToRawIntBits(z ? dy3Var.e(fT) : -dy3Var.e(-fT))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
    }
}
