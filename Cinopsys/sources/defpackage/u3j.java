package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u3j {
    public static final t3j Companion = new t3j();
    public final int a;
    public final String b;
    public final String c;
    public final l1i d;

    public /* synthetic */ u3j(int i, int i2, l1i l1iVar, String str, String str2) {
        if (9 != (i & 9)) {
            n7b.c0(i, 9, s3j.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = "1970-01-01T00:00:00.000Z";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        this.d = l1iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3j)) {
            return false;
        }
        u3j u3jVar = (u3j) obj;
        return this.a == u3jVar.a && e77.i(this.b, u3jVar.b) && e77.i(this.c, u3jVar.c) && e77.i(this.d, u3jVar.d);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return this.d.hashCode() + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("WatchedMovieItem(plays=", this.a, ", lastWatchedAt=", this.b, ", lastUpdatedAt=");
        sbS.append(this.c);
        sbS.append(", movie=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
