package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pdh implements zdh {
    public static final odh Companion = new odh();
    public final int a;
    public final int b;
    public final String c;

    public /* synthetic */ pdh(int i, int i2, int i3, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, ndh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pdh)) {
            return false;
        }
        pdh pdhVar = (pdh) obj;
        return this.a == pdhVar.a && this.b == pdhVar.b && e77.i(this.c, pdhVar.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(cg5.s(this.a, this.b, "Episode(season=", ", number=", ", name="), this.c, ")");
    }

    public pdh(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }
}
