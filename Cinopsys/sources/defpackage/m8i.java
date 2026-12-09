package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m8i {
    public static final l8i Companion = new l8i();
    public final String a;
    public final Double b;
    public final l1i c;
    public final hai d;
    public final zwh e;
    public final h3i f;
    public final nzh g;

    public /* synthetic */ m8i(int i, String str, Double d, l1i l1iVar, hai haiVar, zwh zwhVar, h3i h3iVar, nzh nzhVar) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, k8i.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l1iVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = haiVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = zwhVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = h3iVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = nzhVar;
        }
    }

    public final nzh a() {
        return this.g;
    }

    public final l1i b() {
        return this.c;
    }

    public final h3i c() {
        return this.f;
    }

    public final hai d() {
        return this.d;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m8i)) {
            return false;
        }
        m8i m8iVar = (m8i) obj;
        return e77.i(this.a, m8iVar.a) && e77.i(this.b, m8iVar.b) && e77.i(this.c, m8iVar.c) && e77.i(this.d, m8iVar.d) && e77.i(this.e, m8iVar.e) && e77.i(this.f, m8iVar.f) && e77.i(this.g, m8iVar.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        l1i l1iVar = this.c;
        int iHashCode3 = (iHashCode2 + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.d;
        int iHashCode4 = (iHashCode3 + (haiVar == null ? 0 : haiVar.hashCode())) * 31;
        zwh zwhVar = this.e;
        int iHashCode5 = (iHashCode4 + (zwhVar == null ? 0 : zwhVar.hashCode())) * 31;
        h3i h3iVar = this.f;
        int iHashCode6 = (iHashCode5 + (h3iVar == null ? 0 : h3iVar.hashCode())) * 31;
        nzh nzhVar = this.g;
        return iHashCode6 + (nzhVar != null ? nzhVar.hashCode() : 0);
    }

    public final String toString() {
        return "TraktSearchResult(type=" + this.a + ", score=" + this.b + ", movie=" + this.c + ", show=" + this.d + ", episode=" + this.e + ", person=" + this.f + ", list=" + this.g + ")";
    }

    public m8i(String str, l1i l1iVar, hai haiVar) {
        str.getClass();
        this.a = str;
        this.b = null;
        this.c = l1iVar;
        this.d = haiVar;
        this.e = null;
        this.f = null;
        this.g = null;
    }
}
