package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pt8 {
    public static final ot8 Companion = new ot8();
    public final long a;
    public final String b;

    public /* synthetic */ pt8(int i, long j, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, nt8.a.e());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final long a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt8)) {
            return false;
        }
        pt8 pt8Var = (pt8) obj;
        return this.a == pt8Var.a && e77.i(this.b, pt8Var.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "MdblistItemPlay(playId=", ", watchedAt=", this.b);
        sbJ.append(")");
        return sbJ.toString();
    }
}
