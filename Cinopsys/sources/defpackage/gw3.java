package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gw3 extends iw3 {
    public final String a;
    public final int b;
    public final Integer c;

    public gw3(int i, String str, Integer num) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw3)) {
            return false;
        }
        gw3 gw3Var = (gw3) obj;
        return e77.i(this.a, gw3Var.a) && this.b == gw3Var.b && e77.i(this.c, gw3Var.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return fk2.n(b3.n("SeasonDetail(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="), this.c, ")");
    }

    public /* synthetic */ gw3(String str, int i) {
        this(i, str, null);
    }
}
