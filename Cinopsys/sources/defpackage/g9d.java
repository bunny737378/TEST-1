package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g9d implements bk7 {
    public final /* synthetic */ xn7 a;
    public final /* synthetic */ dsa b;

    public g9d(xn7 xn7Var, dsa dsaVar) {
        this.a = xn7Var;
        this.b = dsaVar;
    }

    @Override // defpackage.bk7
    public final long a() {
        int i = this.a.p;
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return ((long) i) & 4294967295L;
        }
        if (iOrdinal == 1) {
            return ((long) i) << 32;
        }
        qp3.c();
        return 0L;
    }

    @Override // defpackage.bk7
    public final Object b() {
        return this.a;
    }

    @Override // defpackage.bk7
    public final long c() {
        int i = this.a.o;
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            return bv3.c(0, i);
        }
        if (iOrdinal == 1) {
            return bv3.c(i, 0);
        }
        qp3.c();
        return 0L;
    }

    @Override // defpackage.bk7
    public final int getIndex() {
        return this.a.a;
    }

    @Override // defpackage.bk7
    public final Object getKey() {
        return this.a.k;
    }
}
