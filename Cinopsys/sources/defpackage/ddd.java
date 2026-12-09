package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ddd extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ hdd y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ddd(hdd hddVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = hddVar;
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
            case 2:
                break;
        }
        return ((ddd) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        hdd hddVar = this.y;
        switch (b) {
            case 0:
                return new ddd(hddVar, ja3Var, (byte) 0);
            case 1:
                return new ddd(hddVar, ja3Var, (byte) 1);
            case 2:
                return new ddd(hddVar, ja3Var, (byte) 2);
            default:
                return new ddd(hddVar, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        hdd hddVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                odd oddVar = hddVar.a;
                ArrayList arrayListF1 = ql2.f1(hdd.l, wg1.a);
                this.x = true;
                Serializable serializableB = oddVar.b(arrayListF1, this);
                return serializableB == jc3Var ? jc3Var : serializableB;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    odd oddVar2 = hddVar.a;
                    this.x = true;
                    return oddVar2.e(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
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
                odd oddVar3 = hddVar.a;
                this.x = true;
                Object objA = oddVar3.a(this);
                return objA == jc3Var ? jc3Var : objA;
            default:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    odd oddVar4 = hddVar.a;
                    this.x = true;
                    return oddVar4.d(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
