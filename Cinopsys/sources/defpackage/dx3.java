package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class dx3 implements rw6 {
    public int a;
    public final Object b;
    public Object c;
    public final Object d;

    public dx3(String str, int i) {
        str.getClass();
        ea8 ea8VarB = ca8.b(ea8.Companion, str);
        this.b = ea8VarB;
        int i2 = 0;
        int i3 = 3;
        this.c = ia8.c(ea8VarB, new zq3(i2, i2, i - 1, i3));
        this.d = tl8.A(ea8VarB, new zq3(i2, i2, 1, i3)).toString();
        this.a = i + 2;
    }

    @Override // defpackage.rw6
    public final int a() {
        q0h q0hVar = (q0h) this.c;
        return q0hVar != null ? q0hVar.u.length() : ((egi) this.b).f().u.length();
    }

    @Override // defpackage.rw6
    public final long b(long j) {
        egi egiVar = (egi) this.b;
        return (egiVar.d == null && egiVar.c == null) ? j : egiVar.h(j);
    }

    @Override // defpackage.rw6
    public final long c(long j) {
        egi egiVar = (egi) this.b;
        return (egiVar.d == null && egiVar.c == null) ? j : egiVar.i(j);
    }

    public final boolean d() {
        egi egiVar = (egi) this.b;
        h4a h4aVar = (h4a) this.d;
        int i = this.a - 1;
        this.a = i;
        if (i == 0 && h4aVar.u != 0) {
            y3h y3hVar = egiVar.a;
            uq3 uq3Var = egiVar.b;
            y3hVar.b.a().r();
            q0h q0hVar = y3hVar.b;
            if (egiVar.d == null && egiVar.c == null) {
                this.c = q0hVar;
            }
            Object[] objArr = h4aVar.q;
            int i2 = h4aVar.u;
            for (int i3 = 0; i3 < i2; i3++) {
                ((gt5) objArr[i3]).j(q0hVar);
            }
            egiVar.o(q0hVar);
            y3hVar.b(uq3Var, false, l1h.q);
            y3hVar.f(true);
            y3hVar.e(y3hVar.b.w);
            h4aVar.i();
        }
        return this.a > 0;
    }

    public final boolean e(String str) {
        str.getClass();
        gu3 gu3Var = gu3.a;
        o37 o37VarE = gu3.E(str);
        if (o37VarE == null) {
            return false;
        }
        ea8 ea8Var = (ea8) this.b;
        ea8 ea8Var2 = (ea8) this.c;
        ea8Var.getClass();
        int i = ka8.v;
        return k2a.B(ea8Var, ea8Var2).contains(rn3.b0(o37VarE, gu3.J()).a());
    }

    public dx3(egi egiVar) {
        this.b = egiVar;
        this.d = new h4a(0, new gt5[16]);
    }

    public dx3(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = i;
        this.d = str;
        this.b = arrayList;
        this.c = arrayList2;
    }
}
