package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ei {
    public final String a;
    public final wv0 b;
    public final mx6 c;
    public final String d;
    public final mx6 e;
    public final boolean f;
    public final deb g;
    public final deb h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public ei(String str, wv0 wv0Var, mx6 mx6Var, String str2, mx6 mx6Var2, boolean z, deb debVar, deb debVar2, boolean z2, boolean z3, boolean z4) {
        mx6Var.getClass();
        debVar.getClass();
        debVar2.getClass();
        this.a = str;
        this.b = wv0Var;
        this.c = mx6Var;
        this.d = str2;
        this.e = mx6Var2;
        this.f = z;
        this.g = debVar;
        this.h = debVar2;
        this.i = z2;
        this.j = z3;
        this.k = z4;
    }

    public static ei a(ei eiVar, String str, mx6 mx6Var, String str2, mx6 mx6Var2, boolean z, deb debVar, deb debVar2, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            str = eiVar.a;
        }
        String str3 = str;
        wv0 wv0Var = eiVar.b;
        mx6 mx6Var3 = (i & 4) != 0 ? eiVar.c : mx6Var;
        String str4 = (i & 8) != 0 ? eiVar.d : str2;
        mx6 mx6Var4 = (i & 16) != 0 ? eiVar.e : mx6Var2;
        boolean z4 = (i & 32) != 0 ? eiVar.f : z;
        deb debVar3 = (i & 64) != 0 ? eiVar.g : debVar;
        deb debVar4 = (i & 128) != 0 ? eiVar.h : debVar2;
        boolean z5 = (i & 256) != 0 ? eiVar.i : z2;
        boolean z6 = (i & 512) != 0 ? eiVar.j : z3;
        boolean z7 = (i & 1024) != 0 ? eiVar.k : true;
        eiVar.getClass();
        str3.getClass();
        mx6Var3.getClass();
        str4.getClass();
        debVar3.getClass();
        debVar4.getClass();
        return new ei(str3, wv0Var, mx6Var3, str4, mx6Var4, z4, debVar3, debVar4, z5, z6, z7);
    }

    public final boolean b() {
        ArrayList arrayListC = c();
        if (!arrayListC.isEmpty()) {
            if (arrayListC.isEmpty()) {
                return true;
            }
            int size = arrayListC.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListC.get(i);
                i++;
                if (!this.h.contains(wj7.H((pz7) obj))) {
                }
            }
            return true;
        }
        return false;
    }

    public final ArrayList c() {
        Iterable iterable = this.e;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!this.g.contains(wj7.H((pz7) obj))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei)) {
            return false;
        }
        ei eiVar = (ei) obj;
        return this.a.equals(eiVar.a) && this.b == eiVar.b && e77.i(this.c, eiVar.c) && this.d.equals(eiVar.d) && e77.i(this.e, eiVar.e) && this.f == eiVar.f && e77.i(this.g, eiVar.g) && e77.i(this.h, eiVar.h) && this.i == eiVar.i && this.j == eiVar.j && this.k == eiVar.k;
    }

    public final int hashCode() {
        int iE = bjb.e(fk2.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31, this.d);
        mx6 mx6Var = this.e;
        return Boolean.hashCode(this.k) + tb2.d(tb2.d(ee6.f(this.h, ee6.f(this.g, tb2.d((iE + (mx6Var == null ? 0 : mx6Var.hashCode())) * 31, 31, this.f), 31), 31), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddFromListsUiState(targetName=");
        sb.append(this.a);
        sb.append(", activeBackend=");
        sb.append(this.b);
        sb.append(", sources=");
        sb.append(this.c);
        sb.append(", selectedSourceId=");
        sb.append(this.d);
        sb.append(", items=");
        b3.w(sb, this.e, ", loadFailed=", this.f, ", inTargetKeys=");
        sb.append(this.g);
        sb.append(", pickedKeys=");
        sb.append(this.h);
        sb.append(", isAdding=");
        ee6.t(sb, this.i, ", addFailed=", this.j, ", finished=");
        return lra.r(sb, this.k, ")");
    }
}
