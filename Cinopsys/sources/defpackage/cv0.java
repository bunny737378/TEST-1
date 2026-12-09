package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class cv0 implements jd4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cv0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.jd4
    public final void a() throws Exception {
        ech echVar;
        switch (this.a) {
            case 0:
                ((xu0) this.b).b((a03) this.c);
                break;
            case 1:
                bch bchVar = (bch) this.b;
                if (bchVar != null && (echVar = (ech) this.c) != null) {
                    ArrayList arrayListD1 = ql2.d1(bchVar.j, new k3b(echVar, echVar));
                    boolean zI = e77.i(ql2.T0(arrayListD1), ql2.T0(bchVar.j));
                    bchVar.j = arrayListD1;
                    if (!zI) {
                        bchVar.c();
                    }
                    break;
                }
                break;
            case 2:
                ea6 ea6Var = (ea6) this.b;
                if (ea6Var != null) {
                    ((gy5) this.c).a.remove(ea6Var);
                }
                break;
            case 3:
                ((o07) this.b).a.l((m07) this.c);
                break;
            case 4:
                ((ho7) this.b).u.k(this.c);
                break;
            case 5:
                ((f03) this.b).h();
                ((n6a) this.c).e = null;
                break;
            case 6:
                ((qgi) this.b).j.remove((rgi) this.c);
                break;
            case 7:
                ((qgi) this.b).i.remove((ngi) this.c);
                break;
            default:
                mak makVar = (mak) this.b;
                View view = (View) this.c;
                int i = makVar.u - 1;
                makVar.u = i;
                if (i == 0) {
                    WeakHashMap weakHashMap = dzi.a;
                    wyi.c(view, null);
                    n9k.a(view, null);
                    view.removeOnAttachStateChangeListener(makVar.v);
                }
                break;
        }
    }
}
