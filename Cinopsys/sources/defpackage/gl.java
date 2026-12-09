package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class gl extends pzi {
    public final zj b;
    public final l0f c;
    public final zsg d;
    public final u7k e;
    public final mi4 f;
    public final qz g;
    public final n5g h;
    public final oyc i;
    public final oyc j;

    public gl(wv0 wv0Var, zj zjVar, l0f l0fVar, zsg zsgVar, u7k u7kVar, mi4 mi4Var, ock ockVar, qz qzVar) {
        this.b = zjVar;
        this.c = l0fVar;
        this.d = zsgVar;
        this.e = u7kVar;
        this.f = mi4Var;
        this.g = qzVar;
        n5g n5gVarA = o5g.a(new zk());
        this.h = n5gVarA;
        this.i = rn3.s(n5gVarA);
        this.j = ((c46) mi4Var).j;
        ja3 ja3Var = null;
        ual.Q(new kh5(zjVar.b, new bl((byte) 5, this, ja3Var), (byte) 2), e9e.r(this));
        ual.Q(new kh5(u7kVar.b(), new cl(this, null), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar.c, new bl((byte) 6, this, ja3Var), (byte) 2), e9e.r(this));
        ual.Q(new kh5(l0fVar.d, new bl((byte) 7, this, ja3Var), (byte) 2), e9e.r(this));
        ual.Q(new kh5(zsgVar.b, new bl((byte) 8, this, ja3Var), (byte) 2), e9e.r(this));
        byte b = 0;
        ual.Q(new kh5(di5.b(new ba0(wv0Var, (byte) 7), new fl(b, this, ja3Var)), new bl((byte) 9, this, ja3Var), (byte) 2), e9e.r(this));
        byte b2 = 1;
        ual.Q(new kh5(di5.b(new ba0(wv0Var, (byte) 7), new fl(b2, this, ja3Var)), new bl((byte) 10, this, ja3Var), (byte) 2), e9e.r(this));
        ual.Q(new kh5(zjVar.c, new bl(b, this, ja3Var), (byte) 2), e9e.r(this));
        ual.Q(new kh5(zjVar.d, new bl(b2, this, ja3Var), (byte) 2), e9e.r(this));
        ual.Q(new kh5(zjVar.e, new bl((byte) 2, this, ja3Var), (byte) 2), e9e.r(this));
        ual.Q(new kh5(zjVar.f, new bl((byte) 3, this, ja3Var), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new ba0(wv0Var, (byte) 7), new p6(this, null, (byte) 2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(ockVar.a(), new bl((byte) 4, this, ja3Var), (byte) 2), e9e.r(this));
    }

    public final void e(qk qkVar) {
        Object value;
        Object value2;
        Object value3;
        byte b = 2;
        byte b2 = 3;
        ja3 ja3Var = null;
        if (qkVar instanceof ik) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, b), 3);
            return;
        }
        if (qkVar instanceof pk) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, b2), 3);
            return;
        }
        if (qkVar instanceof gk) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, (byte) 4), 3);
            return;
        }
        if (qkVar instanceof mk) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, (byte) 5), 3);
            return;
        }
        if (qkVar instanceof kk) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, (byte) 6), 3);
            return;
        }
        if (qkVar instanceof ok) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, (byte) 7), 3);
            return;
        }
        boolean z = qkVar instanceof nk;
        n5g n5gVar = this.h;
        if (z) {
            if (((zk) n5gVar.getValue()).b()) {
                return;
            }
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, (byte) 8), 3);
            return;
        }
        if (qkVar instanceof lk) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, (byte) 9), 3);
            return;
        }
        if (qkVar instanceof jk) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, (byte) 10), 3);
            return;
        }
        byte b3 = 0;
        if (qkVar instanceof hk) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, b3), 3);
            return;
        }
        byte b4 = 1;
        if (qkVar instanceof fk) {
            i53.A(e9e.r(this), null, null, new el(this, qkVar, ja3Var, b4), 3);
            return;
        }
        boolean z2 = qkVar instanceof dk;
        mi4 mi4Var = this.f;
        if (z2) {
            Uri uriA = ((dk) qkVar).a();
            al alVar = new al(this, (byte) 0);
            c46 c46Var = (c46) mi4Var;
            c46Var.getClass();
            da3 da3Var = c46Var.c;
            ay3 ay3Var = xc4.a;
            i53.A(da3Var, gx3.u, null, new kd((Object) c46Var, (Object) uriA, (Object) alVar, ja3Var, (byte) 19), 2);
            return;
        }
        if (qkVar.equals(ek.a)) {
            c46 c46Var2 = (c46) mi4Var;
            if (c46Var2.n() || c46Var2.d.i.b()) {
                return;
            }
            da3 da3Var2 = c46Var2.c;
            ay3 ay3Var2 = xc4.a;
            i53.A(da3Var2, gx3.u, null, new x36(c46Var2, ja3Var, b4), 2);
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, zk.a((zk) value3, false, 0, false, false, false, false, false, false, false, false, false, null, false, null, null, true, 32767)));
            return;
        }
        if (qkVar.equals(bk.a)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, zk.a((zk) value2, false, 0, false, false, false, false, false, false, false, false, false, null, false, null, null, false, 49151)));
        } else if (!qkVar.equals(ck.a)) {
            qp3.c();
        } else {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, zk.a((zk) value, false, 0, false, false, false, false, false, false, false, false, false, null, false, null, null, false, 32767)));
        }
    }
}
