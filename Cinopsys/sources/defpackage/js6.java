package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class js6 implements g8b {
    public static final cs6 Companion = new cs6();
    public static final zj7[] k = {null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new rm5(14))};
    public final String a;
    public final String b;
    public final fs6 c;
    public final Boolean d;
    public final xsf e;
    public final bn2 f;
    public final l1b g;
    public final l1b h;
    public final is6 i;
    public final List j;

    public /* synthetic */ js6(int i, String str, String str2, fs6 fs6Var, Boolean bool, xsf xsfVar, bn2 bn2Var, l1b l1bVar, l1b l1bVar2, is6 is6Var, List list) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, bs6.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = fs6Var;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
        if ((i & 16) == 0) {
            this.e = new xsf(new jtf(), new mtf());
        } else {
            this.e = xsfVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bn2Var;
        }
        int i2 = i & 64;
        l1b l1bVar3 = l1b.e;
        if (i2 == 0) {
            l1b.Companion.getClass();
            this.g = l1bVar3;
        } else {
            this.g = l1bVar;
        }
        if ((i & 128) == 0) {
            l1b.Companion.getClass();
            this.h = l1bVar3;
        } else {
            this.h = l1bVar2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = is6Var;
        }
        if ((i & 512) == 0) {
            this.j = mp4.q;
        } else {
            this.j = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js6)) {
            return false;
        }
        js6 js6Var = (js6) obj;
        return e77.i(this.a, js6Var.a) && e77.i(this.b, js6Var.b) && e77.i(this.c, js6Var.c) && e77.i(this.d, js6Var.d) && e77.i(this.e, js6Var.e) && e77.i(this.f, js6Var.f) && e77.i(this.g, js6Var.g) && e77.i(this.h, js6Var.h) && e77.i(this.i, js6Var.i) && e77.i(this.j, js6Var.j);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c.a);
        Boolean bool = this.d;
        int iHashCode = (this.e.hashCode() + ((iE + (bool == null ? 0 : bool.hashCode())) * 31)) * 31;
        bn2 bn2Var = this.f;
        int iHashCode2 = (this.h.hashCode() + ((this.g.hashCode() + ((iHashCode + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31)) * 31)) * 31;
        is6 is6Var = this.i;
        return this.j.hashCode() + ((iHashCode2 + (is6Var != null ? is6Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "IconComponent(baseUrl=" + this.a + ", iconName=" + this.b + ", formats=" + this.c + ", visible=" + this.d + ", size=" + this.e + ", color=" + this.f + ", padding=" + this.g + ", margin=" + this.h + ", iconBackground=" + this.i + ", overrides=" + this.j + ')';
    }
}
