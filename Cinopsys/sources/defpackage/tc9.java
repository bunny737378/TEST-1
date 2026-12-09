package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class tc9 extends ojg implements vt5 {
    public final /* synthetic */ i23 A;
    public /* synthetic */ Throwable w;
    public final /* synthetic */ LinkedHashMap x;
    public final /* synthetic */ int y;
    public final /* synthetic */ cd9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc9(LinkedHashMap linkedHashMap, int i, cd9 cd9Var, i23 i23Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.x = linkedHashMap;
        this.y = i;
        this.z = cd9Var;
        this.A = i23Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        cd9 cd9Var = this.z;
        i23 i23Var = this.A;
        tc9 tc9Var = new tc9(this.x, this.y, cd9Var, i23Var, (ja3) obj3);
        tc9Var.w = (Throwable) obj2;
        woi woiVar = woi.a;
        tc9Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str;
        Throwable th = this.w;
        d26.N(obj);
        boolean z = th instanceof bo6;
        int i = this.y;
        if (z && ((bo6) th).q.a == 404 && (str = (String) cg5.i(i, this.x)) != null) {
            gu3 gu3Var = gu3.a;
            this.A.g(str, new Long(gu3.A()));
        }
        leg.X0(this.z.n.a, null, cg5.k(i, "TMDB fetch failed for tmdbId=", ": ", th.getMessage()), false);
        return woi.a;
    }
}
