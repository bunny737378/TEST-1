package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ba5 {
    public static final aa5 Companion = new aa5();
    public static final zj7[] r;
    public final String a;
    public final Map b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final List g;
    public final boolean h;
    public final u85 i;
    public final String j;
    public final String k;
    public final int l;
    public final float m;
    public final float n;
    public final boolean o;
    public final List p;
    public final h95 q;

    static {
        ee4 ee4Var = new ee4((byte) 21);
        ip7 ip7Var = ip7.t;
        r = new zj7[]{null, e77.H(ip7Var, ee4Var), null, null, null, null, e77.H(ip7Var, new ee4((byte) 22)), null, null, null, null, null, null, null, null, e77.H(ip7Var, new ee4((byte) 23)), null};
    }

    public /* synthetic */ ba5(int i, String str, Map map, String str2, String str3, String str4, int i2, List list, boolean z, u85 u85Var, String str5, String str6, int i3, float f, float f2, boolean z2, List list2, h95 h95Var) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = np4.q;
        } else {
            this.b = map;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = "local";
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i2;
        }
        int i4 = i & 64;
        mp4 mp4Var = mp4.q;
        if (i4 == 0) {
            this.g = mp4Var;
        } else {
            this.g = list;
        }
        if ((i & 128) == 0) {
            this.h = true;
        } else {
            this.h = z;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = u85Var;
        }
        if ((i & 512) == 0) {
            this.j = "";
        } else {
            this.j = str5;
        }
        if ((i & 1024) == 0) {
            this.k = "fall";
        } else {
            this.k = str6;
        }
        if ((i & 2048) == 0) {
            this.l = 14;
        } else {
            this.l = i3;
        }
        this.m = (i & 4096) == 0 ? 180.0f : f;
        this.n = (i & 8192) == 0 ? 0.25f : f2;
        if ((i & 16384) == 0) {
            this.o = false;
        } else {
            this.o = z2;
        }
        if ((32768 & i) == 0) {
            this.p = mp4Var;
        } else {
            this.p = list2;
        }
        if ((i & 65536) == 0) {
            this.q = null;
        } else {
            this.q = h95Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba5)) {
            return false;
        }
        ba5 ba5Var = (ba5) obj;
        return e77.i(this.a, ba5Var.a) && e77.i(this.b, ba5Var.b) && e77.i(this.c, ba5Var.c) && e77.i(this.d, ba5Var.d) && e77.i(this.e, ba5Var.e) && this.f == ba5Var.f && e77.i(this.g, ba5Var.g) && this.h == ba5Var.h && e77.i(this.i, ba5Var.i) && e77.i(this.j, ba5Var.j) && e77.i(this.k, ba5Var.k) && this.l == ba5Var.l && Float.compare(this.m, ba5Var.m) == 0 && Float.compare(this.n, ba5Var.n) == 0 && this.o == ba5Var.o && e77.i(this.p, ba5Var.p) && e77.i(this.q, ba5Var.q);
    }

    public final int hashCode() {
        int iD = tb2.d(bjb.f(bjb.b(this.f, bjb.e(bjb.e(bjb.e(bvc.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31, this.g), 31, this.h);
        u85 u85Var = this.i;
        int iF = bjb.f(tb2.d(fk2.b(this.n, fk2.b(this.m, bjb.b(this.l, bjb.e(bjb.e((iD + (u85Var == null ? 0 : u85Var.hashCode())) * 31, 31, this.j), 31, this.k), 31), 31), 31), 31, this.o), 31, this.p);
        h95 h95Var = this.q;
        return iF + (h95Var != null ? h95Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FestiveThemeConfig(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", start=");
        tb2.A(sb, this.c, ", end=", this.d, ", clock=");
        cg5.w(this.f, this.e, ", priority=", ", regions=", sb);
        sb.append(this.g);
        sb.append(", enabled=");
        sb.append(this.h);
        sb.append(", accent=");
        sb.append(this.i);
        sb.append(", sprite=");
        sb.append(this.j);
        sb.append(", motion=");
        cg5.w(this.l, this.k, ", count=", ", tilt=", sb);
        tb2.z(sb, this.m, ", glow=", this.n, ", flicker=");
        sb.append(this.o);
        sb.append(", palette=");
        sb.append(this.p);
        sb.append(", flyby=");
        sb.append(this.q);
        sb.append(")");
        return sb.toString();
    }
}
