package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s6d {
    public final boolean a;
    public final mx6 b;
    public final mx6 c;
    public final deb d;
    public final deb e;

    public s6d(boolean z, mx6 mx6Var, mx6 mx6Var2, deb debVar, deb debVar2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        debVar.getClass();
        debVar2.getClass();
        this.a = z;
        this.b = mx6Var;
        this.c = mx6Var2;
        this.d = debVar;
        this.e = debVar2;
    }

    public static s6d a(s6d s6dVar, boolean z, mx6 mx6Var, mx6 mx6Var2, deb debVar, deb debVar2, int i) {
        if ((i & 1) != 0) {
            z = s6dVar.a;
        }
        boolean z2 = z;
        if ((i & 2) != 0) {
            mx6Var = s6dVar.b;
        }
        mx6 mx6Var3 = mx6Var;
        if ((i & 4) != 0) {
            mx6Var2 = s6dVar.c;
        }
        mx6 mx6Var4 = mx6Var2;
        if ((i & 8) != 0) {
            debVar = s6dVar.d;
        }
        deb debVar3 = debVar;
        if ((i & 16) != 0) {
            debVar2 = s6dVar.e;
        }
        deb debVar4 = debVar2;
        s6dVar.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        debVar3.getClass();
        debVar4.getClass();
        return new s6d(z2, mx6Var3, mx6Var4, debVar3, debVar4);
    }

    public final deb b() {
        return this.a ? this.e : this.d;
    }

    public final mx6 c() {
        return this.a ? this.c : this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6d)) {
            return false;
        }
        s6d s6dVar = (s6d) obj;
        return this.a == s6dVar.a && e77.i(this.b, s6dVar.b) && e77.i(this.c, s6dVar.c) && e77.i(this.d, s6dVar.d) && e77.i(this.e, s6dVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ee6.f(this.d, fk2.d(this.c, fk2.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "ReorderDetailSectionsUiState(isShow=" + this.a + ", movieOrder=" + this.b + ", showOrder=" + this.c + ", movieHidden=" + this.d + ", showHidden=" + this.e + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s6d() {
        dvf dvfVar = dvf.t;
        deb debVar = deb.v;
        this(false, dvfVar, dvfVar, debVar, debVar);
    }
}
