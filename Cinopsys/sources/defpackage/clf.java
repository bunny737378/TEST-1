package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class clf {
    public static final blf Companion = new blf();
    public final String a;
    public final krf b;
    public final Integer c;
    public final String d;
    public final String e;

    public /* synthetic */ clf(int i, String str, krf krfVar, Integer num, String str2, String str3) {
        if (2 != (i & 2)) {
            n7b.c0(i, 2, alf.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = krfVar;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof clf)) {
            return false;
        }
        clf clfVar = (clf) obj;
        return e77.i(this.a, clfVar.a) && e77.i(this.b, clfVar.b) && e77.i(this.c, clfVar.c) && e77.i(this.d, clfVar.d) && e77.i(this.e, clfVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklRatingsMovie(title=");
        sb.append(this.a);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", rating=");
        fk2.v(this.c, ", ratedAt=", this.d, ", status=", sb);
        return tb2.q(sb, this.e, ")");
    }

    public clf(String str, krf krfVar, Integer num, String str2, int i) {
        num = (i & 4) != 0 ? null : num;
        str2 = (i & 8) != 0 ? null : str2;
        this.a = str;
        this.b = krfVar;
        this.c = num;
        this.d = str2;
        this.e = null;
    }
}
