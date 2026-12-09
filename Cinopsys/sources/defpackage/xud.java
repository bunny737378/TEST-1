package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xud implements ywd {
    public final int a;
    public final String b;
    public final boolean c;
    public final qk8 d;

    public xud(int i, String str, boolean z, qk8 qk8Var) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = qk8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xud)) {
            return false;
        }
        xud xudVar = (xud) obj;
        return this.a == xudVar.a && this.b.equals(xudVar.b) && this.c == xudVar.c && e77.i(this.d, xudVar.d);
    }

    public final int hashCode() {
        int iD = tb2.d(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        qk8 qk8Var = this.d;
        return iD + (qk8Var == null ? 0 : qk8Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("ConfirmEpisodeWatched(episodeNumber=", this.a, ", watchedAt=", this.b, ", useEpisodeAirDates=");
        sbS.append(this.c);
        sbS.append(", markPreviousScope=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
