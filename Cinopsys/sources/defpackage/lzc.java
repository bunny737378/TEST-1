package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class lzc implements dxi {
    public long q;
    public long t;
    public final Object u;
    public final Object v;

    public lzc(mzc mzcVar, long j) {
        this.v = mzcVar;
        this.u = new LinkedHashMap(0, 0.75f, true);
        this.q = j;
        if (j > 0) {
            return;
        }
        ds.i("maxSize <= 0");
        throw null;
    }

    public final void a(Object obj, Object obj2, kzc kzcVar) {
        kzc kzcVar2 = (kzc) obj2;
        ((mzc) this.v).b.m((hj9) obj, kzcVar2.a, kzcVar2.b, kzcVar2.c);
    }

    @Override // defpackage.dxi
    public final boolean b() {
        return true;
    }

    public final long c() {
        long j = this.t;
        if (j != -1) {
            return j;
        }
        long jG = 0;
        for (Map.Entry entry : ((LinkedHashMap) this.u).entrySet()) {
            jG += g(entry.getKey(), entry.getValue());
        }
        this.t = jG;
        return jG;
    }

    @Override // defpackage.dxi
    public final long d(j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return Long.MAX_VALUE;
    }

    public final long e(long j) {
        long j2 = j + this.t;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.q;
        long j4 = j2 / j3;
        return (((i9d) this.v) == i9d.q || j4 % 2 == 0) ? j2 - (j4 * j3) : ((j4 + 1) * j3) - j2;
    }

    public final j30 f(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        long j2 = this.t;
        long j3 = j + j2;
        long j4 = this.q;
        return j3 > j4 ? ((gxi) this.u).h(j4 - j2, j30Var, j30Var3, j30Var2) : j30Var2;
    }

    public final long g(Object obj, Object obj2) throws Exception {
        try {
            long j = ((kzc) obj2).c;
            if (j >= 0) {
                return j;
            }
            throw new IllegalStateException(("sizeOf(" + obj + ", " + obj2 + ") returned a negative value: " + j).toString());
        } catch (Exception e) {
            this.t = -1L;
            throw e;
        }
    }

    @Override // defpackage.dxi
    public final j30 h(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return ((gxi) this.u).h(e(j), j30Var, j30Var2, f(j, j30Var, j30Var3, j30Var2));
    }

    @Override // defpackage.dxi
    public final j30 k(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return ((gxi) this.u).k(e(j), j30Var, j30Var2, f(j, j30Var, j30Var3, j30Var2));
    }

    public final void m(long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.u;
        while (c() > j) {
            if (linkedHashMap.isEmpty()) {
                if (c() != 0) {
                    ds.r("sizeOf() is returning inconsistent values");
                    return;
                }
                return;
            } else {
                Map.Entry entry = (Map.Entry) ql2.J0(linkedHashMap.entrySet());
                Object key = entry.getKey();
                Object value = entry.getValue();
                linkedHashMap.remove(key);
                this.t = c() - g(key, value);
                a(key, value, null);
            }
        }
    }

    public lzc(gxi gxiVar, i9d i9dVar) {
        this.u = gxiVar;
        this.v = i9dVar;
        this.q = ((long) (gxiVar.j() + gxiVar.i())) * 1000000;
        this.t = 0L;
    }
}
