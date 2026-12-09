package defpackage;

import android.util.Log;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ g6(Object obj, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        InputConnection inputConnection;
        z = false;
        z = false;
        boolean z = false;
        switch (this.q) {
            case 0:
                return ((k5) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 1:
                return ((k5) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 2:
                return ((k5) this.u).j(((v2) this.t).get(((Number) obj).intValue()));
            case 3:
                return ((mh) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 4:
                return ((mh) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 5:
                k27 k27Var = (k27) this.u;
                synchronized (k27Var.c) {
                    k27Var.e = true;
                    h4a h4aVar = k27Var.d;
                    Object[] objArr = h4aVar.q;
                    int i = h4aVar.u;
                    for (int i2 = 0; i2 < i; i2++) {
                        dka dkaVar = (dka) ((j8j) objArr[i2]).get();
                        if (dkaVar != null && (inputConnection = dkaVar.b) != null) {
                            inputConnection.closeConnection();
                            dkaVar.b = null;
                        }
                    }
                    k27Var.d.i();
                }
                i4h i4hVar = ((lw) this.t).t;
                i4hVar.b.set(null);
                i4hVar.a.d();
                return woi.a;
            case 6:
                ((Choreographer) ((yy) this.u).t).removeFrameCallback((xy) this.t);
                return woi.a;
            case 7:
                int iIntValue = ((Number) obj).intValue();
                return ((rf0) this.u).p(Integer.valueOf(iIntValue), ((List) this.t).get(iIntValue));
            case 8:
                return ((p60) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 9:
                return ((ta1) this.u).j(((v2) this.t).get(((Number) obj).intValue()));
            case 10:
                return ((ta1) this.u).j(((v2) this.t).get(((Number) obj).intValue()));
            case 11:
                String str = (String) this.t;
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Block store: User ID: " + str + " stored in Block store.");
                }
                fy1 fy1Var = (fy1) this.u;
                woi woiVar = woi.a;
                dbg.m0(fy1Var, woiVar);
                return woiVar;
            case 12:
                return ((j0) this.u).j(((v2) this.t).get(((Number) obj).intValue()));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int iIntValue2 = ((Number) obj).intValue();
                ao2 ao2Var = (ao2) this.t;
                Integer num = (Integer) this.u;
                return new wl2((num == null || iIntValue2 != num.intValue()) ? ao2Var.d : ao2Var.c);
            case 14:
                return ((v52) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 15:
                KeyEvent keyEvent = ((od7) obj).a;
                if (((eq7) this.u).b() == c76.t && keyEvent.getKeyCode() == 4 && gq4.X(keyEvent) == 1) {
                    ((z2h) this.t).d(null);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                return ((v52) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 17:
                return ((v52) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 18:
                return ((v52) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 19:
                KeyEvent keyEvent2 = ((od7) obj).a;
                sj5 sj5Var = (sj5) this.u;
                if (cs4.B(gq4.W(keyEvent2), 81604378624L) || cs4.B(((long) keyEvent2.getKeyCode()) << 32, -4294967300294967296L)) {
                    ((uj5) sj5Var).h(2, true);
                    return Boolean.TRUE;
                }
                if (keyEvent2.isShiftPressed() && cs4.B(((long) keyEvent2.getKeyCode()) << 32, 261993005056L)) {
                    ck5.b((ck5) this.t);
                    return Boolean.TRUE;
                }
                if (!cs4.B(((long) keyEvent2.getKeyCode()) << 32, 85899345920L) && !cs4.B(((long) keyEvent2.getKeyCode()) << 32, -4294967304589934592L) && !cs4.B(((long) keyEvent2.getKeyCode()) << 32, 261993005056L)) {
                    return Boolean.FALSE;
                }
                ((uj5) sj5Var).h(1, true);
                return Boolean.TRUE;
            case 20:
                KeyEvent keyEvent3 = ((od7) obj).a;
                if (dr4.M(keyEvent3)) {
                    ((et5) this.u).b();
                    return Boolean.TRUE;
                }
                if (!dr4.O(keyEvent3)) {
                    return Boolean.FALSE;
                }
                ((et5) this.t).b();
                return Boolean.TRUE;
            case 21:
                return ((as3) this.u).j(((ArrayList) this.t).get(((Number) obj).intValue()));
            case 22:
                ((ev1) obj).getClass();
                ((e4a) this.t).setValue(t94.e((ev1) this.u));
                return woi.a;
            case 23:
                return ((j94) this.u).j(((mx6) this.t).get(((Number) obj).intValue()));
            case 24:
                return ((j94) this.u).j(((mx6) this.t).get(((Number) obj).intValue()));
            case 25:
                return ((j94) this.u).j(((mx6) this.t).get(((Number) obj).intValue()));
            case 26:
                return ((j94) this.u).j(((mx6) this.t).get(((Number) obj).intValue()));
            case 27:
                return ((fw4) this.u).j(((List) this.t).get(((Number) obj).intValue()));
            case 28:
                int iIntValue3 = ((Number) obj).intValue();
                return ((qj3) this.u).p(Integer.valueOf(iIntValue3), ((v2) this.t).get(iIntValue3));
            default:
                return ((fw4) this.u).j(((mx6) this.t).get(((Number) obj).intValue()));
        }
    }
}
