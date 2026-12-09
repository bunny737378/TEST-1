package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gab {
    public static final fab Companion = new fab();
    public static final ga7 i = ha7.d;
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;
    public final String h;

    public /* synthetic */ gab(int i2, String str, String str2, int i3, String str3, boolean z, String str4, String str5, String str6) {
        if (127 != (i2 & 127)) {
            n7b.c0(i2, 127, eab.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i3;
        this.d = str3;
        this.e = z;
        this.f = str4;
        this.g = str5;
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gab)) {
            return false;
        }
        gab gabVar = (gab) obj;
        return e77.i(this.a, gabVar.a) && e77.i(this.b, gabVar.b) && this.c == gabVar.c && e77.i(this.d, gabVar.d) && this.e == gabVar.e && e77.i(this.f, gabVar.f) && e77.i(this.g, gabVar.g) && e77.i(this.h, gabVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iE = bjb.e(bjb.e(tb2.d(bjb.e(bjb.b(this.c, bjb.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        String str2 = this.h;
        return iE + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaywallPostReceiptData(paywallID=");
        sb.append(this.a);
        sb.append(", sessionID=");
        sb.append(this.b);
        sb.append(", revision=");
        sb.append(this.c);
        sb.append(", displayMode=");
        sb.append(this.d);
        sb.append(", darkMode=");
        sb.append(this.e);
        sb.append(", localeIdentifier=");
        sb.append(this.f);
        sb.append(", offeringId=");
        sb.append(this.g);
        sb.append(", traceId=");
        return tb2.p(sb, this.h, ')');
    }

    public gab(String str, String str2, int i2, String str3, boolean z, String str4, String str5, String str6) {
        bjb.z(str3, str4, str5);
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = str3;
        this.e = z;
        this.f = str4;
        this.g = str5;
        this.h = str6;
    }
}
