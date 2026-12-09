package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yz {
    public final zji a;
    public final Object b;
    public final String c;
    public final c30 d;
    public final f4b e;
    public final f4b f;
    public final s4a g;
    public final x3g h;
    public final j30 i;
    public final j30 j;
    public j30 k;
    public j30 l;

    public yz(Object obj, zji zjiVar, Object obj2, String str) {
        this.a = zjiVar;
        this.b = obj2;
        this.c = str;
        c30 c30Var = new c30(zjiVar, obj, null, 60);
        this.d = c30Var;
        this.e = tl8.B(Boolean.FALSE);
        this.f = tl8.B(obj);
        this.g = new s4a();
        this.h = new x3g(3, obj2);
        j30 j30Var = c30Var.u;
        boolean z = j30Var instanceof f30;
        j30 j30Var2 = z ? bf3.e : j30Var instanceof g30 ? bf3.f : j30Var instanceof h30 ? bf3.g : bf3.h;
        this.i = j30Var2;
        j30 j30Var3 = z ? bf3.a : j30Var instanceof g30 ? bf3.b : j30Var instanceof h30 ? bf3.c : bf3.d;
        this.j = j30Var3;
        this.k = j30Var2;
        this.l = j30Var3;
    }

    public static Object a(yz yzVar, Object obj, b30 b30Var, Object obj2, gt5 gt5Var, ja3 ja3Var, int i) {
        if ((i & 2) != 0) {
            b30Var = yzVar.h;
        }
        b30 b30Var2 = b30Var;
        if ((i & 4) != 0) {
            obj2 = yzVar.a.b.j(yzVar.d.u);
        }
        if ((i & 8) != 0) {
            gt5Var = null;
        }
        Object objD = yzVar.d();
        zji zjiVar = yzVar.a;
        return s4a.a(yzVar.g, new tz(yzVar, obj2, new cyg(b30Var2, zjiVar, objD, obj, (j30) zjiVar.a.j(obj2)), yzVar.d.v, gt5Var, null), ja3Var);
    }

    public final Object b(Object obj) {
        if (!e77.i(this.k, this.i) || !e77.i(this.l, this.j)) {
            zji zjiVar = this.a;
            j30 j30Var = (j30) zjiVar.a.j(obj);
            int iB = j30Var.b();
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                if (j30Var.a(i) < this.k.a(i) || j30Var.a(i) > this.l.a(i)) {
                    j30Var.e(i, zsk.t(j30Var.a(i), this.k.a(i), this.l.a(i)));
                    z = true;
                }
            }
            if (z) {
                return zjiVar.b.j(j30Var);
            }
        }
        return obj;
    }

    public final void c() {
        c30 c30Var = this.d;
        c30Var.u.d();
        c30Var.v = Long.MIN_VALUE;
        this.e.setValue(Boolean.FALSE);
    }

    public final Object d() {
        return this.d.t.getValue();
    }

    public final boolean e() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ja3 ja3Var, Object obj) {
        uz uzVar;
        if (ja3Var instanceof uz) {
            uzVar = (uz) ja3Var;
            int i = uzVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                uzVar.x = i - Integer.MIN_VALUE;
            } else {
                uzVar = new uz(this, ja3Var);
            }
        } else {
            uzVar = new uz(this, ja3Var);
        }
        Object obj2 = uzVar.v;
        int i2 = uzVar.x;
        if (i2 == 0) {
            d26.N(obj2);
            vz vzVar = new vz(this, obj, null);
            uzVar.x = 1;
            Object objA = s4a.a(this.g, vzVar, uzVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj2);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        wz wzVar;
        if (la3Var instanceof wz) {
            wzVar = (wz) la3Var;
            int i = wzVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wzVar.x = i - Integer.MIN_VALUE;
            } else {
                wzVar = new wz(this, la3Var);
            }
        } else {
            wzVar = new wz(this, la3Var);
        }
        Object obj = wzVar.v;
        int i2 = wzVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            xz xzVar = new xz(this, ja3Var, (byte) 0);
            wzVar.x = 1;
            Object objA = s4a.a(this.g, xzVar, wzVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    public final void h(rma rmaVar, rma rmaVar2) {
        j30 j30Var;
        j30 j30Var2;
        zji zjiVar = this.a;
        if (rmaVar == null || (j30Var = (j30) zjiVar.a.j(rmaVar)) == null) {
            j30Var = this.i;
        }
        if (rmaVar2 == null || (j30Var2 = (j30) zjiVar.a.j(rmaVar2)) == null) {
            j30Var2 = this.j;
        }
        int iB = j30Var.b();
        for (int i = 0; i < iB; i++) {
            if (j30Var.a(i) > j30Var2.a(i)) {
                ipb.b("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + j30Var + " is greater than upper bound " + j30Var2 + " on index " + i);
            }
        }
        this.k = j30Var;
        this.l = j30Var2;
        if (e()) {
            return;
        }
        Object objB = b(d());
        if (e77.i(objB, d())) {
            return;
        }
        this.d.t.setValue(objB);
    }

    public /* synthetic */ yz(Object obj, zji zjiVar, Object obj2, int i) {
        this(obj, zjiVar, (i & 4) != 0 ? null : obj2, "Animatable");
    }
}
