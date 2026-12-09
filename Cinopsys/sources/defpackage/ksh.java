package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ksh {
    public final long a;
    public final long b;
    public final boolean c;

    public ksh(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final ksh a(ksh kshVar) {
        return new ksh(rma.i(this.a, kshVar.a), Math.max(this.b, kshVar.b), this.c || kshVar.c);
    }
}
