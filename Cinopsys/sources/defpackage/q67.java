package defpackage;

import android.os.Build;
import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class q67 {
    public final jg8 a;
    public final w1 b;
    public boolean c;

    public q67(jg8 jg8Var, w1 w1Var) {
        this.a = jg8Var;
        this.b = w1Var;
    }

    public final boolean a(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) this.b.t;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (imb.a(((lmb) obj).a, j)) {
                break;
            }
            i++;
        }
        lmb lmbVar = (lmb) obj;
        return (lmbVar != null ? lmbVar.h : false) || b() == amb.w;
    }

    public final amb b() {
        int i;
        w1 w1Var = this.b;
        amb ambVar = (amb) w1Var.v;
        amb ambVar2 = amb.q;
        if (ambVar != ambVar2) {
            return ambVar;
        }
        MotionEvent motionEvent = (MotionEvent) w1Var.u;
        if (motionEvent != null && (i = Build.VERSION.SDK_INT) >= 29) {
            int classification = motionEvent.getClassification();
            if (classification == 1) {
                return amb.t;
            }
            if (classification == 2) {
                return amb.u;
            }
            if (classification != 3) {
                if (classification == 5 && i >= 34) {
                    return amb.v;
                }
            } else if (i >= 34) {
                return amb.w;
            }
        }
        return ambVar2;
    }

    public final jg8 c() {
        return this.a;
    }

    public final MotionEvent d() {
        return (MotionEvent) this.b.u;
    }

    public final boolean e() {
        return this.c;
    }

    public final boolean f() {
        MotionEvent motionEvent = (MotionEvent) this.b.u;
        return (motionEvent == null || b() == amb.q || motionEvent.getActionMasked() != 1) ? false : true;
    }
}
