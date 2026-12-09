package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class f5b implements c5b {
    public static final e5b Companion = new e5b();
    public final Boolean a;
    public final String b;
    public final String c;
    public final fs6 d;
    public final xsf e;
    public final bn2 f;
    public final l1b g;
    public final l1b h;
    public final is6 i;

    public /* synthetic */ f5b(int i, Boolean bool, String str, String str2, fs6 fs6Var, xsf xsfVar, bn2 bn2Var, l1b l1bVar, l1b l1bVar2, is6 is6Var) {
        this.a = (i & 1) == 0 ? Boolean.TRUE : bool;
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
            this.d = fs6Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = xsfVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bn2Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l1bVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = l1bVar2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = is6Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5b)) {
            return false;
        }
        f5b f5bVar = (f5b) obj;
        return e77.i(this.a, f5bVar.a) && e77.i(this.b, f5bVar.b) && e77.i(this.c, f5bVar.c) && e77.i(this.d, f5bVar.d) && e77.i(this.e, f5bVar.e) && e77.i(this.f, f5bVar.f) && e77.i(this.g, f5bVar.g) && e77.i(this.h, f5bVar.h) && e77.i(this.i, f5bVar.i);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        fs6 fs6Var = this.d;
        int iHashCode4 = (iHashCode3 + (fs6Var == null ? 0 : fs6Var.a.hashCode())) * 31;
        xsf xsfVar = this.e;
        int iHashCode5 = (iHashCode4 + (xsfVar == null ? 0 : xsfVar.hashCode())) * 31;
        bn2 bn2Var = this.f;
        int iHashCode6 = (iHashCode5 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        l1b l1bVar = this.g;
        int iHashCode7 = (iHashCode6 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.h;
        int iHashCode8 = (iHashCode7 + (l1bVar2 == null ? 0 : l1bVar2.hashCode())) * 31;
        is6 is6Var = this.i;
        return iHashCode8 + (is6Var != null ? is6Var.hashCode() : 0);
    }

    public final String toString() {
        return "PartialIconComponent(visible=" + this.a + ", baseUrl=" + this.b + ", iconName=" + this.c + ", formats=" + this.d + ", size=" + this.e + ", color=" + this.f + ", padding=" + this.g + ", margin=" + this.h + ", iconBackground=" + this.i + ')';
    }
}
