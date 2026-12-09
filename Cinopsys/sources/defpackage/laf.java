package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class laf {
    public static final kaf Companion = new kaf();
    public final String a;
    public final krf b;
    public final String c;
    public final iff d;
    public final String e;
    public final Boolean f;
    public final Long g;

    public /* synthetic */ laf(int i, String str, krf krfVar, String str2, iff iffVar, String str3, Boolean bool, Long l) {
        if (2 != (i & 2)) {
            n7b.c0(i, 2, jaf.a.e());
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
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = iffVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof laf)) {
            return false;
        }
        laf lafVar = (laf) obj;
        return e77.i(this.a, lafVar.a) && e77.i(this.b, lafVar.b) && e77.i(this.c, lafVar.c) && e77.i(this.d, lafVar.d) && e77.i(this.e, lafVar.e) && e77.i(this.f, lafVar.f) && e77.i(this.g, lafVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        iff iffVar = this.d;
        int iHashCode3 = (iHashCode2 + (iffVar == null ? 0 : iffVar.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.g;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SimklHistoryMovie(title=" + this.a + ", ids=" + this.b + ", watchedAt=" + this.c + ", memo=" + this.d + ", status=" + this.e + ", isRewatch=" + this.f + ", rewatchId=" + this.g + ")";
    }

    public laf(String str, krf krfVar, String str2, iff iffVar, String str3, Boolean bool, Long l, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        iffVar = (i & 8) != 0 ? null : iffVar;
        str3 = (i & 16) != 0 ? null : str3;
        bool = (i & 32) != 0 ? null : bool;
        l = (i & 64) != 0 ? null : l;
        this.a = str;
        this.b = krfVar;
        this.c = str2;
        this.d = iffVar;
        this.e = str3;
        this.f = bool;
        this.g = l;
    }
}
