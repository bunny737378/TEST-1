package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zne {
    public static final yne Companion = new yne();
    public final String a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final String f;

    public /* synthetic */ zne(int i, String str, String str2, Integer num, Integer num2, Integer num3, String str3) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, xne.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zne)) {
            return false;
        }
        zne zneVar = (zne) obj;
        return e77.i(this.a, zneVar.a) && e77.i(this.b, zneVar.b) && e77.i(this.c, zneVar.c) && e77.i(this.d, zneVar.d) && e77.i(this.e, zneVar.e) && e77.i(this.f, zneVar.f);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.f;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ShareTitleItem(type=", this.a, ", backendId=", this.b, ", season=");
        fk2.y(sbT, this.c, ", episode=", this.d, ", tmdbId=");
        sbT.append(this.e);
        sbT.append(", imdbId=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }

    public zne(String str, String str2, Integer num, Integer num2, Integer num3, String str3, int i) {
        num = (i & 4) != 0 ? null : num;
        num2 = (i & 8) != 0 ? null : num2;
        str3 = (i & 32) != 0 ? null : str3;
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = num2;
        this.e = num3;
        this.f = str3;
    }
}
