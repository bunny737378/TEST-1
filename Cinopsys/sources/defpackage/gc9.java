package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gc9 extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ cd9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc9(cd9 cd9Var, long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = cd9Var;
        this.A = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((gc9) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                gc9 gc9Var = new gc9(this.z, this.A, ja3Var, (byte) 0);
                gc9Var.y = obj;
                return gc9Var;
            case 1:
                gc9 gc9Var2 = new gc9(this.z, this.A, ja3Var, (byte) 1);
                gc9Var2.y = obj;
                return gc9Var2;
            case 2:
                gc9 gc9Var3 = new gc9(this.z, this.A, ja3Var, (byte) 2);
                gc9Var3.y = obj;
                return gc9Var3;
            default:
                gc9 gc9Var4 = new gc9(this.z, this.A, ja3Var, (byte) 3);
                gc9Var4.y = obj;
                return gc9Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        cd9 cd9Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                List list = (List) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qb9 qb9Var = cd9Var.b;
                wh9 wh9Var = wh9.t;
                this.y = null;
                this.x = true;
                Object objC = qb9Var.c(list, wh9Var, this.A, this);
                return objC == jc3Var ? jc3Var : objC;
            case 1:
                List list2 = (List) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qb9 qb9Var2 = cd9Var.b;
                wh9 wh9Var2 = wh9.u;
                this.y = null;
                this.x = true;
                Object objC2 = qb9Var2.c(list2, wh9Var2, this.A, this);
                return objC2 == jc3Var ? jc3Var : objC2;
            case 2:
                List list3 = (List) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qb9 qb9Var3 = cd9Var.b;
                wh9 wh9Var3 = wh9.t;
                this.y = null;
                this.x = true;
                Object objC3 = qb9Var3.c(list3, wh9Var3, this.A, this);
                return objC3 == jc3Var ? jc3Var : objC3;
            default:
                List list4 = (List) this.y;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qb9 qb9Var4 = cd9Var.b;
                wh9 wh9Var4 = wh9.u;
                this.y = null;
                this.x = true;
                Object objC4 = qb9Var4.c(list4, wh9Var4, this.A, this);
                return objC4 == jc3Var ? jc3Var : objC4;
        }
    }
}
