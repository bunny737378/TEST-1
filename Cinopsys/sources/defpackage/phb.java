package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class phb {
    public final int a;
    public final int b;
    public final boolean c;
    public final String d;
    public final String e;
    public final boolean f;

    public phb(int i, int i2, String str, String str2, boolean z, boolean z2) {
        str.getClass();
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = z2;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.f;
    }

    public final String c() {
        return this.d;
    }

    public final boolean d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof phb)) {
            return false;
        }
        phb phbVar = (phb) obj;
        return this.a == phbVar.a && this.b == phbVar.b && this.c == phbVar.c && e77.i(this.d, phbVar.d) && this.e.equals(phbVar.e) && this.f == phbVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + bjb.e(bjb.e(tb2.d(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "PersonReleaseEvent(personTmdbId=", ", creditTmdbId=", ", isMovie=");
        bjb.A(", title=", this.d, ", releaseDate=", sbS, this.c);
        sbS.append(this.e);
        sbS.append(", joinsExistingSeries=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
