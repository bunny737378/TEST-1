package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hzh {
    public static final gzh Companion = new gzh();
    public final String a;
    public final String b;
    public final m4i c;

    public /* synthetic */ hzh(int i, String str, String str2, m4i m4iVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = m4iVar;
        }
    }

    public final m4i a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hzh)) {
            return false;
        }
        hzh hzhVar = (hzh) obj;
        return e77.i(this.a, hzhVar.a) && e77.i(this.b, hzhVar.b) && e77.i(this.c, hzhVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        m4i m4iVar = this.c;
        return iHashCode2 + (m4iVar != null ? m4iVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktLikedList(likedAt=", this.a, ", type=", this.b, ", list=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
