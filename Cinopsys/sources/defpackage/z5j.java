package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class z5j extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ w6j y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z5j(w6j w6jVar, String str, int i, int i2, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = w6jVar;
        this.z = str;
        this.A = i;
        this.B = i2;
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
        return ((z5j) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new z5j(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new z5j(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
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
                v2j v2jVar = this.y.o;
                this.x = true;
                Object objM0 = leg.M0(this, new du4(this.z, this.A, this.B, (ja3) null, (byte) 23), v2jVar.c.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
            default:
                boolean z2 = this.x;
                int i = this.A;
                if (!z2) {
                    d26.N(obj);
                    w6j w6jVar = this.y;
                    a6j a6jVar = new a6j((byte) 0, i, null, w6jVar, this.z);
                    this.x = true;
                    obj = w6jVar.W(a6jVar, this);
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
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) obj) {
                    if (e77.i((String) obj2, "u:" + i + ":" + this.B)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
        }
    }
}
