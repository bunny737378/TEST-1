package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class fgf extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ lff B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kgf y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fgf(kgf kgfVar, String str, String str2, lff lffVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = kgfVar;
        this.z = str;
        this.A = str2;
        this.B = lffVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((fgf) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new fgf(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new fgf(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        long j;
        byte b = this.w;
        woi woiVar = woi.a;
        lff lffVar = this.B;
        String str = this.A;
        String str2 = this.z;
        kgf kgfVar = this.y;
        jc3 jc3Var = jc3.q;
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
                mv9 mv9Var = kgfVar.e;
                if (str == null || xcg.X0(str)) {
                    j = lffVar.a;
                } else {
                    gu3 gu3Var = gu3.a;
                    if (str.compareTo(gu3.O().toString()) <= 0) {
                        j = lffVar.b;
                    } else {
                        j = lffVar.a;
                    }
                }
                long j2 = j;
                Set set = rl9.c;
                long jA = rl9.a(gu3.A(), j2, kgf.r);
                this.x = true;
                return mv9Var.F(str2, jA, this) == jc3Var ? jc3Var : woiVar;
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
                ate ateVar = kgfVar.d;
                long j3 = ql2.E0(kgf.s, str) ? lffVar.b : lffVar.a;
                Set set2 = rl9.c;
                long jA2 = rl9.a(gu3.A(), j3, kgf.r);
                this.x = true;
                return ateVar.Q(jA2, this, str2) == jc3Var ? jc3Var : woiVar;
        }
    }
}
