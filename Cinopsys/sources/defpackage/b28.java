package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b28 extends ojg implements ut5 {
    public final /* synthetic */ pz7 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ d28 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b28(d28 d28Var, String str, pz7 pz7Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = d28Var;
        this.z = str;
        this.A = pz7Var;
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
        return ((b28) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new b28(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new b28(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object objM;
        Object value2;
        Object value3;
        Object objJ;
        Object value4;
        d18 d18Var;
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.z;
        jc3 jc3Var = jc3.q;
        d28 d28Var = this.y;
        pz7 pz7Var = this.A;
        switch (b) {
            case 0:
                n5g n5gVar = d28Var.s;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, pz7Var.a, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -16777217, -513, 7)));
                    g38 g38Var = d28Var.c;
                    wh9 wh9Var = pz7Var.b;
                    String str2 = pz7Var.a;
                    this.x = true;
                    objM = g38Var.b.m(this, wh9Var, str, str2);
                    if (objM == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objM = obj;
                }
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, d18.a((d18) value2, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -16777217, -1, 7)));
                return woiVar;
            default:
                n5g n5gVar2 = d28Var.s;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    do {
                        value3 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value3, d18.a((d18) value3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, pz7Var.a, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -16777217, -513, 7)));
                    cpe cpeVar = d28Var.n;
                    List listN = bn1.N(pz7Var);
                    this.x = true;
                    objJ = cpeVar.j(this, str, listN);
                    if (objJ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objJ = ((dcd) obj).q;
                }
                Object obj2 = objJ;
                do {
                    value4 = n5gVar2.getValue();
                    d18Var = (d18) value4;
                } while (!n5gVar2.i(value4, d18.a(d18Var, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, obj2 instanceof acd ? new eq1(dq1.v, 1, null, 12, 0) : d18Var.O, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -16777217, -257, 7)));
                return woiVar;
        }
    }
}
