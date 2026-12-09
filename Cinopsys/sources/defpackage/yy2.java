package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yy2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ yy2(lm7 lm7Var, int i, Object obj, int i2, byte b) {
        this.q = b;
        this.u = lm7Var;
        this.t = i;
        this.v = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        Object obj3 = this.v;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((cz2) obj4).c(obj3, (uu5) obj, nal.K(i) | 1);
                break;
            case 1:
                ((Integer) obj2).getClass();
                ick.d((ggc[]) obj4, (ut5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                ick.c((ggc) obj4, (ut5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 3:
                vz4 vz4Var = (vz4) obj4;
                ujc ujcVar = (ujc) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ujcVar.getClass();
                Log.e("[Purchases] - ERROR", "New event flush (batch " + i + ") error: " + ujcVar + '.');
                vz4.a(vz4Var, new w10(zBooleanValue, (Object) vz4Var, (Object) obj3, (byte) 3));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((ok7) obj4).d(i, obj3, (uu5) obj, nal.K(1));
                break;
            case 5:
                lm7 lm7Var = (lm7) obj4;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    lm7Var.d(i, obj3, uu5Var, 0);
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((h2b) obj4).d(i, obj3, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).intValue();
                ((qgi) obj4).a(obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ yy2(Object obj, int i, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
        this.v = obj2;
    }

    public /* synthetic */ yy2(Object obj, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = i;
    }
}
