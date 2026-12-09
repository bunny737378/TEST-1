package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class eti extends ojg implements wt5 {
    public /* synthetic */ ip6 w;
    public final /* synthetic */ String x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eti(String str, ja3 ja3Var) {
        super(4, ja3Var);
        this.x = str;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        eti etiVar = new eti(this.x, (ja3) obj4);
        etiVar.w = (ip6) obj2;
        woi woiVar = woi.a;
        etiVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ip6 ip6Var = this.w;
        d26.N(obj);
        if (!((Map) ip6Var.c.q).containsKey("User-Agent")) {
            ff8 ff8Var = fti.a;
            if (v7h.d0(ff8Var)) {
                ff8Var.i("Adding User-Agent header: agent for " + ip6Var.a);
            }
            String str = this.x;
            if (str != null) {
                ip6Var.c.i("User-Agent", str.toString());
            }
        }
        return woi.a;
    }
}
