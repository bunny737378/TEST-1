package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zbi {
    public static final ybi Companion = new ybi();
    public final long a;
    public final String b;

    public /* synthetic */ zbi(int i, long j, String str) {
        this.a = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbi)) {
            return false;
        }
        zbi zbiVar = (zbi) obj;
        return this.a == zbiVar.a && e77.i(this.b, zbiVar.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "TraktSmartListIds(trakt=", ", slug=", this.b);
        sbJ.append(")");
        return sbJ.toString();
    }
}
