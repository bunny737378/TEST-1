package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zkh {
    public static final ykh Companion = new ykh();
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ zkh(int i, int i2, String str, String str2, String str3) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, xkh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
    }

    public final int a() {
        return this.a;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zkh)) {
            return false;
        }
        zkh zkhVar = (zkh) obj;
        return this.a == zkhVar.a && e77.i(this.b, zkhVar.b) && e77.i(this.c, zkhVar.c) && e77.i(this.d, zkhVar.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(tb2.s("TmdbPersonResult(id=", this.a, ", name=", this.b, ", profilePath="), this.c, ", knownForDepartment=", this.d, ")");
    }
}
