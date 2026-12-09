package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class uwc implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c83 t;
    public final /* synthetic */ List u;

    public /* synthetic */ uwc(c83 c83Var, List list, byte b) {
        this.q = b;
        this.t = c83Var;
        this.u = list;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        rwc rwcVar;
        vwc vwcVar;
        xwc xwcVar;
        zwc zwcVar;
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.u;
        c83 c83Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof rwc) {
                    rwcVar = (rwc) ja3Var;
                    int i = rwcVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        rwcVar.w = i - Integer.MIN_VALUE;
                    } else {
                        rwcVar = new rwc(this, ja3Var);
                    }
                } else {
                    rwcVar = new rwc(this, ja3Var);
                }
                Object obj = rwcVar.v;
                int i2 = rwcVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    twc twcVar = new twc(sg5Var, list, (byte) 0);
                    rwcVar.w = 1;
                    return c83Var.a(twcVar, rwcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof vwc) {
                    vwcVar = (vwc) ja3Var;
                    int i3 = vwcVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        vwcVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        vwcVar = new vwc(this, ja3Var);
                    }
                } else {
                    vwcVar = new vwc(this, ja3Var);
                }
                Object obj2 = vwcVar.v;
                int i4 = vwcVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    twc twcVar2 = new twc(sg5Var, list, b2);
                    vwcVar.w = 1;
                    return c83Var.a(twcVar2, vwcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof xwc) {
                    xwcVar = (xwc) ja3Var;
                    int i5 = xwcVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        xwcVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        xwcVar = new xwc(this, ja3Var);
                    }
                } else {
                    xwcVar = new xwc(this, ja3Var);
                }
                Object obj3 = xwcVar.v;
                int i6 = xwcVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    twc twcVar3 = new twc(sg5Var, list, (byte) 2);
                    xwcVar.w = 1;
                    return c83Var.a(twcVar3, xwcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof zwc) {
                    zwcVar = (zwc) ja3Var;
                    int i7 = zwcVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        zwcVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        zwcVar = new zwc(this, ja3Var);
                    }
                } else {
                    zwcVar = new zwc(this, ja3Var);
                }
                Object obj4 = zwcVar.v;
                int i8 = zwcVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    twc twcVar4 = new twc(sg5Var, list, (byte) 3);
                    zwcVar.w = 1;
                    return c83Var.a(twcVar4, zwcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
