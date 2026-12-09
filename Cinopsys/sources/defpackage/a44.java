package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a44 extends ojg implements ut5 {
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public final /* synthetic */ do7 y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a44(do7 do7Var, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = do7Var;
        this.z = e4aVar;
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
        }
        return ((a44) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        e4a e4aVar = this.z;
        do7 do7Var = this.y;
        switch (b) {
            case 0:
                return new a44(e4aVar, do7Var, ja3Var);
            default:
                return new a44(do7Var, e4aVar, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        do7 do7Var = this.y;
        jc3 jc3Var = jc3.q;
        e4a e4aVar = this.z;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW = e77.W(new kt2(e4aVar, (byte) 19));
                m7 m7Var = new m7(do7Var, (byte) 7);
                this.x = true;
                Object objA = ba0VarW.a(new b83((Serializable) new m1d(), (sg5) m7Var, (byte) 2), this);
                if (objA != jc3Var) {
                    objA = woiVar;
                }
                return objA == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list = zti.a;
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    e4aVar.setValue(Boolean.FALSE);
                    return woiVar;
                }
                this.x = true;
                pq6 pq6Var = do7.w;
                return do7Var.f(0, 0, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a44(e4a e4aVar, do7 do7Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = e4aVar;
        this.y = do7Var;
    }
}
