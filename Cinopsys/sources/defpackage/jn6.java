package defpackage;

import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class jn6 implements hc3, Closeable {
    public static final /* synthetic */ long C = gf0.a.objectFieldOffset(jn6.class.getDeclaredField("closed"));
    public final ehd A;
    public final nn6 B;
    private volatile /* synthetic */ int closed = 0;
    public final lna q;
    public final w97 t;
    public final yb3 u;
    public final ap6 v;
    public final ap6 w;
    public final ap6 x;
    public final ap6 y;
    public final j23 z;

    public jn6(lna lnaVar, nn6 nn6Var) {
        this.q = lnaVar;
        byte b = 0;
        yb3 yb3Var = lnaVar.z;
        akd akdVar = akd.H;
        w97 w97Var = new w97((u97) yb3Var.R(akdVar));
        this.t = w97Var;
        this.u = lnaVar.z.O(w97Var);
        this.v = new ap6(new p26[]{ap6.i, ap6.j, ap6.k, ap6.l, ap6.m}, (byte) 1);
        byte b2 = 2;
        this.w = new ap6(new p26[]{ap6.n, ap6.o, ap6.p, ap6.q, ap6.r}, b2);
        p26 p26Var = ap6.s;
        p26 p26Var2 = ap6.t;
        p26 p26Var3 = ap6.u;
        p26 p26Var4 = ap6.v;
        p26 p26Var5 = ap6.w;
        ap6 ap6Var = new ap6(new p26[]{p26Var, p26Var2, p26Var3, p26Var4, p26Var5}, (byte) 3);
        this.x = ap6Var;
        this.y = new ap6(new p26[]{ap6.f, ap6.g, ap6.h}, b);
        this.z = new j23();
        this.A = new ehd((byte) 9);
        nn6 nn6Var2 = new nn6();
        this.B = nn6Var2;
        ja3 ja3Var = null;
        ap6Var.f(p26Var4, new qn6(b, ja3Var, this, lnaVar));
        ap6Var.f(p26Var5, new jl(this, ja3Var, b2));
        byte b3 = 29;
        nn6Var2.a(mp6.b, new qz4(b3));
        nn6Var2.a(wk1.c, new qz4(b3));
        nn6Var2.a(se4.d, new qz4(b3));
        byte b4 = 28;
        nn6Var2.c.put("DefaultTransformers", new qz4(b4));
        nn6Var2.a(lq6.b, new qz4(b3));
        ai2 ai2Var = gn6.b;
        nn6Var2.a(ai2Var, new qz4(b3));
        if (nn6Var.e) {
            nn6Var2.a(ep6.b(), new qz4(b3));
        }
        nn6Var2.e = nn6Var.e;
        nn6Var2.a.putAll(nn6Var.a);
        nn6Var2.b.putAll(nn6Var.b);
        nn6Var2.c.putAll(nn6Var.c);
        nn6Var2.a(yo6.b, new qz4(b3));
        al0 al0Var = yx3.a;
        nn6Var2.a(ai2Var, new xd2(nn6Var2));
        Iterator it = nn6Var2.a.values().iterator();
        while (it.hasNext()) {
            ((gt5) it.next()).j(this);
        }
        Iterator it2 = nn6Var2.c.values().iterator();
        while (it2.hasNext()) {
            ((gt5) it2.next()).j(this);
        }
        this.w.f(ap6.n, new sy3(this, ja3Var, b2));
        sn6.u.incrementAndGet(lnaVar);
        wb3 wb3VarR = this.u.R(akdVar);
        wb3VarR.getClass();
        ((u97) wb3VarR).W(new d2(lnaVar, b4));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ip6 ip6Var, la3 la3Var) {
        hn6 hn6Var;
        if (la3Var instanceof hn6) {
            hn6Var = (hn6) la3Var;
            int i = hn6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hn6Var.x = i - Integer.MIN_VALUE;
            } else {
                hn6Var = new hn6(this, la3Var);
            }
        } else {
            hn6Var = new hn6(this, la3Var);
        }
        Object objA = hn6Var.v;
        int i2 = hn6Var.x;
        if (i2 == 0) {
            d26.N(objA);
            this.A.C(leg.a);
            Object obj = ip6Var.d;
            hn6Var.x = 1;
            objA = this.v.a(ip6Var, obj, hn6Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA);
        }
        objA.getClass();
        return (ln6) objA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Exception {
        if (gf0.a.compareAndSwapInt(this, C, 0, 1)) {
            j23 j23Var = (j23) this.z.b(xn6.a);
            for (al0 al0Var : ql2.y1(j23Var.c().keySet())) {
                al0Var.getClass();
                Object objB = j23Var.b(al0Var);
                if (objB instanceof AutoCloseable) {
                    bjb.y((AutoCloseable) objB);
                }
            }
            this.t.s0();
        }
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.u;
    }

    public final String toString() {
        return "HttpClient[" + this.q + ']';
    }
}
