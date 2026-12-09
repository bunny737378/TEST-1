package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class b63 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ b63(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        vg5 vg5Var;
        Iterator it;
        sg5 sg5Var2;
        h87 h87Var;
        kxa kxaVar;
        mxa mxaVar;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                Object objA = ((kh5) obj).a(new e9(sg5Var, (byte) 11), ja3Var);
                return objA == jc3Var ? objA : woiVar;
            case 1:
                if (ja3Var instanceof vg5) {
                    vg5Var = (vg5) ja3Var;
                    int i = vg5Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        vg5Var.w = i - Integer.MIN_VALUE;
                    } else {
                        vg5Var = new vg5(this, ja3Var);
                    }
                } else {
                    vg5Var = new vg5(this, ja3Var);
                }
                Object obj2 = vg5Var.v;
                int i2 = vg5Var.w;
                if (i2 == 0) {
                    d26.N(obj2);
                    it = ((Iterable) obj).iterator();
                    sg5Var2 = sg5Var;
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = vg5Var.z;
                    sg5 sg5Var3 = vg5Var.y;
                    d26.N(obj2);
                    sg5Var2 = sg5Var3;
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    vg5Var.y = sg5Var2;
                    vg5Var.z = it;
                    vg5Var.w = 1;
                    if (sg5Var2.m(next, vg5Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 2:
                Object objA2 = ((my0) obj).a(new e9(sg5Var, (byte) 14), ja3Var);
                return objA2 == jc3Var ? objA2 : woiVar;
            case 3:
                if (ja3Var instanceof h87) {
                    h87Var = (h87) ja3Var;
                    int i3 = h87Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        h87Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        h87Var = new h87(this, ja3Var);
                    }
                } else {
                    h87Var = new h87(this, ja3Var);
                }
                Object obj3 = h87Var.v;
                int i4 = h87Var.w;
                if (i4 == 0) {
                    d26.N(obj3);
                    e9 e9Var = new e9(sg5Var, (byte) 18);
                    h87Var.w = 1;
                    if (((nj) obj).a(e9Var, h87Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i4 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj3);
                }
                return woiVar;
            case 4:
                if (ja3Var instanceof kxa) {
                    kxaVar = (kxa) ja3Var;
                    int i5 = kxaVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        kxaVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        kxaVar = new kxa(this, ja3Var);
                    }
                } else {
                    kxaVar = new kxa(this, ja3Var);
                }
                Object obj4 = kxaVar.v;
                int i6 = kxaVar.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                yq9 yq9Var = new yq9(sg5Var, (byte) 12);
                kxaVar.w = 1;
                ((myc) obj).a(yq9Var, kxaVar);
                return jc3Var;
            default:
                if (ja3Var instanceof mxa) {
                    mxaVar = (mxa) ja3Var;
                    int i7 = mxaVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        mxaVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        mxaVar = new mxa(this, ja3Var);
                    }
                } else {
                    mxaVar = new mxa(this, ja3Var);
                }
                Object obj5 = mxaVar.v;
                int i8 = mxaVar.w;
                if (i8 == 0) {
                    d26.N(obj5);
                    yq9 yq9Var2 = new yq9(sg5Var, (byte) 13);
                    mxaVar.w = 1;
                    if (((b63) obj).a(yq9Var2, mxaVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i8 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj5);
                }
                return woiVar;
        }
    }
}
