package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class lyi implements g8b {
    public static final kyi Companion = new kyi();
    public static final zj7[] r = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new avi(6)), null};
    public final t7h a;
    public final n6h b;
    public final Boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final xsf h;
    public final jf5 i;
    public final hl8 j;
    public final bn2 k;
    public final l1b l;
    public final l1b m;
    public final dl1 n;
    public final vie o;
    public final List p;
    public final String q;

    public /* synthetic */ lyi(int i, t7h t7hVar, n6h n6hVar, Boolean bool, boolean z, boolean z2, boolean z3, boolean z4, xsf xsfVar, jf5 jf5Var, hl8 hl8Var, bn2 bn2Var, l1b l1bVar, l1b l1bVar2, dl1 dl1Var, vie vieVar, List list, String str) {
        if (65535 != (i & 65535)) {
            n7b.c0(i, 65535, jyi.a.e());
            throw null;
        }
        this.a = t7hVar;
        this.b = n6hVar;
        this.c = bool;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = xsfVar;
        this.i = jf5Var;
        this.j = hl8Var;
        this.k = bn2Var;
        this.l = l1bVar;
        this.m = l1bVar2;
        this.n = dl1Var;
        this.o = vieVar;
        this.p = list;
        if ((i & 65536) == 0) {
            this.q = null;
        } else {
            this.q = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyi)) {
            return false;
        }
        lyi lyiVar = (lyi) obj;
        if (!e77.i(this.a, lyiVar.a) || !e77.i(this.b, lyiVar.b) || !e77.i(this.c, lyiVar.c) || this.d != lyiVar.d || this.e != lyiVar.e || this.f != lyiVar.f || this.g != lyiVar.g || !e77.i(this.h, lyiVar.h) || this.i != lyiVar.i || !e77.i(this.j, lyiVar.j) || !e77.i(this.k, lyiVar.k) || !e77.i(this.l, lyiVar.l) || !e77.i(this.m, lyiVar.m) || !e77.i(this.n, lyiVar.n) || !e77.i(this.o, lyiVar.o) || !e77.i(this.p, lyiVar.p)) {
            return false;
        }
        String str = lyiVar.q;
        String str2 = this.q;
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
        return zEquals;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        n6h n6hVar = this.b;
        int iHashCode2 = (iHashCode + (n6hVar == null ? 0 : n6hVar.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (this.i.hashCode() + ((this.h.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g)) * 31)) * 31;
        hl8 hl8Var = this.j;
        int iHashCode4 = (iHashCode3 + (hl8Var == null ? 0 : hl8Var.hashCode())) * 31;
        bn2 bn2Var = this.k;
        int iHashCode5 = (iHashCode4 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        l1b l1bVar = this.l;
        int iHashCode6 = (iHashCode5 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.m;
        int iHashCode7 = (iHashCode6 + (l1bVar2 == null ? 0 : l1bVar2.hashCode())) * 31;
        dl1 dl1Var = this.n;
        int iHashCode8 = (iHashCode7 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.o;
        int iHashCode9 = (iHashCode8 + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        List list = this.p;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.q;
        return iHashCode10 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoComponent(source=");
        sb.append(this.a);
        sb.append(", fallbackSource=");
        sb.append(this.b);
        sb.append(", visible=");
        sb.append(this.c);
        sb.append(", showControls=");
        sb.append(this.d);
        sb.append(", autoplay=");
        sb.append(this.e);
        sb.append(", loop=");
        sb.append(this.f);
        sb.append(", muteAudio=");
        sb.append(this.g);
        sb.append(", size=");
        sb.append(this.h);
        sb.append(", fitMode=");
        sb.append(this.i);
        sb.append(", maskShape=");
        sb.append(this.j);
        sb.append(", colorOverlay=");
        sb.append(this.k);
        sb.append(", padding=");
        sb.append(this.l);
        sb.append(", margin=");
        sb.append(this.m);
        sb.append(", border=");
        sb.append(this.n);
        sb.append(", shadow=");
        sb.append(this.o);
        sb.append(", overrides=");
        sb.append(this.p);
        sb.append(", overrideVideoLid=");
        String str = this.q;
        sb.append((Object) (str == null ? "null" : de8.a(str)));
        sb.append(')');
        return sb.toString();
    }
}
