package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ik2 {
    public static final hk2 Companion = new hk2();
    public static final zj7[] i = {null, null, e77.H(ip7.t, new fd2(4)), null, null, null, null, null};
    public final String a;
    public final Integer b;
    public final wh9 c;
    public final String d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final boolean h;

    public /* synthetic */ ik2(int i2, String str, Integer num, wh9 wh9Var, String str2, String str3, Integer num2, Integer num3, boolean z) {
        if (12 != (i2 & 12)) {
            n7b.c0(i2, 12, gk2.a.e());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        this.c = wh9Var;
        this.d = str2;
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = num2;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = num3;
        }
        if ((i2 & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik2)) {
            return false;
        }
        ik2 ik2Var = (ik2) obj;
        return e77.i(this.a, ik2Var.a) && e77.i(this.b, ik2Var.b) && this.c == ik2Var.c && e77.i(this.d, ik2Var.d) && e77.i(this.e, ik2Var.e) && e77.i(this.f, ik2Var.f) && e77.i(this.g, ik2Var.g) && this.h == ik2Var.h;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iE = bjb.e(fk2.e(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31, this.d);
        String str2 = this.e;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.g;
        return Boolean.hashCode(this.h) + ((iHashCode3 + (num3 != null ? num3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("CollectedItemBackup(backendId=", this.a, ", traktId=", this.b, ", itemMediaType=");
        sbO.append(this.c);
        sbO.append(", collectedAt=");
        sbO.append(this.d);
        sbO.append(", updatedAt=");
        b3.v(this.f, this.e, ", collectedEpisodeCount=", ", collectedSeasonCount=", sbO);
        sbO.append(this.g);
        sbO.append(", remoteConfirmed=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }

    public ik2(String str, wh9 wh9Var, String str2, String str3, Integer num, Integer num2, boolean z) {
        wh9Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = null;
        this.c = wh9Var;
        this.d = str2;
        this.e = str3;
        this.f = num;
        this.g = num2;
        this.h = z;
    }
}
