package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rtc {
    public final int a;
    public final int b;

    public rtc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rtc)) {
            return false;
        }
        rtc rtcVar = (rtc) obj;
        return this.a == rtcVar.a && this.b == rtcVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "RatingCount(rating=", ", count=", ")");
    }
}
