package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s9f {
    public static final r9f Companion = new r9f();
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ s9f(int i, int i2, String str, String str2, String str3) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, q9f.a.e());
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s9f)) {
            return false;
        }
        s9f s9fVar = (s9f) obj;
        return this.a == s9fVar.a && e77.i(this.b, s9fVar.b) && e77.i(this.c, s9fVar.c) && e77.i(this.d, s9fVar.d);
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
        return cg5.r(tb2.s("SimklEpisodeSummaryDto(episode=", this.a, ", title=", this.b, ", date="), this.c, ", img=", this.d, ")");
    }
}
