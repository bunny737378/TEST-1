package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class uf2 implements sg5 {
    public final /* synthetic */ m1d q;
    public final /* synthetic */ usb t;
    public final /* synthetic */ p4 u;
    public final /* synthetic */ Context v;
    public final /* synthetic */ int w;

    public uf2(m1d m1dVar, usb usbVar, p4 p4Var, Context context, int i) {
        this.q = m1dVar;
        this.t = usbVar;
        this.u = p4Var;
        this.v = context;
        this.w = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, ja3 ja3Var) {
        tf2 tf2Var;
        usb usbVar;
        if (ja3Var instanceof tf2) {
            tf2Var = (tf2) ja3Var;
            int i2 = tf2Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tf2Var.y = i2 - Integer.MIN_VALUE;
            } else {
                tf2Var = new tf2(this, ja3Var);
            }
        } else {
            tf2Var = new tf2(this, ja3Var);
        }
        Object objT = tf2Var.w;
        int i3 = tf2Var.y;
        if (i3 == 0) {
            d26.N(objT);
            m1d m1dVar = this.q;
            if (i != m1dVar.q) {
                m1dVar.q = i;
                ay3 ay3Var = xc4.a;
                gx3 gx3Var = gx3.u;
                sf2 sf2Var = new sf2(this.u, this.v, this.w, null, (byte) 0);
                usbVar = this.t;
                tf2Var.v = usbVar;
                tf2Var.y = 1;
                objT = i53.T(gx3Var, sf2Var, tf2Var);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i3 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        usbVar = tf2Var.v;
        d26.N(objT);
        usbVar.setValue(objT);
        return woi.a;
    }

    @Override // defpackage.sg5
    public final /* bridge */ /* synthetic */ Object m(Object obj, ja3 ja3Var) {
        return a(((Number) obj).intValue(), ja3Var);
    }
}
