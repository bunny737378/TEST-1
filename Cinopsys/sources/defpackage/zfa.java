package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zfa {
    public final mx6 a;
    public final mx6 b;
    public final boolean c;
    public final wh9 d;
    public final boolean e;
    public final String f;
    public final bea g;
    public final int h;
    public final bea i;
    public final boolean j;

    public zfa(mx6 mx6Var, mx6 mx6Var2, boolean z, wh9 wh9Var, boolean z2, String str, bea beaVar, int i, bea beaVar2, boolean z3) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = mx6Var;
        this.b = mx6Var2;
        this.c = z;
        this.d = wh9Var;
        this.e = z2;
        this.f = str;
        this.g = beaVar;
        this.h = i;
        this.i = beaVar2;
        this.j = z3;
    }

    public static zfa a(zfa zfaVar, mx6 mx6Var, mx6 mx6Var2, wh9 wh9Var, boolean z, String str, bea beaVar, int i, bea beaVar2, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            mx6Var = zfaVar.a;
        }
        mx6 mx6Var3 = mx6Var;
        if ((i2 & 2) != 0) {
            mx6Var2 = zfaVar.b;
        }
        mx6 mx6Var4 = mx6Var2;
        boolean z3 = (i2 & 4) != 0 ? zfaVar.c : false;
        if ((i2 & 8) != 0) {
            wh9Var = zfaVar.d;
        }
        wh9 wh9Var2 = wh9Var;
        if ((i2 & 16) != 0) {
            z = zfaVar.e;
        }
        boolean z4 = z;
        String str2 = (i2 & 32) != 0 ? zfaVar.f : str;
        bea beaVar3 = (i2 & 64) != 0 ? zfaVar.g : beaVar;
        int i3 = (i2 & 128) != 0 ? zfaVar.h : i;
        bea beaVar4 = (i2 & 256) != 0 ? zfaVar.i : beaVar2;
        boolean z5 = (i2 & 512) != 0 ? zfaVar.j : z2;
        zfaVar.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        str2.getClass();
        return new zfa(mx6Var3, mx6Var4, z3, wh9Var2, z4, str2, beaVar3, i3, beaVar4, z5);
    }

    public final mx6 b() {
        return this.a;
    }

    public final String c() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zfa)) {
            return false;
        }
        zfa zfaVar = (zfa) obj;
        return e77.i(this.a, zfaVar.a) && e77.i(this.b, zfaVar.b) && this.c == zfaVar.c && this.d == zfaVar.d && this.e == zfaVar.e && e77.i(this.f, zfaVar.f) && e77.i(this.g, zfaVar.g) && this.h == zfaVar.h && e77.i(this.i, zfaVar.i) && this.j == zfaVar.j;
    }

    public final int hashCode() {
        int iD = tb2.d(fk2.d(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        wh9 wh9Var = this.d;
        int iE = bjb.e(tb2.d((iD + (wh9Var == null ? 0 : wh9Var.hashCode())) * 31, 31, this.e), 31, this.f);
        bea beaVar = this.g;
        int iB = bjb.b(this.h, (iE + (beaVar == null ? 0 : beaVar.hashCode())) * 31, 31);
        bea beaVar2 = this.i;
        return Boolean.hashCode(this.j) + ((iB + (beaVar2 != null ? beaVar2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotesUiState(notes=");
        sb.append(this.a);
        sb.append(", filteredNotes=");
        sb.append(this.b);
        sb.append(", isLoading=");
        sb.append(this.c);
        sb.append(", typeFilter=");
        sb.append(this.d);
        sb.append(", isSearchVisible=");
        bjb.A(", searchQuery=", this.f, ", editingNote=", sb, this.e);
        sb.append(this.g);
        sb.append(", noteMaxLength=");
        sb.append(this.h);
        sb.append(", pendingDeleteNote=");
        sb.append(this.i);
        sb.append(", isDeletingNote=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zfa() {
        dvf dvfVar = dvf.t;
        this(dvfVar, dvfVar, true, null, false, "", null, 500, null, false);
    }
}
