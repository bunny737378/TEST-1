package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class u9e {
    public static final t9e Companion = new t9e();
    public static final zj7[] e = {e77.H(ip7.t, new s1e((byte) 2)), null, null, null};
    public final List a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ u9e(int i, String str, String str2, String str3, List list) {
        this.a = (i & 1) == 0 ? mp4.q : list;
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

    public final List a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9e)) {
            return false;
        }
        u9e u9eVar = (u9e) obj;
        return e77.i(this.a, u9eVar.a) && e77.i(this.b, u9eVar.b) && e77.i(this.c, u9eVar.c) && e77.i(this.d, u9eVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ServiceAvatarBackup(backends=");
        sb.append(this.a);
        sb.append(", base64=");
        sb.append(this.b);
        sb.append(", extension=");
        return cg5.r(sb, this.c, ", recipe=", this.d, ")");
    }

    public u9e(String str, String str2, String str3, ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }
}
