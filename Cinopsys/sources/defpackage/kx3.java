package defpackage;

import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kx3 implements ls7 {
    public final /* synthetic */ byte q = 0;
    public final Object t;
    public final Object u;

    public kx3(ms7 ms7Var) {
        this.t = ms7Var;
        og2 og2Var = og2.c;
        Class<?> cls = ms7Var.getClass();
        mg2 mg2Var = (mg2) og2Var.a.get(cls);
        this.u = mg2Var == null ? og2Var.a(cls, null) : mg2Var;
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        byte b = this.q;
        Object obj = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) obj;
                switch (jx3.a[cs7Var.ordinal()]) {
                    case 1:
                        defaultLifecycleObserver.onCreate(ns7Var);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(ns7Var);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(ns7Var);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(ns7Var);
                        break;
                    case 5:
                        defaultLifecycleObserver.onStop(ns7Var);
                        break;
                    case 6:
                        defaultLifecycleObserver.onDestroy(ns7Var);
                        break;
                    case 7:
                        ds.i("ON_ANY must not been send by anybody");
                        break;
                    default:
                        qp3.c();
                        break;
                }
                ls7 ls7Var = (ls7) obj2;
                if (ls7Var != null) {
                    ls7Var.c(ns7Var, cs7Var);
                }
                break;
            case 1:
                aoa aoaVar = (aoa) obj;
                int i = foa.a[cs7Var.ordinal()];
                if (i == 1) {
                    aoaVar.j(true);
                } else if (i == 2) {
                    aoaVar.j(false);
                } else if (i == 3) {
                    aoaVar.h();
                    ((ss7) obj2).f(this);
                }
                break;
            default:
                ms7 ms7Var = (ms7) obj;
                HashMap map = ((mg2) obj2).a;
                mg2.a((List) map.get(cs7Var), ns7Var, cs7Var, ms7Var);
                mg2.a((List) map.get(cs7.ON_ANY), ns7Var, cs7Var, ms7Var);
                break;
        }
    }

    public kx3(DefaultLifecycleObserver defaultLifecycleObserver, ls7 ls7Var) {
        this.t = defaultLifecycleObserver;
        this.u = ls7Var;
    }

    public kx3(aoa aoaVar, goa goaVar, ss7 ss7Var) {
        this.t = aoaVar;
        this.u = ss7Var;
    }
}
