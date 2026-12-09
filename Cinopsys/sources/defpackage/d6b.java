package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class d6b implements c5b {
    public static final c6b Companion = new c6b();
    public final t7h a;
    public final n6h b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;
    public final Boolean f;
    public final Boolean g;
    public final xsf h;
    public final jf5 i;
    public final hl8 j;
    public final bn2 k;
    public final l1b l;
    public final l1b m;
    public final dl1 n;
    public final vie o;
    public final String p;

    public /* synthetic */ d6b(int i, t7h t7hVar, n6h n6hVar, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, xsf xsfVar, jf5 jf5Var, hl8 hl8Var, bn2 bn2Var, l1b l1bVar, l1b l1bVar2, dl1 dl1Var, vie vieVar, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = t7hVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = n6hVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bool;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = xsfVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = jf5Var;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = hl8Var;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = bn2Var;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = l1bVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = l1bVar2;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = dl1Var;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = vieVar;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d6b)) {
            return false;
        }
        d6b d6bVar = (d6b) obj;
        if (!e77.i(this.a, d6bVar.a) || !e77.i(this.b, d6bVar.b) || !e77.i(this.c, d6bVar.c) || !e77.i(this.d, d6bVar.d) || !e77.i(this.e, d6bVar.e) || !e77.i(this.f, d6bVar.f) || !e77.i(this.g, d6bVar.g) || !e77.i(this.h, d6bVar.h) || this.i != d6bVar.i || !e77.i(this.j, d6bVar.j) || !e77.i(this.k, d6bVar.k) || !e77.i(this.l, d6bVar.l) || !e77.i(this.m, d6bVar.m) || !e77.i(this.n, d6bVar.n) || !e77.i(this.o, d6bVar.o)) {
            return false;
        }
        String str = d6bVar.p;
        String str2 = this.p;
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
        t7h t7hVar = this.a;
        int iHashCode = (t7hVar == null ? 0 : t7hVar.hashCode()) * 31;
        n6h n6hVar = this.b;
        int iHashCode2 = (iHashCode + (n6hVar == null ? 0 : n6hVar.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.d;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.e;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.f;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.g;
        int iHashCode7 = (iHashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        xsf xsfVar = this.h;
        int iHashCode8 = (iHashCode7 + (xsfVar == null ? 0 : xsfVar.hashCode())) * 31;
        jf5 jf5Var = this.i;
        int iHashCode9 = (iHashCode8 + (jf5Var == null ? 0 : jf5Var.hashCode())) * 31;
        hl8 hl8Var = this.j;
        int iHashCode10 = (iHashCode9 + (hl8Var == null ? 0 : hl8Var.hashCode())) * 31;
        bn2 bn2Var = this.k;
        int iHashCode11 = (iHashCode10 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        l1b l1bVar = this.l;
        int iHashCode12 = (iHashCode11 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.m;
        int iHashCode13 = (iHashCode12 + (l1bVar2 == null ? 0 : l1bVar2.hashCode())) * 31;
        dl1 dl1Var = this.n;
        int iHashCode14 = (iHashCode13 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.o;
        int iHashCode15 = (iHashCode14 + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        String str = this.p;
        return iHashCode15 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PartialVideoComponent(source=");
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
        sb.append(", overrideVideoLid=");
        String str = this.p;
        sb.append((Object) (str == null ? "null" : de8.a(str)));
        sb.append(')');
        return sb.toString();
    }
}
