package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ngi implements d5g {
    public boolean A;
    public final f4b B;
    public j30 C;
    public final d4b D;
    public boolean E;
    public final x3g F;
    public final /* synthetic */ qgi G;
    public final zji q;
    public final f4b t;
    public final f4b u;
    public final f4b v;
    public f5e w;
    public cyg x;
    public final f4b y;
    public final b4b z;

    /* JADX WARN: Code duplicated, block: B:17:0x00a8  */
    public ngi(qgi qgiVar, Object obj, j30 j30Var, zji zjiVar) {
        this.G = qgiVar;
        this.q = zjiVar;
        f4b f4bVarB = tl8.B(obj);
        this.t = f4bVarB;
        Object objJ = null;
        f4b f4bVarB2 = tl8.B(ayc.e0(0.0f, 0.0f, null, 7));
        this.u = f4bVarB2;
        this.v = tl8.B(new cyg((id5) f4bVarB2.getValue(), zjiVar, obj, f4bVarB.getValue(), j30Var));
        this.y = tl8.B(Boolean.TRUE);
        this.z = new b4b(-1.0f);
        this.B = tl8.B(obj);
        this.C = j30Var;
        this.D = new d4b(b().c());
        Float fValueOf = Float.valueOf(0.4f);
        Float fValueOf2 = Float.valueOf(1.0f);
        if (e77.i(zjiVar, ick.j) || e77.i(zjiVar, ick.p) || e77.i(zjiVar, ick.o)) {
            fValueOf = fValueOf2;
        } else if (e77.i(zjiVar, ick.i)) {
            fValueOf = Float.valueOf(0.01f);
        } else if (e77.i(zjiVar, ick.q) || e77.i(zjiVar, ick.m) || e77.i(zjiVar, ick.n)) {
            fValueOf = fValueOf2;
        } else if (!e77.i(zjiVar, ick.k) && !e77.i(zjiVar, ick.l)) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            j30 j30Var2 = (j30) zjiVar.a.j(obj);
            int iB = j30Var2.b();
            for (int i = 0; i < iB; i++) {
                j30Var2.e(i, fFloatValue);
            }
            objJ = this.q.b.j(j30Var2);
        }
        this.F = ayc.e0(0.0f, 0.0f, objJ, 3);
    }

    public final cyg b() {
        return (cyg) this.v.getValue();
    }

    public final void d(long j) {
        if (this.z.h() == -1.0f) {
            this.E = true;
            if (e77.i(b().c, b().d)) {
                e(b().c);
            } else {
                e(b().g(j));
                this.C = b().e(j);
            }
        }
    }

    public final void e(Object obj) {
        this.B.setValue(obj);
    }

    public final void f(Object obj, boolean z) {
        cyg cygVar = this.x;
        Object obj2 = cygVar != null ? cygVar.c : null;
        f4b f4bVar = this.t;
        boolean zI = e77.i(obj2, f4bVar.getValue());
        d4b d4bVar = this.D;
        f4b f4bVar2 = this.v;
        id5 id5Var = this.F;
        if (zI) {
            f4bVar2.setValue(new cyg(id5Var, this.q, obj, obj, this.C.c()));
            this.A = true;
            d4bVar.i(b().c());
            return;
        }
        f4b f4bVar3 = this.u;
        if (!z || this.E || (((id5) f4bVar3.getValue()) instanceof x3g)) {
            id5Var = (id5) f4bVar3.getValue();
        }
        qgi qgiVar = this.G;
        f4bVar2.setValue(new cyg(qgiVar.e() <= 0 ? id5Var : new t4g(id5Var, qgiVar.e()), this.q, obj, f4bVar.getValue(), this.C));
        d4bVar.i(b().c());
        this.A = false;
        qgiVar.p(true);
        if (qgiVar.h()) {
            kzf kzfVar = qgiVar.i;
            kzfVar.getClass();
            w2 w2Var = tl8.q(kzfVar).c;
            int size = w2Var.size();
            for (int i = 0; i < size; i++) {
                ngi ngiVar = (ngi) w2Var.get(i);
                ngiVar.D.h();
                ngiVar.d(0L);
            }
            qgiVar.p(false);
        }
    }

    public final void g(Object obj, Object obj2, id5 id5Var) {
        this.t.setValue(obj2);
        this.u.setValue(id5Var);
        if (e77.i(b().d, obj) && e77.i(b().c, obj2)) {
            return;
        }
        f(obj, false);
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return this.B.getValue();
    }

    public final void h(Object obj, id5 id5Var, Object obj2, j30 j30Var) {
        Object value;
        if (this.A) {
            cyg cygVar = this.x;
            if (e77.i(obj, cygVar != null ? cygVar.c : null)) {
                return;
            }
        }
        f4b f4bVar = this.t;
        boolean zI = e77.i(f4bVar.getValue(), obj);
        b4b b4bVar = this.z;
        if (zI && b4bVar.h() == -1.0f && (obj2 == null || obj2.equals(b().d))) {
            return;
        }
        f4bVar.setValue(obj);
        this.u.setValue(id5Var);
        if (obj2 == null) {
            value = b4bVar.h() == -3.0f ? obj : this.B.getValue();
        } else {
            value = obj2;
        }
        if (obj2 != null) {
            e(value);
            if (j30Var != null) {
                this.C = j30Var;
            }
        }
        f4b f4bVar2 = this.y;
        f(value, !((Boolean) f4bVar2.getValue()).booleanValue() && obj2 == null);
        f4bVar2.setValue(Boolean.valueOf(b4bVar.h() == -3.0f));
        if (b4bVar.h() >= 0.0f) {
            e(b().g((long) (b4bVar.h() * b().c())));
        } else if (b4bVar.h() == -3.0f) {
            e(obj);
        }
        this.A = false;
        b4bVar.i(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.B.getValue() + ", target: " + this.t.getValue() + ", spec: " + ((id5) this.u.getValue());
    }
}
