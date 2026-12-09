package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vt6 implements g8b {
    public static final ut6 Companion = new ut6();
    public static final zj7[] m = {null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new rm5(15))};
    public final n6h a;
    public final Boolean b;
    public final xsf c;
    public final String d;
    public final hl8 e;
    public final bn2 f;
    public final jf5 g;
    public final l1b h;
    public final l1b i;
    public final dl1 j;
    public final vie k;
    public final List l;

    public /* synthetic */ vt6(int i, n6h n6hVar, Boolean bool, xsf xsfVar, String str, hl8 hl8Var, bn2 bn2Var, jf5 jf5Var, l1b l1bVar, l1b l1bVar2, dl1 dl1Var, vie vieVar, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, tt6.a.e());
            throw null;
        }
        this.a = n6hVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i & 4) == 0) {
            this.c = new xsf(new jtf(), new mtf());
        } else {
            this.c = xsfVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = hl8Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bn2Var;
        }
        if ((i & 64) == 0) {
            this.g = jf5.FIT;
        } else {
            this.g = jf5Var;
        }
        int i2 = i & 128;
        l1b l1bVar3 = l1b.e;
        if (i2 == 0) {
            l1b.Companion.getClass();
            this.h = l1bVar3;
        } else {
            this.h = l1bVar;
        }
        if ((i & 256) == 0) {
            l1b.Companion.getClass();
            this.i = l1bVar3;
        } else {
            this.i = l1bVar2;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = dl1Var;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = vieVar;
        }
        this.l = (i & 2048) == 0 ? mp4.q : list;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt6)) {
            return false;
        }
        vt6 vt6Var = (vt6) obj;
        if (!e77.i(this.a, vt6Var.a) || !e77.i(this.b, vt6Var.b) || !e77.i(this.c, vt6Var.c)) {
            return false;
        }
        String str = vt6Var.d;
        String str2 = this.d;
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
        return zEquals && e77.i(this.e, vt6Var.e) && e77.i(this.f, vt6Var.f) && this.g == vt6Var.g && e77.i(this.h, vt6Var.h) && e77.i(this.i, vt6Var.i) && e77.i(this.j, vt6Var.j) && e77.i(this.k, vt6Var.k) && e77.i(this.l, vt6Var.l);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31)) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        hl8 hl8Var = this.e;
        int iHashCode4 = (iHashCode3 + (hl8Var == null ? 0 : hl8Var.hashCode())) * 31;
        bn2 bn2Var = this.f;
        int iHashCode5 = (this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((iHashCode4 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31)) * 31)) * 31)) * 31;
        dl1 dl1Var = this.j;
        int iHashCode6 = (iHashCode5 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.k;
        return this.l.hashCode() + ((iHashCode6 + (vieVar != null ? vieVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageComponent(source=");
        sb.append(this.a);
        sb.append(", visible=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", overrideSourceLid=");
        String str = this.d;
        sb.append((Object) (str == null ? "null" : de8.a(str)));
        sb.append(", maskShape=");
        sb.append(this.e);
        sb.append(", colorOverlay=");
        sb.append(this.f);
        sb.append(", fitMode=");
        sb.append(this.g);
        sb.append(", padding=");
        sb.append(this.h);
        sb.append(", margin=");
        sb.append(this.i);
        sb.append(", border=");
        sb.append(this.j);
        sb.append(", shadow=");
        sb.append(this.k);
        sb.append(", overrides=");
        sb.append(this.l);
        sb.append(')');
        return sb.toString();
    }
}
