package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class c1i extends ojg implements gt5 {
    public final /* synthetic */ cze A;
    public final /* synthetic */ f1i B;
    public final /* synthetic */ String C;
    public final /* synthetic */ long D;
    public final /* synthetic */ long E;
    public final /* synthetic */ long F;
    public final /* synthetic */ AtomicInteger G;
    public final /* synthetic */ AtomicBoolean H;
    public Throwable w;
    public byte x;
    public final /* synthetic */ wci y;
    public final /* synthetic */ ol9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1i(wci wciVar, ol9 ol9Var, cze czeVar, f1i f1iVar, String str, long j, long j2, long j3, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = wciVar;
        this.z = ol9Var;
        this.A = czeVar;
        this.B = f1iVar;
        this.C = str;
        this.D = j;
        this.E = j2;
        this.F = j3;
        this.G = atomicInteger;
        this.H = atomicBoolean;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((c1i) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new c1i(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b;
        byte b2 = this.x;
        woi woiVar = woi.a;
        ol9 ol9Var = this.z;
        jc3 jc3Var = jc3.q;
        try {
            if (b2 == 0) {
                d26.N(obj);
                cze czeVar = this.A;
                wci wciVar = this.y;
                if (wciVar != null) {
                    wciVar.g(new Integer(ol9Var.b()), new Integer(ol9Var.c), czeVar != null ? czeVar.g : null);
                }
                f1i f1iVar = this.B;
                String str = this.C;
                long j = this.D;
                long j2 = this.E;
                String str2 = czeVar != null ? czeVar.D : null;
                long j3 = this.F;
                Set set = f1i.r;
                f1iVar.getClass();
                long j4 = ql2.E0(f1i.r, str2) ? j3 : j2;
                AtomicInteger atomicInteger = this.G;
                AtomicBoolean atomicBoolean = this.H;
                this.x = (byte) 1;
                Object objQ = bv3.q(this, new b1i(f1iVar, str, atomicBoolean, atomicInteger, j, j4, j2, null));
                if (objQ != jc3Var) {
                    objQ = woiVar;
                }
                if (objQ != jc3Var) {
                    b = 2;
                }
            }
            if (b2 != 1) {
                if (b2 == 2) {
                    d26.N(obj);
                    return woiVar;
                }
                if (b2 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Throwable th = this.w;
                d26.N(obj);
                throw th;
            }
            d26.N(obj);
            b = 2;
            this.x = b;
            return ol9Var.a(this) != jc3Var ? woiVar : jc3Var;
        } catch (Throwable th2) {
            this.w = th2;
            this.x = (byte) 3;
            if (ol9Var.a(this) != jc3Var) {
                throw th2;
            }
        }
    }
}
