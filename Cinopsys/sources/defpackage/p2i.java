package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p2i {
    public static final o2i Companion = new o2i();
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final String f;
    public final oei g;
    public final l1i h;
    public final hai i;
    public final b9i j;
    public final ixh k;
    public final h3i l;

    public /* synthetic */ p2i(int i, int i2, String str, String str2, boolean z, String str3, String str4, oei oeiVar, l1i l1iVar, hai haiVar, b9i b9iVar, ixh ixhVar, h3i h3iVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, n2i.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = oeiVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = l1iVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = haiVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = b9iVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = ixhVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = h3iVar;
        }
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p2i)) {
            return false;
        }
        p2i p2iVar = (p2i) obj;
        return this.a == p2iVar.a && e77.i(this.b, p2iVar.b) && e77.i(this.c, p2iVar.c) && this.d == p2iVar.d && e77.i(this.e, p2iVar.e) && e77.i(this.f, p2iVar.f) && e77.i(this.g, p2iVar.g) && e77.i(this.h, p2iVar.h) && e77.i(this.i, p2iVar.i) && e77.i(this.j, p2iVar.j) && e77.i(this.k, p2iVar.k) && e77.i(this.l, p2iVar.l);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iD = tb2.d((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        oei oeiVar = this.g;
        int iHashCode3 = (iHashCode2 + (oeiVar == null ? 0 : oeiVar.hashCode())) * 31;
        l1i l1iVar = this.h;
        int iHashCode4 = (iHashCode3 + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.i;
        int iHashCode5 = (iHashCode4 + (haiVar == null ? 0 : haiVar.hashCode())) * 31;
        b9i b9iVar = this.j;
        int iHashCode6 = (iHashCode5 + (b9iVar == null ? 0 : b9iVar.hashCode())) * 31;
        ixh ixhVar = this.k;
        int iHashCode7 = (iHashCode6 + (ixhVar == null ? 0 : ixhVar.hashCode())) * 31;
        h3i h3iVar = this.l;
        return iHashCode7 + (h3iVar != null ? h3iVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TraktNote(id=", this.a, ", notes=", this.b, ", privacy=");
        bvc.x(this.c, ", spoiler=", ", createdAt=", sbS, this.d);
        tb2.A(sbS, this.e, ", updatedAt=", this.f, ", user=");
        sbS.append(this.g);
        sbS.append(", movie=");
        sbS.append(this.h);
        sbS.append(", show=");
        sbS.append(this.i);
        sbS.append(", season=");
        sbS.append(this.j);
        sbS.append(", episode=");
        sbS.append(this.k);
        sbS.append(", person=");
        sbS.append(this.l);
        sbS.append(")");
        return sbS.toString();
    }
}
