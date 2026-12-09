package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class g1h extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ s3h y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g1h(s3h s3hVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = s3hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((g1h) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        s3h s3hVar = this.y;
        switch (b) {
            case 0:
                return new g1h(s3hVar, ja3Var, (byte) 0);
            case 1:
                return new g1h(s3hVar, ja3Var, (byte) 1);
            default:
                return new g1h(s3hVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        s3h s3hVar = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    if (s3hVar.A(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    s3hVar.getClass();
                    ba0 ba0VarW = e77.W(new we1(s3hVar, (byte) 5));
                    l3h l3hVar = l3h.z;
                    qz4 qz4Var = leg.f;
                    bki.h(2, l3hVar);
                    Object objA = leg.b0(ba0VarW, qz4Var, l3hVar).a(new b83((Serializable) new m1d(), (sg5) new m3h(s3hVar, (byte) 0), (byte) 2), this);
                    if (objA != jc3Var) {
                        objA = woiVar;
                    }
                    if (objA != jc3Var) {
                        objA = woiVar;
                    }
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    s3hVar.getClass();
                    Object objA2 = leg.b0(e77.W(new we1(s3hVar, (byte) 4)), new f9g((byte) 29), leg.g).a(new m3h(s3hVar, (byte) 1), this);
                    if (objA2 != jc3Var) {
                        objA2 = woiVar;
                    }
                    if (objA2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
