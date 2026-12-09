package defpackage;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class uw implements gt5 {
    public final /* synthetic */ byte q;
    public Object t;

    public /* synthetic */ uw() {
        this.q = (byte) 11;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean z = false;
        switch (this.q) {
            case 0:
                kib.m((kib) obj, (lib) this.t, 0, 0);
                return woi.a;
            case 1:
                ((vsb) this.t).j(null);
                return woi.a;
            case 2:
                ((uyc) this.t).c();
                return woi.a;
            case 3:
                ((Number) obj).intValue();
                return new wl2(((ao2) this.t).d);
            case 4:
                ev1 ev1Var = (ev1) obj;
                ev1Var.getClass();
                ((e4a) this.t).setValue(t94.e(ev1Var));
                return woi.a;
            case 5:
                z57 z57Var = (z57) this.t;
                synchronized (z57Var.v) {
                    z57Var.w = (byte) 5;
                    z57Var.y = null;
                }
                return woi.a;
            case 6:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fFloatValue = (((Number) ((zz) this.t).getValue()).floatValue() * 0.029999971f) + 1.0f;
                xcdVar.o(fFloatValue);
                xcdVar.p(fFloatValue);
                return woi.a;
            case 7:
                return ((gt5) this.t).j(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 8:
                sgc sgcVar = (sgc) obj;
                sgcVar.getClass();
                return Boolean.valueOf(!((Set) this.t).contains(Integer.valueOf(sgcVar.b)));
            case 9:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                ph4.C(ph4Var, new hv((Bitmap) this.t), 0L, null, 62);
                return woi.a;
            case 10:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                qt.t(ph4Var2, (j56) this.t);
                return woi.a;
            case 11:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                qmb qmbVar = (qmb) this.t;
                if (qmbVar != null) {
                    qmbVar.u = zBooleanValue;
                }
                return woi.a;
            case 12:
                KeyEvent keyEvent = ((od7) obj).a;
                keyEvent.getClass();
                if (cs4.B(((long) keyEvent.getKeyCode()) << 32, 283467841536L) || cs4.B(((long) keyEvent.getKeyCode()) << 32, 687194767360L)) {
                    if (gq4.X(keyEvent) == 1) {
                        ((et5) this.t).b();
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Throwable th = (Throwable) obj;
                ujg ujgVar = (ujg) this.t;
                fy1 fy1Var = ujgVar.u;
                if (fy1Var != null) {
                    fy1Var.a(th);
                }
                ujgVar.u = null;
                return woi.a;
            case 14:
                float[] fArr = ((vl8) obj).a;
                dh7 dh7Var = (dh7) this.t;
                if (dh7Var.w()) {
                    i53.t(dh7Var).s(dh7Var, fArr);
                }
                return woi.a;
            default:
                pxi pxiVar = (pxi) this.t;
                int iOrdinal = ((kr4) obj).ordinal();
                long j = 0;
                if (iOrdinal == 0) {
                    nxi nxiVar = pxiVar.H.a.e;
                    if (nxiVar != null) {
                        j = nxiVar.a;
                    }
                } else if (iOrdinal == 1) {
                    nxi nxiVar2 = pxiVar.H.a.e;
                    if (nxiVar2 != null) {
                        j = nxiVar2.b;
                    } else {
                        nxi nxiVar3 = pxiVar.I.a.e;
                        if (nxiVar3 != null) {
                            j = nxiVar3.a;
                        }
                    }
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    nxi nxiVar4 = pxiVar.I.a.e;
                    if (nxiVar4 != null) {
                        j = nxiVar4.b;
                    }
                }
                return new wl2(j);
        }
    }

    public /* synthetic */ uw(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
