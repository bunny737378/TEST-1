package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hlb {
    public static final glb Companion = new glb();
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;

    public /* synthetic */ hlb(int i, Integer num, String str, String str2, String str3) {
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
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hlb)) {
            return false;
        }
        hlb hlbVar = (hlb) obj;
        return e77.i(this.a, hlbVar.a) && e77.i(this.b, hlbVar.b) && e77.i(this.c, hlbVar.c) && e77.i(this.d, hlbVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(b3.o("PlexMetadata(title=", this.a, ", year=", this.b, ", slug="), this.c, ", type=", this.d, ")");
    }
}
