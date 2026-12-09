package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cw0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ wv0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw0(wv0 wv0Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = wv0Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((cw0) v((ja3) obj2, (wv0) obj)).x(woiVar);
            case 1:
                ((cw0) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((cw0) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            default:
                ((cw0) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                cw0 cw0Var = new cw0(this.y, ja3Var, (byte) 0);
                cw0Var.x = obj;
                return cw0Var;
            case 1:
                cw0 cw0Var2 = new cw0(this.y, ja3Var, (byte) 1);
                cw0Var2.x = obj;
                return cw0Var2;
            case 2:
                cw0 cw0Var3 = new cw0(this.y, ja3Var, (byte) 2);
                cw0Var3.x = obj;
                return cw0Var3;
            default:
                cw0 cw0Var4 = new cw0(this.y, ja3Var, (byte) 3);
                cw0Var4.x = obj;
                return cw0Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Set set = tp4.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                wv0 wv0Var2 = (wv0) obj2;
                d26.N(obj);
                return Boolean.valueOf(wv0Var2 == wv0Var);
            case 1:
                t3a t3aVar = (t3a) obj2;
                d26.N(obj);
                qpb qpbVar = zsg.B;
                Set set2 = (Set) t3aVar.c(qpbVar);
                if (set2 != null) {
                    set = set2;
                }
                t3aVar.f(qpbVar, cce.k0(set, wv0Var.name()));
                qpb qpbVar2 = zsg.A;
                if (e77.i(t3aVar.c(qpbVar2), wv0Var.name())) {
                    t3aVar.d(qpbVar2);
                }
                return woiVar;
            case 2:
                d26.N(obj);
                ((t3a) obj2).e(zsg.t, wv0Var.name());
                return woiVar;
            default:
                t3a t3aVar2 = (t3a) obj2;
                d26.N(obj);
                qpb qpbVar3 = zsg.B;
                Set set3 = (Set) t3aVar2.c(qpbVar3);
                if (set3 != null) {
                    set = set3;
                }
                t3aVar2.f(qpbVar3, cce.o0(set, wv0Var.name()));
                return woiVar;
        }
    }
}
