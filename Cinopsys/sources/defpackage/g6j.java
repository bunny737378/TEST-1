package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class g6j extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ w6j y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g6j(w6j w6jVar, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = w6jVar;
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
            case 2:
                break;
            case 3:
                break;
        }
        return ((g6j) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        String str = this.z;
        w6j w6jVar = this.y;
        switch (b) {
            case 0:
                return new g6j(w6jVar, str, ja3Var, (byte) 0);
            case 1:
                return new g6j(w6jVar, str, ja3Var, (byte) 1);
            case 2:
                return new g6j(w6jVar, str, ja3Var, (byte) 2);
            case 3:
                return new g6j(w6jVar, str, ja3Var, (byte) 3);
            default:
                return new g6j(w6jVar, str, ja3Var, (byte) 4);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.z;
        w6j w6jVar = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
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
                Object objM0 = leg.M0(this, new o1j(str, null, (byte) 4), v2jVar.c.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    v2j v2jVar2 = w6jVar.o;
                    this.x = true;
                    obj = v2jVar2.n(str, this);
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
                return ((Boolean) obj).booleanValue() ? bn1.N("u:movie") : mp4.q;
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
                Object objM1 = leg.M0(this, new o1j(str, null, (byte) 5), v2jVar3.c.a, true, false);
                return objM1 == jc3Var ? jc3Var : objM1;
            case 3:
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
                v2j v2jVar4 = w6jVar.o;
                this.x = true;
                Object objM2 = leg.M0(this, new o1j(str, null, (byte) 6), v2jVar4.c.a, true, false);
                return objM2 == jc3Var ? jc3Var : objM2;
            default:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                g6j g6jVar = new g6j(w6jVar, str, ja3Var, (byte) 3);
                this.x = true;
                Serializable serializableW = w6jVar.W(g6jVar, this);
                return serializableW == jc3Var ? jc3Var : serializableW;
        }
    }
}
