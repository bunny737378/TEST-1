package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q4a extends ojg implements ut5 {
    public r4a A;
    public byte B;
    public /* synthetic */ Object C;
    public final /* synthetic */ k4a D;
    public final /* synthetic */ r4a E;
    public final /* synthetic */ ut5 F;
    public final /* synthetic */ Object G;
    public o4a w;
    public v4a x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4a(k4a k4aVar, r4a r4aVar, ut5 ut5Var, Object obj, ja3 ja3Var) {
        super(2, ja3Var);
        this.D = k4aVar;
        this.E = r4aVar;
        this.F = ut5Var;
        this.G = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((q4a) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        q4a q4aVar = new q4a(this.D, this.E, this.F, this.G, ja3Var);
        q4aVar.C = obj;
        return q4aVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [byte, t4a] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        o4a o4aVar;
        r4a r4aVar;
        ut5 ut5Var;
        v4a v4aVar;
        Object obj2;
        Throwable th;
        o4a o4aVar2;
        v4a v4aVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        hc3 hc3Var = (hc3) this.C;
        ?? r1 = this.B;
        jc3 jc3Var = jc3.q;
        try {
            try {
                if (r1 == 0) {
                    d26.N(obj);
                    wb3 wb3VarR = hc3Var.i().R(akd.H);
                    wb3VarR.getClass();
                    o4aVar = new o4a(this.D, (u97) wb3VarR);
                    r4aVar = this.E;
                    r4aVar.b(o4aVar);
                    v4a v4aVar3 = r4aVar.b;
                    this.C = null;
                    this.w = o4aVar;
                    this.x = v4aVar3;
                    ut5 ut5Var2 = this.F;
                    this.y = ut5Var2;
                    Object obj3 = this.G;
                    this.z = obj3;
                    this.A = r4aVar;
                    this.B = (byte) 1;
                    if (v4aVar3.c(this) != jc3Var) {
                        ut5Var = ut5Var2;
                        v4aVar = v4aVar3;
                        obj2 = obj3;
                    }
                    return jc3Var;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r4aVar = (r4a) this.y;
                    v4aVar2 = this.x;
                    o4aVar2 = this.w;
                    try {
                        d26.N(obj);
                        atomicReference2 = r4aVar.a;
                        while (!atomicReference2.compareAndSet(o4aVar2, null) && atomicReference2.get() == o4aVar2) {
                        }
                        v4aVar2.g(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = r4aVar.a;
                        while (!atomicReference.compareAndSet(o4aVar2, null)) {
                        }
                        throw th;
                    }
                }
                r4aVar = this.A;
                obj2 = this.z;
                ut5Var = (ut5) this.y;
                v4aVar = this.x;
                o4a o4aVar3 = this.w;
                d26.N(obj);
                o4aVar = o4aVar3;
                this.C = null;
                this.w = o4aVar;
                this.x = v4aVar;
                this.y = r4aVar;
                this.z = null;
                this.A = null;
                this.B = (byte) 2;
                Object objP = ut5Var.p(obj2, this);
                if (objP != jc3Var) {
                    o4a o4aVar4 = o4aVar;
                    obj = objP;
                    o4aVar2 = o4aVar4;
                    v4aVar2 = v4aVar;
                    atomicReference2 = r4aVar.a;
                    while (!atomicReference2.compareAndSet(o4aVar2, null)) {
                    }
                    v4aVar2.g(null);
                    return obj;
                }
                return jc3Var;
            } catch (Throwable th3) {
                o4a o4aVar5 = o4aVar;
                th = th3;
                o4aVar2 = o4aVar5;
                atomicReference = r4aVar.a;
                while (!atomicReference.compareAndSet(o4aVar2, null) && atomicReference.get() == o4aVar2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            r1.g(null);
            throw th4;
        }
    }
}
