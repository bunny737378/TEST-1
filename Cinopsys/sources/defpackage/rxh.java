package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rxh {
    public static final qxh Companion = new qxh();
    public final int a;
    public final String b;
    public final oei c;

    public /* synthetic */ rxh(int i, int i2, String str, oei oeiVar) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, pxh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
        this.c = oeiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rxh)) {
            return false;
        }
        rxh rxhVar = (rxh) obj;
        return this.a == rxhVar.a && e77.i(this.b, rxhVar.b) && e77.i(this.c, rxhVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TraktFollowRequest(id=", this.a, ", requestedAt=", this.b, ", user=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
