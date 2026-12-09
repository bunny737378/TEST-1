package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class p2j extends ojg implements gt5 {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ v2j y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p2j(v2j v2jVar, String str, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = v2jVar;
        this.z = str;
        this.A = arrayList;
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
        return ((p2j) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new p2j(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new p2j(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.A;
        String str = this.z;
        jc3 jc3Var = jc3.q;
        v2j v2jVar = this.y;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    w1j w1jVar = v2jVar.c;
                    this.x = (byte) 1;
                    if (w1jVar.d(str, this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w1j w1jVar2 = v2jVar.c;
                this.x = (byte) 2;
                Object objZ = w1jVar2.z(arrayList, this);
                if (objZ != jc3Var) {
                    return objZ;
                }
                return jc3Var;
            default:
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    w1j w1jVar3 = v2jVar.c;
                    this.x = (byte) 1;
                    if (w1jVar3.e(str, this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w1j w1jVar4 = v2jVar.c;
                this.x = (byte) 2;
                Object objZ2 = w1jVar4.z(arrayList, this);
                if (objZ2 != jc3Var) {
                    return objZ2;
                }
                return jc3Var;
        }
    }
}
