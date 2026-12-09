package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r37 implements s37 {
    public final long q;
    public final int t;

    public r37(int i, long j) {
        this.q = j;
        this.t = i;
    }

    @Override // defpackage.s37
    public final o37 toInstant() {
        long j = o37.u.q;
        long j2 = this.q;
        if (j2 >= j && j2 <= o37.v.q) {
            return rn3.A(this.t, j2);
        }
        throw new pt3("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')', false);
    }
}
