package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a30 {
    public final zji a;
    public final Object b;
    public final long c;
    public final et5 d;
    public final f4b e;
    public j30 f;
    public long g;
    public long h = Long.MIN_VALUE;
    public final f4b i = tl8.B(Boolean.TRUE);

    public a30(Object obj, zji zjiVar, j30 j30Var, long j, Object obj2, long j2, et5 et5Var) {
        this.a = zjiVar;
        this.b = obj2;
        this.c = j2;
        this.d = et5Var;
        this.e = tl8.B(obj);
        this.f = v7h.P(j30Var);
        this.g = j;
    }

    public final void a() {
        this.i.setValue(Boolean.FALSE);
        this.d.b();
    }

    public final Object b() {
        return this.a.b.j(this.f);
    }
}
