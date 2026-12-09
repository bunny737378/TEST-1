package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zp2 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Serializable v;
    public final /* synthetic */ Object w;

    public zp2(rg5 rg5Var, zsg zsgVar, wv0 wv0Var, String str) {
        this.q = (byte) 2;
        this.t = rg5Var;
        this.u = zsgVar;
        this.w = wv0Var;
        this.v = str;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        xp2 xp2Var;
        dmg dmgVar;
        wog wogVar;
        byte b = this.q;
        woi woiVar = woi.a;
        Serializable serializable = this.v;
        Object obj = this.w;
        Object obj2 = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof xp2) {
                    xp2Var = (xp2) ja3Var;
                    int i = xp2Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        xp2Var.w = i - Integer.MIN_VALUE;
                    } else {
                        xp2Var = new xp2(this, ja3Var);
                    }
                } else {
                    xp2Var = new xp2(this, ja3Var);
                }
                Object obj3 = xp2Var.v;
                int i2 = xp2Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                c83 c83Var = (c83) rg5Var;
                y32 y32Var = new y32(sg5Var, (bq2) obj2, (String) serializable, (List) obj, (byte) 1);
                xp2Var.w = 1;
                return c83Var.a(y32Var, xp2Var) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof dmg) {
                    dmgVar = (dmg) ja3Var;
                    int i3 = dmgVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        dmgVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        dmgVar = new dmg(this, ja3Var);
                    }
                } else {
                    dmgVar = new dmg(this, ja3Var);
                }
                Object obj4 = dmgVar.v;
                int i4 = dmgVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                ba0 ba0Var = (ba0) rg5Var;
                y32 y32Var2 = new y32(sg5Var, (kmg) obj2, (m1d) serializable, (j1d) obj, (byte) 7);
                dmgVar.w = 1;
                return ba0Var.a(y32Var2, dmgVar) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof wog) {
                    wogVar = (wog) ja3Var;
                    int i5 = wogVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        wogVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        wogVar = new wog(this, ja3Var);
                    }
                } else {
                    wogVar = new wog(this, ja3Var);
                }
                Object obj5 = wogVar.v;
                int i6 = wogVar.w;
                if (i6 == 0) {
                    d26.N(obj5);
                    y32 y32Var3 = new y32(sg5Var, (zsg) obj2, (wv0) obj, (String) serializable, (byte) 8);
                    wogVar.w = 1;
                    return rg5Var.a(y32Var3, wogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public /* synthetic */ zp2(rg5 rg5Var, Object obj, Serializable serializable, Object obj2, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = obj;
        this.v = serializable;
        this.w = obj2;
    }
}
