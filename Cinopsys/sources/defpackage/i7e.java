package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i7e {
    public static final vm4 a = bgd.y;

    public static final boolean a(bmb bmbVar) {
        MotionEvent motionEventA;
        List list = bmbVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((jmb) list.get(i)).i != 2) {
                MotionEvent motionEventA2 = bmbVar.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = bmbVar.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
