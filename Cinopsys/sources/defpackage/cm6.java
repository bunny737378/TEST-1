package defpackage;

import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cm6 implements l1g {
    public final br6 q;
    public final dq5 t;
    public boolean u;
    public final /* synthetic */ hm6 v;

    public cm6(hm6 hm6Var, br6 br6Var) {
        br6Var.getClass();
        this.v = hm6Var;
        this.q = br6Var;
        this.t = new dq5(((qyc) hm6Var.c.u).q.d());
    }

    @Override // defpackage.l1g
    public long F(dp1 dp1Var, long j) throws IOException {
        hm6 hm6Var = this.v;
        dp1Var.getClass();
        try {
            return ((qyc) hm6Var.c.u).F(dp1Var, j);
        } catch (IOException e) {
            hm6Var.b.e();
            c(hm6.f);
            throw e;
        }
    }

    public final void c(pa6 pa6Var) {
        hna hnaVar;
        akd akdVar;
        pa6Var.getClass();
        hm6 hm6Var = this.v;
        byte b = hm6Var.d;
        if (b != 6) {
            if (b != 5) {
                throw new IllegalStateException("state: " + ((int) hm6Var.d));
            }
            dq5 dq5Var = this.t;
            kbh kbhVar = dq5Var.e;
            dq5Var.e = kbh.d;
            kbhVar.a();
            kbhVar.b();
            hm6Var.d = (byte) 6;
            if (pa6Var.size() <= 0 || (hnaVar = hm6Var.a) == null || (akdVar = hnaVar.j) == null) {
                return;
            }
            int i = eo6.a;
            br6 br6Var = this.q;
            br6Var.getClass();
            if (akdVar != akd.B) {
                Pattern pattern = oa3.k;
                hz1.p0(br6Var, pa6Var).isEmpty();
            }
        }
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.t;
    }
}
