package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s2i {
    public static final r2i Companion = new r2i();
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final String f;
    public final oei g;

    public /* synthetic */ s2i(int i, int i2, String str, String str2, boolean z, String str3, String str4, oei oeiVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, q2i.a.e());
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
    }

    public final String a() {
        return this.e;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2i)) {
            return false;
        }
        s2i s2iVar = (s2i) obj;
        return this.a == s2iVar.a && e77.i(this.b, s2iVar.b) && e77.i(this.c, s2iVar.c) && this.d == s2iVar.d && e77.i(this.e, s2iVar.e) && e77.i(this.f, s2iVar.f) && e77.i(this.g, s2iVar.g);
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
        return iHashCode2 + (oeiVar != null ? oeiVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TraktNoteDetails(id=", this.a, ", notes=", this.b, ", privacy=");
        bvc.x(this.c, ", spoiler=", ", createdAt=", sbS, this.d);
        tb2.A(sbS, this.e, ", updatedAt=", this.f, ", user=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
