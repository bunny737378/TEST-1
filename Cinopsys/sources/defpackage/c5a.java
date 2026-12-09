package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c5a {
    public final mx6 a;
    public final boolean b;
    public final String c;
    public final jp2 d;
    public final tdb e;
    public final boolean f;
    public final String g;
    public final qti h;
    public final String i;
    public final boolean j;
    public final euh k;
    public final boolean l;
    public final boolean m;
    public final Long n;
    public final boolean o;
    public final String p;

    public c5a(mx6 mx6Var, boolean z, String str, jp2 jp2Var, tdb tdbVar, boolean z2, String str2, qti qtiVar, String str3, boolean z3, euh euhVar, boolean z4, boolean z5, Long l, boolean z6, String str4) {
        mx6Var.getClass();
        this.a = mx6Var;
        this.b = z;
        this.c = str;
        this.d = jp2Var;
        this.e = tdbVar;
        this.f = z2;
        this.g = str2;
        this.h = qtiVar;
        this.i = str3;
        this.j = z3;
        this.k = euhVar;
        this.l = z4;
        this.m = z5;
        this.n = l;
        this.o = z6;
        this.p = str4;
    }

    public static c5a a(c5a c5aVar, mx6 mx6Var, String str, jp2 jp2Var, tdb tdbVar, boolean z, String str2, qti qtiVar, String str3, boolean z2, euh euhVar, boolean z3, boolean z4, Long l, boolean z5, String str4, int i) {
        mx6 mx6Var2 = (i & 1) != 0 ? c5aVar.a : mx6Var;
        boolean z6 = (i & 2) != 0 ? c5aVar.b : false;
        String str5 = (i & 4) != 0 ? c5aVar.c : str;
        jp2 jp2Var2 = (i & 8) != 0 ? c5aVar.d : jp2Var;
        tdb tdbVar2 = (i & 16) != 0 ? c5aVar.e : tdbVar;
        boolean z7 = (i & 32) != 0 ? c5aVar.f : z;
        String str6 = (i & 64) != 0 ? c5aVar.g : str2;
        qti qtiVar2 = (i & 128) != 0 ? c5aVar.h : qtiVar;
        String str7 = (i & 256) != 0 ? c5aVar.i : str3;
        boolean z8 = (i & 512) != 0 ? c5aVar.j : z2;
        euh euhVar2 = (i & 1024) != 0 ? c5aVar.k : euhVar;
        boolean z9 = (i & 2048) != 0 ? c5aVar.l : z3;
        boolean z10 = (i & 4096) != 0 ? c5aVar.m : z4;
        Long l2 = (i & 8192) != 0 ? c5aVar.n : l;
        mx6 mx6Var3 = mx6Var2;
        boolean z11 = (i & 16384) != 0 ? c5aVar.o : z5;
        String str8 = (i & 32768) != 0 ? c5aVar.p : str4;
        c5aVar.getClass();
        mx6Var3.getClass();
        jp2Var2.getClass();
        tdbVar2.getClass();
        str6.getClass();
        str7.getClass();
        return new c5a(mx6Var3, z6, str5, jp2Var2, tdbVar2, z7, str6, qtiVar2, str7, z8, euhVar2, z9, z10, l2, z11, str8);
    }

    public final tdb b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5a)) {
            return false;
        }
        c5a c5aVar = (c5a) obj;
        return e77.i(this.a, c5aVar.a) && this.b == c5aVar.b && e77.i(this.c, c5aVar.c) && this.d == c5aVar.d && e77.i(this.e, c5aVar.e) && this.f == c5aVar.f && e77.i(this.g, c5aVar.g) && e77.i(this.h, c5aVar.h) && e77.i(this.i, c5aVar.i) && this.j == c5aVar.j && e77.i(this.k, c5aVar.k) && this.l == c5aVar.l && this.m == c5aVar.m && e77.i(this.n, c5aVar.n) && this.o == c5aVar.o && e77.i(this.p, c5aVar.p);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iE = bjb.e(tb2.d(fk2.f(this.e, (this.d.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31), 31, this.f), 31, this.g);
        qti qtiVar = this.h;
        int iD2 = tb2.d(bjb.e((iE + (qtiVar == null ? 0 : qtiVar.hashCode())) * 31, 31, this.i), 31, this.j);
        euh euhVar = this.k;
        int iD3 = tb2.d(tb2.d((iD2 + (euhVar == null ? 0 : euhVar.hashCode())) * 31, 31, this.l), 31, this.m);
        Long l = this.n;
        int iD4 = tb2.d((iD3 + (l == null ? 0 : l.hashCode())) * 31, 31, this.o);
        String str2 = this.p;
        return iD4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MyCommentsUiState(comments=");
        sb.append(this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", typeFilter=");
        sb.append(this.c);
        sb.append(", kindFilter=");
        sb.append(this.d);
        sb.append(", replies=");
        sb.append(this.e);
        sb.append(", isSearchVisible=");
        sb.append(this.f);
        sb.append(", searchQuery=");
        sb.append(this.g);
        sb.append(", editingComment=");
        sb.append(this.h);
        sb.append(", editText=");
        bvc.x(this.i, ", editSpoiler=", ", editGif=", sb, this.j);
        sb.append(this.k);
        sb.append(", canAttachGif=");
        sb.append(this.l);
        sb.append(", isSavingEdit=");
        sb.append(this.m);
        sb.append(", pendingDeleteCommentId=");
        sb.append(this.n);
        sb.append(", isDeleting=");
        sb.append(this.o);
        sb.append(", actionError=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c5a() {
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        this(dvf.t, true, null, jp2.q, vdbVar, false, "", null, "", false, null, false, false, null, false, null);
    }
}
