package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class q4e extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4e(x8f x8fVar, int i, int i2, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.y = x8fVar;
        this.A = i;
        this.B = i2;
        this.z = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((q4e) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.y;
        switch (b) {
            case 0:
                return new q4e((d5e) obj, this.z, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                return new q4e((d5e) obj, this.z, this.A, this.B, ja3Var, (byte) 1);
            default:
                return new q4e((x8f) obj, this.A, this.B, this.z, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    w1j w1jVar = ((d5e) obj2).h;
                    this.x = true;
                    obj = leg.M0(this, new du4(this.z, this.A, this.B, (ja3) null, (byte) 23), w1jVar.a, true, false);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return Boolean.valueOf(!((Collection) obj).isEmpty());
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    w1j w1jVar2 = ((d5e) obj2).h;
                    this.x = true;
                    obj = leg.M0(this, new i7(this.z, this.A, this.B, "unknown", (ja3) null, (byte) 12), w1jVar2.a, true, false);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return Boolean.valueOf(!((Collection) obj).isEmpty());
            default:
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
                s5f s5fVar = ((x8f) obj2).a;
                String strD1 = xcg.d1(2, String.valueOf(this.B));
                this.x = true;
                Object objB = s5fVar.b(this.A, this, strD1, this.z);
                return objB == jc3Var ? jc3Var : objB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q4e(d5e d5eVar, String str, int i, int i2, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = d5eVar;
        this.z = str;
        this.A = i;
        this.B = i2;
    }
}
