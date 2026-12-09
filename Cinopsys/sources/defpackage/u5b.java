package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u5b implements c5b {
    public static final t5b Companion = new t5b();
    public final Boolean a;
    public final String b;
    public final bn2 c;
    public final bn2 d;
    public final String e;
    public final oo5 f;
    public final Integer g;
    public final Integer h;
    public final wk6 i;
    public final xsf j;
    public final l1b k;
    public final l1b l;

    public /* synthetic */ u5b(int i, Boolean bool, String str, bn2 bn2Var, bn2 bn2Var2, String str2, oo5 oo5Var, Integer num, Integer num2, wk6 wk6Var, xsf xsfVar, l1b l1bVar, l1b l1bVar2) {
        this.a = (i & 1) == 0 ? Boolean.TRUE : bool;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bn2Var;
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
            this.f = null;
        } else {
            this.f = oo5Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = wk6Var;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = xsfVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = l1bVar;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = l1bVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    /* JADX WARN: Code duplicated, block: B:31:0x004e  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u5b)) {
            return false;
        }
        u5b u5bVar = (u5b) obj;
        if (!e77.i(this.a, u5bVar.a)) {
            return false;
        }
        String str = u5bVar.b;
        String str2 = this.b;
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
        if (!zEquals || !e77.i(this.c, u5bVar.c) || !e77.i(this.d, u5bVar.d)) {
            return false;
        }
        String str3 = u5bVar.e;
        String str4 = this.e;
        if (str4 == null) {
            if (str3 == null) {
                zEquals2 = true;
            } else {
                zEquals2 = false;
            }
        } else if (str3 == null) {
            zEquals2 = false;
        } else {
            zEquals2 = str4.equals(str3);
        }
        return zEquals2 && this.f == u5bVar.f && e77.i(this.g, u5bVar.g) && e77.i(this.h, u5bVar.h) && this.i == u5bVar.i && e77.i(this.j, u5bVar.j) && e77.i(this.k, u5bVar.k) && e77.i(this.l, u5bVar.l);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        bn2 bn2Var = this.c;
        int iHashCode3 = (iHashCode2 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        bn2 bn2Var2 = this.d;
        int iHashCode4 = (iHashCode3 + (bn2Var2 == null ? 0 : bn2Var2.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        oo5 oo5Var = this.f;
        int iHashCode6 = (iHashCode5 + (oo5Var == null ? 0 : oo5Var.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        wk6 wk6Var = this.i;
        int iHashCode9 = (iHashCode8 + (wk6Var == null ? 0 : wk6Var.hashCode())) * 31;
        xsf xsfVar = this.j;
        int iHashCode10 = (iHashCode9 + (xsfVar == null ? 0 : xsfVar.hashCode())) * 31;
        l1b l1bVar = this.k;
        int iHashCode11 = (iHashCode10 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.l;
        return iHashCode11 + (l1bVar2 != null ? l1bVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PartialTextComponent(visible=");
        sb.append(this.a);
        sb.append(", text=");
        String str = this.b;
        sb.append((Object) (str == null ? "null" : de8.a(str)));
        sb.append(", color=");
        sb.append(this.c);
        sb.append(", backgroundColor=");
        sb.append(this.d);
        sb.append(", fontName=");
        String str2 = this.e;
        sb.append((Object) (str2 != null ? en5.c(str2) : "null"));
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
        sb.append(')');
        return sb.toString();
    }
}
