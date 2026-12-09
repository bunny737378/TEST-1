package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vu6 extends pzi {
    public final yt6 b;
    public final iih c;
    public final bl3 d;
    public final int e;
    public final wh9 f;
    public final dw6 g;
    public final int h;
    public final n5g i;
    public final oyc j;
    public final boolean k;
    public final n5g l;
    public final oyc m;
    public final n5g n;
    public final oyc o;
    public final roe p;
    public final myc q;

    public vu6(yt6 yt6Var, iih iihVar, bl3 bl3Var) {
        this.b = yt6Var;
        this.c = iihVar;
        this.d = bl3Var;
        this.e = yt6Var.a;
        this.f = yt6Var.b;
        this.g = yt6Var.c;
        this.h = yt6Var.d;
        String str = yt6Var.f;
        ja3 ja3Var = null;
        List listN = str != null ? bn1.N(new k3b(str, Float.valueOf(1.0f))) : null;
        n5g n5gVarA = o5g.a(listN == null ? mp4.q : listN);
        this.i = n5gVarA;
        this.j = rn3.s(n5gVarA);
        boolean z = str != null;
        this.k = z;
        n5g n5gVarA2 = o5g.a(Boolean.valueOf(!z));
        this.l = n5gVarA2;
        this.m = rn3.s(n5gVarA2);
        n5g n5gVarA3 = o5g.a(Boolean.FALSE);
        this.n = n5gVarA3;
        this.o = rn3.s(n5gVarA3);
        roe roeVarA = soe.a(1, 4, null);
        this.p = roeVarA;
        this.q = new myc(roeVarA);
        if (z) {
            return;
        }
        i53.A(e9e.r(this), null, null, new l26(this, ja3Var, (byte) 3), 3);
    }

    public final void e(String str) {
        if (((Boolean) this.n.getValue()).booleanValue()) {
            return;
        }
        i53.A(e9e.r(this), null, null, new cr((byte) 14, null, this, str), 3);
    }
}
