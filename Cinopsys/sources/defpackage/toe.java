package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class toe extends s3 {
    public long a;
    public fy1 b;

    @Override // defpackage.s3
    public final boolean a(r3 r3Var) {
        roe roeVar = (roe) r3Var;
        if (this.a >= 0) {
            return false;
        }
        long j = roeVar.A;
        if (j < roeVar.B) {
            roeVar.B = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.s3
    public final ja3[] b(r3 r3Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((roe) r3Var).x(j);
    }
}
