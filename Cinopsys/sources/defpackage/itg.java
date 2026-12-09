package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class itg {
    public static final htg Companion = new htg();
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final String f;
    public final long g;
    public final int h;
    public final String i;

    public /* synthetic */ itg(int i, String str, String str2, String str3, Integer num, Integer num2, String str4, long j, int i2, String str5) {
        if (71 != (i & 71)) {
            n7b.c0(i, 71, gtg.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        this.g = j;
        if ((i & 128) == 0) {
            this.h = 0;
        } else {
            this.h = i2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof itg)) {
            return false;
        }
        itg itgVar = (itg) obj;
        return e77.i(this.a, itgVar.a) && e77.i(this.b, itgVar.b) && e77.i(this.c, itgVar.c) && e77.i(this.d, itgVar.d) && e77.i(this.e, itgVar.e) && e77.i(this.f, itgVar.f) && this.g == itgVar.g && this.h == itgVar.h && e77.i(this.i, itgVar.i);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f;
        int iB = bjb.b(this.h, bjb.d((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.g), 31);
        String str2 = this.i;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SyncQueueBackup(operationType=", this.a, ", mediaType=", this.b, ", backendId=");
        b3.v(this.d, this.c, ", seasonNumber=", ", episodeNumber=", sbT);
        fk2.v(this.e, ", payload=", this.f, ", createdAt=", sbT);
        sbT.append(this.g);
        sbT.append(", retryCount=");
        sbT.append(this.h);
        return bjb.t(sbT, ", lastError=", this.i, ")");
    }

    public itg(String str, String str2, String str3, Integer num, Integer num2, String str4, long j, int i, String str5) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = num2;
        this.f = str4;
        this.g = j;
        this.h = i;
        this.i = str5;
    }
}
