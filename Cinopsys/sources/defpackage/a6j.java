package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class a6j extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ w6j y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a6j(byte b, int i, ja3 ja3Var, w6j w6jVar, String str) {
        super(1, ja3Var);
        this.w = b;
        this.y = w6jVar;
        this.z = str;
        this.A = i;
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
        return ((a6j) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new a6j((byte) 0, this.A, ja3Var, this.y, this.z);
            case 1:
                return new a6j((byte) 1, this.A, ja3Var, this.y, this.z);
            case 2:
                return new a6j((byte) 2, this.A, ja3Var, this.y, this.z);
            default:
                return new a6j((byte) 3, this.A, ja3Var, this.y, this.z);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = this.A;
        String str = this.z;
        w6j w6jVar = this.y;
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
                v2j v2jVar = w6jVar.o;
                this.x = true;
                Object objM0 = leg.M0(this, new nud(str, i, (ja3) null, (byte) 22), v2jVar.c.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
            case 1:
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
                v2j v2jVar2 = w6jVar.o;
                this.x = true;
                Object objM1 = leg.M0(this, new nud(str, i, (ja3) null, (byte) 21), v2jVar2.c.a, true, false);
                return objM1 == jc3Var ? jc3Var : objM1;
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
                v2j v2jVar3 = w6jVar.o;
                this.x = true;
                Object objM2 = leg.M0(this, new nud(str, i, (ja3) null, (byte) 22), v2jVar3.c.a, true, false);
                return objM2 == jc3Var ? jc3Var : objM2;
            default:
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
                int i2 = this.A;
                w6j w6jVar2 = this.y;
                a6j a6jVar = new a6j((byte) 2, i2, null, w6jVar2, this.z);
                this.x = true;
                Serializable serializableW = w6jVar2.W(a6jVar, this);
                return serializableW == jc3Var ? jc3Var : serializableW;
        }
    }
}
