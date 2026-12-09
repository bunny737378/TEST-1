package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nbl {
    public final sbl a;
    public int b = 1;
    public long c = a();

    public nbl(sbl sblVar) {
        this.a = sblVar;
    }

    public final long a() {
        sbl sblVar = this.a;
        ual.p(sblVar);
        long jLongValue = ((Long) z0l.w.a(null)).longValue();
        long jLongValue2 = ((Long) z0l.x.a(null)).longValue();
        for (int i = 1; i < this.b; i++) {
            jLongValue <<= 1;
            if (jLongValue >= jLongValue2 || jLongValue < 0) {
                jLongValue = jLongValue2;
                break;
            }
        }
        sblVar.e().getClass();
        return Math.min(jLongValue, jLongValue2) + System.currentTimeMillis();
    }
}
