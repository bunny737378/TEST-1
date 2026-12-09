package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class o0g implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ t0g t;

    public /* synthetic */ o0g(t0g t0gVar, byte b) {
        this.q = b;
        this.t = t0gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(boolean z, ja3 ja3Var) {
        n0g n0gVar;
        boolean z2;
        String str;
        n5g n5gVar;
        Object value;
        boolean z3 = z;
        if (ja3Var instanceof n0g) {
            n0gVar = (n0g) ja3Var;
            int i = n0gVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                n0gVar.y = i - Integer.MIN_VALUE;
            } else {
                n0gVar = new n0g(this, ja3Var);
            }
        } else {
            n0gVar = new n0g(this, ja3Var);
        }
        Object objB = n0gVar.w;
        int i2 = n0gVar.y;
        String str2 = null;
        t0g t0gVar = this.t;
        if (i2 == 0) {
            d26.N(objB);
            if (z3) {
                ixb ixbVar = t0gVar.d;
                n0gVar.v = z3;
                n0gVar.y = 1;
                objB = ixbVar.b(n0gVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            }
            z2 = z3;
            str = str2;
            n5gVar = t0gVar.j;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, j0g.a((j0g) value, null, null, null, null, null, null, z2, str, false, 319)));
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z3 = n0gVar.v;
        d26.N(objB);
        nui nuiVar = (nui) objB;
        if (nuiVar != null) {
            str2 = nuiVar.a;
        }
        z2 = z3;
        str = str2;
        n5gVar = t0gVar.j;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, j0g.a((j0g) value, null, null, null, null, null, null, z2, str, false, 319)));
        return woi.a;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        Object value2;
        byte b = this.q;
        woi woiVar = woi.a;
        t0g t0gVar = this.t;
        switch (b) {
            case 0:
                return a(((Boolean) obj).booleanValue(), ja3Var);
            case 1:
                Set set = (Set) obj;
                n5g n5gVar = t0gVar.j;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, j0g.a((j0g) value, null, null, ayc.m0(set), null, null, null, false, null, false, 507)));
                return woiVar;
            default:
                Map map = (Map) obj;
                n5g n5gVar2 = t0gVar.j;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, j0g.a((j0g) value2, null, null, null, ayc.l0(map), null, null, false, null, false, 503)));
                return woiVar;
        }
    }
}
