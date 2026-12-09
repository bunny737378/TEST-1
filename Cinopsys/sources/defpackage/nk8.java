package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nk8 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;

    public nk8(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk8)) {
            return false;
        }
        nk8 nk8Var = (nk8) obj;
        return this.a == nk8Var.a && this.b == nk8Var.b && this.c == nk8Var.c && this.d == nk8Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "MarkPreviousPromptState(pendingEpisodeNumber=", ", totalCount=", ", currentSeasonCount=");
        sbS.append(this.c);
        sbS.append(", isMultiSeason=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
