package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class i5b implements c5b {
    public static final h5b Companion = new h5b();
    public final Boolean a;
    public final n6h b;
    public final xsf c;
    public final String d;
    public final jf5 e;
    public final hl8 f;
    public final bn2 g;
    public final l1b h;
    public final l1b i;
    public final dl1 j;
    public final vie k;

    public /* synthetic */ i5b(int i, Boolean bool, n6h n6hVar, xsf xsfVar, String str, jf5 jf5Var, hl8 hl8Var, bn2 bn2Var, l1b l1bVar, l1b l1bVar2, dl1 dl1Var, vie vieVar) {
        this.a = (i & 1) == 0 ? Boolean.TRUE : bool;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = n6hVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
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
            this.e = jf5Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = hl8Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bn2Var;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = l1bVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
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
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5b)) {
            return false;
        }
        i5b i5bVar = (i5b) obj;
        if (!e77.i(this.a, i5bVar.a) || !e77.i(this.b, i5bVar.b) || !e77.i(this.c, i5bVar.c)) {
            return false;
        }
        String str = i5bVar.d;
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
        return zEquals && this.e == i5bVar.e && e77.i(this.f, i5bVar.f) && e77.i(this.g, i5bVar.g) && e77.i(this.h, i5bVar.h) && e77.i(this.i, i5bVar.i) && e77.i(this.j, i5bVar.j) && e77.i(this.k, i5bVar.k);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        n6h n6hVar = this.b;
        int iHashCode2 = (iHashCode + (n6hVar == null ? 0 : n6hVar.hashCode())) * 31;
        xsf xsfVar = this.c;
        int iHashCode3 = (iHashCode2 + (xsfVar == null ? 0 : xsfVar.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        jf5 jf5Var = this.e;
        int iHashCode5 = (iHashCode4 + (jf5Var == null ? 0 : jf5Var.hashCode())) * 31;
        hl8 hl8Var = this.f;
        int iHashCode6 = (iHashCode5 + (hl8Var == null ? 0 : hl8Var.hashCode())) * 31;
        bn2 bn2Var = this.g;
        int iHashCode7 = (iHashCode6 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        l1b l1bVar = this.h;
        int iHashCode8 = (iHashCode7 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.i;
        int iHashCode9 = (iHashCode8 + (l1bVar2 == null ? 0 : l1bVar2.hashCode())) * 31;
        dl1 dl1Var = this.j;
        int iHashCode10 = (iHashCode9 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.k;
        return iHashCode10 + (vieVar != null ? vieVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PartialImageComponent(visible=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", overrideSourceLid=");
        String str = this.d;
        sb.append((Object) (str == null ? "null" : de8.a(str)));
        sb.append(", fitMode=");
        sb.append(this.e);
        sb.append(", maskShape=");
        sb.append(this.f);
        sb.append(", colorOverlay=");
        sb.append(this.g);
        sb.append(", padding=");
        sb.append(this.h);
        sb.append(", margin=");
        sb.append(this.i);
        sb.append(", border=");
        sb.append(this.j);
        sb.append(", shadow=");
        sb.append(this.k);
        sb.append(')');
        return sb.toString();
    }
}
