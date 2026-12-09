package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f60 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f60(x87 x87Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.w = (byte) 2;
        this.x = x87Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        int i = 3;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                f60 f60Var = new f60(i, (ja3) obj3, (byte) 0);
                f60Var.x = (ip6) obj;
                f60Var.x(woiVar);
                return woiVar;
            case 1:
                f60 f60Var2 = new f60(i, (ja3) obj3, (byte) 1);
                f60Var2.x = (ip6) obj;
                f60Var2.x(woiVar);
                return null;
            default:
                new f60((x87) this.x, (ja3) obj3).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ip6 ip6Var = (ip6) this.x;
                d26.N(obj);
                if (e77.i(ip6Var.c.o("Accept"), bn1.N("*/*"))) {
                    ((Map) ip6Var.c.q).remove("Accept");
                }
                return woiVar;
            case 1:
                ip6 ip6Var2 = (ip6) this.x;
                d26.N(obj);
                if (ip6Var2.f.d(wk1.a) == null) {
                    return null;
                }
                w46.o();
                return null;
            default:
                d26.N(obj);
                ((x87) this.x).c.decrementAndGet();
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f60(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
