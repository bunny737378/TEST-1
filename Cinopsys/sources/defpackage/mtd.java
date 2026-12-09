package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mtd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ xtd y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mtd(xtd xtdVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = xtdVar;
        this.z = str;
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
        }
        return ((mtd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        xtd xtdVar = this.y;
        switch (b) {
            case 0:
                return new mtd(xtdVar, str, ja3Var, (byte) 0);
            case 1:
                return new mtd(xtdVar, str, ja3Var, (byte) 1);
            case 2:
                return new mtd(xtdVar, str, ja3Var, (byte) 2);
            case 3:
                return new mtd(xtdVar, str, ja3Var, (byte) 3);
            case 4:
                return new mtd(xtdVar, str, ja3Var, (byte) 4);
            case 5:
                return new mtd(xtdVar, str, ja3Var, (byte) 5);
            case 6:
                return new mtd(xtdVar, str, ja3Var, (byte) 6);
            case 7:
                return new mtd(xtdVar, str, ja3Var, (byte) 7);
            case 8:
                return new mtd(xtdVar, str, ja3Var, (byte) 8);
            default:
                return new mtd(xtdVar, str, ja3Var, (byte) 9);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objB;
        Object value;
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.z;
        xtd xtdVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    String string = xcg.y1(str).toString();
                    this.x = true;
                    return xtdVar.j(this, string, false) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    or7 or7Var = xtdVar.h;
                    this.x = true;
                    objB = or7Var.b(25, this, str);
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB = obj;
                }
                List list = (List) objB;
                n5g n5gVar = xtdVar.k;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, jtd.a((jtd) value, null, null, null, null, null, false, false, null, null, null, null, null, null, null, ayc.k0(list), false, null, false, null, 507903)));
                return woiVar;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return xtdVar.j(this, str, false) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    return xtdVar.j(this, str, false) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    rsd rsdVar = xtdVar.f;
                    this.x = true;
                    return rsdVar.a(str, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    rsd rsdVar2 = xtdVar.f;
                    this.x = true;
                    return rsdVar2.a(str, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z6) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    rsd rsdVar3 = xtdVar.f;
                    this.x = true;
                    return rsdVar3.c(str, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z7) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.x = true;
                    return xtdVar.j(this, str, false) == jc3Var ? jc3Var : woiVar;
                }
                if (z8) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    return xtdVar.j(this, str, true) == jc3Var ? jc3Var : woiVar;
                }
                if (z9) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    this.x = true;
                    return xtdVar.j(this, str, true) == jc3Var ? jc3Var : woiVar;
                }
                if (z10) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
