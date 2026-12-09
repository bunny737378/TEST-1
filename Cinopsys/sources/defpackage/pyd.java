package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pyd implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ pyd(Object obj, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        Object obj2 = this.t;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                return ((pid) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 1:
                return ((h1e) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 2:
                return ((h1e) obj3).j(((mx6) obj2).get(((Number) obj).intValue()));
            case 3:
                return ((h1e) obj3).j(((mx6) obj2).get(((Number) obj).intValue()));
            case 4:
                return ((h1e) obj3).j(((mx6) obj2).get(((Number) obj).intValue()));
            case 5:
                return ((h1e) obj3).j(((mx6) obj2).get(((Number) obj).intValue()));
            case 6:
                return ((kge) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 7:
                return ((rne) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 8:
                return ((rne) obj3).j(((ArrayList) obj2).get(((Number) obj).intValue()));
            case 9:
                return ((r0f) obj3).j(((v2) obj2).get(((Number) obj).intValue()));
            case 10:
                ((rne) obj3).j(((v2) obj2).get(((Number) obj).intValue()));
                return "episode";
            case 11:
                return ((n6f) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 12:
                return ((n6f) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((nu) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 14:
                return ((k0g) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 15:
                return ((k0g) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 16:
                return ((k0g) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 17:
                return ((f9g) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 18:
                return ((f9g) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 19:
                KeyEvent keyEvent = ((od7) obj).a;
                sj5 sj5Var = (sj5) obj3;
                InputDevice device = keyEvent.getDevice();
                boolean zH = false;
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEvent.getSource() == 33554433) && gq4.X(keyEvent) == 2 && keyEvent.getSource() != 257)) {
                    if (a7e.X0(19, keyEvent)) {
                        zH = ((uj5) sj5Var).h(5, true);
                    } else if (a7e.X0(20, keyEvent)) {
                        zH = ((uj5) sj5Var).h(6, true);
                    } else if (a7e.X0(21, keyEvent)) {
                        zH = ((uj5) sj5Var).h(3, true);
                    } else if (a7e.X0(22, keyEvent)) {
                        zH = ((uj5) sj5Var).h(4, true);
                    } else if (a7e.X0(23, keyEvent)) {
                        e1g e1gVar = ((eq7) obj2).c;
                        if (e1gVar != null) {
                            ((e04) e1gVar).b();
                        }
                        zH = true;
                    }
                }
                return Boolean.valueOf(zH);
            case 20:
                return ((j4h) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 21:
                return ((j4h) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            case 22:
                ((egi) obj3).a.h.l((x3h) obj2);
                return woi.a;
            case 23:
                return ((w4i) obj3).j(((List) obj2).get(((Number) obj).intValue()));
            default:
                return ((ryi) obj3).j(((List) obj2).get(((Number) obj).intValue()));
        }
    }
}
