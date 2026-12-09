package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tqh {
    public dsa a;
    public long b;

    public tqh(long j, dsa dsaVar) {
        this.a = dsaVar;
        this.b = j;
    }

    public static long a(tqh tqhVar, long j, float f) {
        long jI = rma.i(tqhVar.b, j);
        tqhVar.b = jI;
        float fD = tqhVar.a == null ? rma.d(jI) : Math.abs(tqhVar.b(jI));
        if (fD <= 0.0f || fD < f) {
            return 9205357640488583168L;
        }
        dsa dsaVar = tqhVar.a;
        long j2 = tqhVar.b;
        if (dsaVar == null) {
            return rma.h(tqhVar.b, rma.j(f, rma.b(rma.d(j2), j2)));
        }
        float fB = tqhVar.b(j2) - (Math.signum(tqhVar.b(tqhVar.b)) * f);
        long j3 = tqhVar.b;
        dsa dsaVar2 = tqhVar.a;
        dsa dsaVar3 = dsa.t;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dsaVar2 == dsaVar3 ? j3 & 4294967295L : j3 >> 32));
        if (tqhVar.a == dsaVar3) {
            return (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
    }

    public static void d(tqh tqhVar) {
        tqhVar.b = 0L;
    }

    public final float b(long j) {
        return Float.intBitsToFloat((int) (this.a == dsa.t ? j >> 32 : j & 4294967295L));
    }

    public final void c(long j) {
        this.b = j;
    }

    public final void e(dsa dsaVar) {
        this.a = dsaVar;
    }

    public /* synthetic */ tqh(dsa dsaVar) {
        this(0L, dsaVar);
    }
}
