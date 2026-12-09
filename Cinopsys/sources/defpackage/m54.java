package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m54 extends ojg implements ut5 {
    public final /* synthetic */ y9h A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ zd9 y;
    public final /* synthetic */ o54 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m54(zd9 zd9Var, o54 o54Var, y9h y9hVar, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = zd9Var;
        this.z = o54Var;
        this.A = y9hVar;
        this.B = i;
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
        return ((m54) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new m54(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new m54(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objT;
        Object objT2;
        byte b = this.w;
        o54 o54Var = this.z;
        mp4 mp4Var = mp4.q;
        zd9 zd9Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    if (zd9Var == zd9.u) {
                        return mp4Var;
                    }
                    w44 w44Var = o54Var.c;
                    this.x = true;
                    objT = i53.T(w44Var.j, new t44(w44Var, this.A, Integer.MAX_VALUE, this.B, null, (byte) 0), this);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT = obj;
                }
                return (List) objT;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    if (zd9Var == zd9.t) {
                        return mp4Var;
                    }
                    w44 w44Var2 = o54Var.c;
                    this.x = true;
                    objT2 = i53.T(w44Var2.j, new t44(w44Var2, this.A, Integer.MAX_VALUE, this.B, null, (byte) 1), this);
                    if (objT2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT2 = obj;
                }
                return (List) objT2;
        }
    }
}
