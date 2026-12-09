package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class l9b {
    public static final k9b Companion = new k9b();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ l9b(int i, String str, String str2, String str3) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, j9b.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l9b)) {
            return false;
        }
        l9b l9bVar = (l9b) obj;
        return e77.i(this.a, l9bVar.a) && e77.i(this.b, l9bVar.b) && e77.i(this.c, l9bVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Feature(title=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", iconID=");
        return tb2.p(sb, this.c, ')');
    }
}
