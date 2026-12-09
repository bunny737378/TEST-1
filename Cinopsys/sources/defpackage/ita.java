package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ita implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fua t;

    public /* synthetic */ ita(fua fuaVar, byte b) {
        this.q = b;
        this.t = fuaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object a(mv0 mv0Var, ja3 ja3Var) {
        cua cuaVar;
        Object value;
        fta ftaVar;
        mv0 mv0Var2 = mv0Var;
        fua fuaVar = this.t;
        n5g n5gVar = fuaVar.q;
        if (ja3Var instanceof cua) {
            cuaVar = (cua) ja3Var;
            int i = cuaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                cuaVar.y = i - Integer.MIN_VALUE;
            } else {
                cuaVar = new cua(this, ja3Var);
            }
        } else {
            cuaVar = new cua(this, ja3Var);
        }
        Object objA = cuaVar.w;
        int i2 = cuaVar.y;
        if (i2 == 0) {
            d26.N(objA);
            if (!((fta) n5gVar.getValue()).R.containsKey(mv0Var2.a)) {
                j6h j6hVar = fuaVar.k;
                cuaVar.v = mv0Var2;
                cuaVar.y = 1;
                objA = gub.a(j6hVar, mv0Var2, cuaVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mv0Var2 = cuaVar.v;
        d26.N(objA);
        String str = (String) objA;
        do {
            value = n5gVar.getValue();
            ftaVar = (fta) value;
        } while (!n5gVar.i(value, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, ftaVar.R.i(mv0Var2.a, str), null, false, false, false, null, null, -1, 260095)));
        return woi.a;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        Object value2;
        byte b = this.q;
        woi woiVar = woi.a;
        fua fuaVar = this.t;
        switch (b) {
            case 0:
                rl5 rl5Var = (rl5) ((Map) obj).get(fuaVar.n);
                if (rl5Var != null) {
                    n5g n5gVar = fuaVar.q;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, rl5Var, 0, 0, 0, false, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -67108865, 262143)));
                }
                return woiVar;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n5g n5gVar2 = fuaVar.q;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, fta.a((fta) value2, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, zBooleanValue, null, null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -1073741825, 262143)));
                return woiVar;
            case 2:
                wv0 wv0Var = (wv0) obj;
                gw0 gw0Var = fuaVar.j;
                n5g n5gVar3 = fuaVar.q;
                while (true) {
                    Object value3 = n5gVar3.getValue();
                    n5g n5gVar4 = n5gVar3;
                    fta ftaVar = (fta) value3;
                    Set set = gw0.b;
                    wv0 wv0Var2 = wv0Var;
                    gw0 gw0Var2 = gw0Var;
                    if (n5gVar4.i(value3, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, gw0Var.b(wv0Var, ty1.b0, null), false, null, gw0Var.b(wv0Var, ty1.u, null), wv0Var2, null, null, null, false, false, (wv0Var == wv0.x || wv0Var == wv0.w) ? false : true, null, null, -1, 228575))) {
                        return woiVar;
                    }
                    n5gVar3 = n5gVar4;
                    wv0Var = wv0Var2;
                    gw0Var = gw0Var2;
                }
                break;
            default:
                return a((mv0) obj, ja3Var);
        }
    }
}
