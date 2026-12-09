package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class lzg implements g8b {
    public static final kzg Companion = new kzg();
    public static final zj7[] o = {null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new neg(16)), null};
    public final String a;
    public final bn2 b;
    public final Boolean c;
    public final bn2 d;
    public final String e;
    public final oo5 f;
    public final Integer g;
    public final int h;
    public final wk6 i;
    public final xsf j;
    public final l1b k;
    public final l1b l;
    public final List m;
    public final String n;

    public /* synthetic */ lzg(int i, String str, bn2 bn2Var, Boolean bool, bn2 bn2Var2, String str2, oo5 oo5Var, Integer num, int i2, wk6 wk6Var, xsf xsfVar, l1b l1bVar, l1b l1bVar2, List list, String str3) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, jzg.a.e());
            throw null;
        }
        this.a = str;
        this.b = bn2Var;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bool;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bn2Var2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = oo5.REGULAR;
        } else {
            this.f = oo5Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
        if ((i & 128) == 0) {
            this.h = 15;
        } else {
            this.h = i2;
        }
        if ((i & 256) == 0) {
            this.i = wk6.CENTER;
        } else {
            this.i = wk6Var;
        }
        if ((i & 512) == 0) {
            this.j = new xsf(new jtf(), new mtf());
        } else {
            this.j = xsfVar;
        }
        int i3 = i & 1024;
        l1b l1bVar3 = l1b.e;
        if (i3 == 0) {
            l1b.Companion.getClass();
            this.k = l1bVar3;
        } else {
            this.k = l1bVar;
        }
        if ((i & 2048) == 0) {
            l1b.Companion.getClass();
            this.l = l1bVar3;
        } else {
            this.l = l1bVar2;
        }
        this.m = (i & 4096) == 0 ? mp4.q : list;
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lzg)) {
            return false;
        }
        lzg lzgVar = (lzg) obj;
        if (!e77.i(this.a, lzgVar.a) || !e77.i(this.b, lzgVar.b) || !e77.i(this.c, lzgVar.c) || !e77.i(this.d, lzgVar.d)) {
            return false;
        }
        String str = lzgVar.e;
        String str2 = this.e;
        if (str2 == null) {
            if (str == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (str == null) {
            zEquals = false;
        } else {
            zEquals = str2.equals(str);
        }
        return zEquals && this.f == lzgVar.f && e77.i(this.g, lzgVar.g) && this.h == lzgVar.h && this.i == lzgVar.i && e77.i(this.j, lzgVar.j) && e77.i(this.k, lzgVar.k) && e77.i(this.l, lzgVar.l) && e77.i(this.m, lzgVar.m) && e77.i(this.n, lzgVar.n);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Boolean bool = this.c;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        bn2 bn2Var = this.d;
        int iHashCode3 = (iHashCode2 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        String str = this.e;
        int iHashCode4 = (this.f.hashCode() + ((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Integer num = this.g;
        int iF = bjb.f((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.h) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.m);
        String str2 = this.n;
        return iF + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextComponent(text=");
        sb.append((Object) de8.a(this.a));
        sb.append(", color=");
        sb.append(this.b);
        sb.append(", visible=");
        sb.append(this.c);
        sb.append(", backgroundColor=");
        sb.append(this.d);
        sb.append(", fontName=");
        String str = this.e;
        sb.append((Object) (str == null ? "null" : en5.c(str)));
        sb.append(", fontWeight=");
        sb.append(this.f);
        sb.append(", fontWeightInt=");
        sb.append(this.g);
        sb.append(", fontSize=");
        sb.append(this.h);
        sb.append(", horizontalAlignment=");
        sb.append(this.i);
        sb.append(", size=");
        sb.append(this.j);
        sb.append(", padding=");
        sb.append(this.k);
        sb.append(", margin=");
        sb.append(this.l);
        sb.append(", overrides=");
        sb.append(this.m);
        sb.append(", name=");
        return tb2.p(sb, this.n, ')');
    }
}
