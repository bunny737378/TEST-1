package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a6i extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ f7i y;
    public final /* synthetic */ ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a6i(f7i f7iVar, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = f7iVar;
        this.z = arrayList;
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
        return ((a6i) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        ArrayList arrayList = this.z;
        f7i f7iVar = this.y;
        switch (b) {
            case 0:
                return new a6i(f7iVar, arrayList, ja3Var, (byte) 0);
            default:
                return new a6i(f7iVar, arrayList, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        f7i f7iVar = this.y;
        woi woiVar = woi.a;
        ArrayList arrayList = this.z;
        switch (b) {
            case 0:
                jq2 jq2Var = f7iVar.g;
                byte b2 = this.x;
                if (b2 != 0) {
                    if (b2 == 1) {
                        d26.N(obj);
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                this.x = (byte) 1;
                Object objM0 = leg.M0(this, new xc(2, null, (byte) 13), jq2Var.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
                if (!arrayList.isEmpty()) {
                    this.x = (byte) 2;
                    Object objM1 = leg.M0(this, new c0((byte) 25, null, jq2Var, arrayList), jq2Var.a, false, true);
                    if (objM1 != jc3Var) {
                        objM1 = woiVar;
                    }
                    if (objM1 == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            default:
                pti ptiVar = f7iVar.h;
                byte b3 = this.x;
                if (b3 != 0) {
                    if (b3 == 1) {
                        d26.N(obj);
                    } else {
                        if (b3 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                this.x = (byte) 1;
                Object objM2 = leg.M0(this, new mqi(2, null, (byte) 3), ptiVar.a, false, true);
                if (objM2 != jc3Var) {
                    objM2 = woiVar;
                }
                if (objM2 == jc3Var) {
                    return jc3Var;
                }
                if (!arrayList.isEmpty()) {
                    this.x = (byte) 2;
                    if (ptiVar.a(arrayList, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
        }
    }
}
