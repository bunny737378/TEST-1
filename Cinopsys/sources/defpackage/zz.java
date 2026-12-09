package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zz implements d5g {
    public gt5 q;
    public final hc3 t;
    public yz u;
    public p4g v;
    public final f4b w;

    public zz(Object obj, zji zjiVar, b30 b30Var, Object obj2, String str, gt5 gt5Var, hc3 hc3Var) {
        this.q = gt5Var;
        this.t = hc3Var;
        this.u = new yz(obj, zjiVar, obj2, str);
        if (obj2 != null && (b30Var instanceof x3g)) {
            e77.i(((x3g) b30Var).c, obj2);
        }
        this.w = tl8.B(null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    public final void b(Object obj, zji zjiVar, b30 b30Var, Object obj2, String str, gt5 gt5Var) {
        boolean z;
        b30 x3gVar;
        yz yzVar = this.u;
        if (yzVar.a == zjiVar && e77.i(yzVar.c, str)) {
            z = false;
        } else {
            this.u = new yz(this.u.d(), zjiVar, obj2, str);
            z = true;
        }
        if (!obj.equals(this.u.f.getValue())) {
            z = true;
        }
        if (obj2 == null || !(b30Var instanceof x3g)) {
            x3gVar = b30Var;
        } else {
            x3g x3gVar2 = (x3g) b30Var;
            if (e77.i(x3gVar2.c, obj2)) {
                x3gVar = b30Var;
            } else {
                x3gVar = new x3g(x3gVar2.a, x3gVar2.b, obj2);
            }
        }
        this.q = gt5Var;
        if (z) {
            p4g p4gVar = this.v;
            ja3 ja3Var = null;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            if (e77.i(this.u.f.getValue(), obj)) {
                return;
            }
            this.v = i53.A(this.t, null, lc3.v, new c0((Object) this, obj, (Object) x3gVar, ja3Var, (byte) 5), 1);
        }
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        Object value;
        d5g d5gVar = (d5g) this.w.getValue();
        return (d5gVar == null || (value = d5gVar.getValue()) == null) ? this.u.d() : value;
    }
}
