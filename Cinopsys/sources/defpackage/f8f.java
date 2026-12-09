package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f8f {
    public static final e8f Companion = new e8f();
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final rbf e;
    public final Long f;
    public final Long g;
    public final ubf h;
    public final String i;

    public /* synthetic */ f8f(int i, String str, Integer num, String str2, String str3, rbf rbfVar, Long l, Long l2, ubf ubfVar, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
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
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = rbfVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = ubfVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str4;
        }
    }

    public final rbf a() {
        return this.e;
    }

    public final Long b() {
        return this.f;
    }

    public final Long c() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8f)) {
            return false;
        }
        f8f f8fVar = (f8f) obj;
        return e77.i(this.a, f8fVar.a) && e77.i(this.b, f8fVar.b) && e77.i(this.c, f8fVar.c) && e77.i(this.d, f8fVar.d) && e77.i(this.e, f8fVar.e) && e77.i(this.f, f8fVar.f) && e77.i(this.g, f8fVar.g) && e77.i(this.h, f8fVar.h) && e77.i(this.i, f8fVar.i);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        rbf rbfVar = this.e;
        int iHashCode5 = (iHashCode4 + (rbfVar == null ? 0 : rbfVar.hashCode())) * 31;
        Long l = this.f;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.g;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        ubf ubfVar = this.h;
        int iHashCode8 = (iHashCode7 + (ubfVar == null ? 0 : ubfVar.hashCode())) * 31;
        String str4 = this.i;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("SimklCustomListItem(title=", this.a, ", year=", this.b, ", type=");
        tb2.A(sbO, this.c, ", poster=", this.d, ", ids=");
        sbO.append(this.e);
        sbO.append(", position=");
        sbO.append(this.f);
        sbO.append(", userPosition=");
        sbO.append(this.g);
        sbO.append(", ratings=");
        sbO.append(this.h);
        sbO.append(", releaseDate=");
        return tb2.q(sbO, this.i, ")");
    }
}
