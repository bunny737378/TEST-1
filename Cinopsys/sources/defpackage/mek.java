package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class mek {
    public static final lek Companion = new lek();
    public static final zj7[] i;
    public final String a;
    public final String b;
    public final String c;
    public final Map d;
    public final List e;
    public final Map f;
    public final Map g;
    public final wa7 h;

    static {
        o2k o2kVar = new o2k((byte) 16);
        ip7 ip7Var = ip7.t;
        i = new zj7[]{null, null, null, e77.H(ip7Var, o2kVar), e77.H(ip7Var, new o2k((byte) 17)), e77.H(ip7Var, new o2k((byte) 18)), e77.H(ip7Var, new o2k((byte) 19)), null};
    }

    public /* synthetic */ mek(int i2, String str, String str2, String str3, Map map, List list, Map map2, Map map3, wa7 wa7Var) {
        if (3 != (i2 & 3)) {
            n7b.c0(i2, 3, kek.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        int i3 = i2 & 8;
        np4 np4Var = np4.q;
        if (i3 == 0) {
            this.d = np4Var;
        } else {
            this.d = map;
        }
        if ((i2 & 16) == 0) {
            this.e = mp4.q;
        } else {
            this.e = list;
        }
        if ((i2 & 32) == 0) {
            this.f = np4Var;
        } else {
            this.f = map2;
        }
        if ((i2 & 64) == 0) {
            this.g = np4Var;
        } else {
            this.g = map3;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = wa7Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mek)) {
            return false;
        }
        mek mekVar = (mek) obj;
        return e77.i(this.a, mekVar.a) && e77.i(this.b, mekVar.b) && e77.i(this.c, mekVar.c) && e77.i(this.d, mekVar.d) && e77.i(this.e, mekVar.e) && e77.i(this.f, mekVar.f) && e77.i(this.g, mekVar.g) && e77.i(this.h, mekVar.h);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iF = bvc.f(bvc.f(bjb.f(bvc.f((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        wa7 wa7Var = this.h;
        return iF + (wa7Var != null ? wa7Var.hashCode() : 0);
    }

    public final String toString() {
        return "WorkflowStep(id=" + this.a + ", type=" + this.b + ", screenId=" + this.c + ", paramValues=" + this.d + ", triggers=" + this.e + ", outputs=" + this.f + ", triggerActions=" + this.g + ", metadata=" + this.h + ')';
    }
}
