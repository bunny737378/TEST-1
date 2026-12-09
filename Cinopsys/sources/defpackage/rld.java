package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rld {
    public final boolean a;
    public final String b;
    public final omd c;
    public final mx6 d;
    public final mx6 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final ym4 i;

    public rld(boolean z, String str, omd omdVar, mx6 mx6Var, mx6 mx6Var2, boolean z2, boolean z3, boolean z4, ym4 ym4Var) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = z;
        this.b = str;
        this.c = omdVar;
        this.d = mx6Var;
        this.e = mx6Var2;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = ym4Var;
    }

    public static rld a(rld rldVar, String str, omd omdVar, mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2, ym4 ym4Var, int i) {
        boolean z3 = (i & 1) != 0 ? rldVar.a : true;
        if ((i & 2) != 0) {
            str = rldVar.b;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            omdVar = rldVar.c;
        }
        omd omdVar2 = omdVar;
        mx6 mx6Var3 = (i & 8) != 0 ? rldVar.d : mx6Var;
        mx6 mx6Var4 = (i & 16) != 0 ? rldVar.e : mx6Var2;
        boolean z4 = (i & 32) != 0 ? rldVar.f : z;
        boolean z5 = (i & 64) != 0 ? rldVar.g : true;
        boolean z6 = (i & 128) != 0 ? rldVar.h : z2;
        ym4 ym4Var2 = (i & 256) != 0 ? rldVar.i : ym4Var;
        rldVar.getClass();
        str2.getClass();
        omdVar2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        return new rld(z3, str2, omdVar2, mx6Var3, mx6Var4, z4, z5, z6, ym4Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rld)) {
            return false;
        }
        rld rldVar = (rld) obj;
        return this.a == rldVar.a && this.b.equals(rldVar.b) && this.c.equals(rldVar.c) && e77.i(this.d, rldVar.d) && e77.i(this.e, rldVar.e) && this.f == rldVar.f && this.g == rldVar.g && this.h == rldVar.h && this.i == rldVar.i;
    }

    public final int hashCode() {
        return this.i.hashCode() + tb2.d(tb2.d(tb2.d(fk2.d(this.e, fk2.d(this.d, (this.c.hashCode() + bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31), 31), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedFilterEditorUiState(isEdit=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", filter=");
        sb.append(this.c);
        sb.append(", genreOptions=");
        sb.append(this.d);
        sb.append(", networkOptions=");
        b3.w(sb, this.e, ", isSaving=", this.f, ", loadFailed=");
        ee6.t(sb, this.g, ", saveFailed=", this.h, ", mode=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
