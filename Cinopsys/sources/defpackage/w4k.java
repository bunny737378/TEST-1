package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w4k {
    public static final v4k Companion = new v4k();
    public final Long a;
    public final n4k b;
    public final k4k c;
    public final String d;

    public /* synthetic */ w4k(int i, Long l, n4k n4kVar, k4k k4kVar, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = n4kVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = k4kVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w4k)) {
            return false;
        }
        w4k w4kVar = (w4k) obj;
        return e77.i(this.a, w4kVar.a) && e77.i(this.b, w4kVar.b) && e77.i(this.c, w4kVar.c) && e77.i(this.d, w4kVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        n4k n4kVar = this.b;
        int iHashCode2 = (iHashCode + (n4kVar == null ? 0 : n4kVar.hashCode())) * 31;
        k4k k4kVar = this.c;
        int iHashCode3 = (iHashCode2 + (k4kVar == null ? 0 : k4kVar.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrUserRef(id=" + this.a + ", info=" + this.b + ", images=" + this.c + ", plan=" + this.d + ")";
    }

    public w4k(Long l, n4k n4kVar, k4k k4kVar, String str) {
        this.a = l;
        this.b = n4kVar;
        this.c = k4kVar;
        this.d = str;
    }
}
