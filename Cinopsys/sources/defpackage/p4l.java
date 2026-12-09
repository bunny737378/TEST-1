package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.DeadObjectException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class p4l implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p4l(xg1 xg1Var, Bundle bundle, Activity activity, vtk vtkVar) {
        this.a = (byte) 4;
        this.b = xg1Var;
        this.c = bundle;
        this.d = activity;
        this.e = vtkVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        jsk jskVar;
        switch (this.a) {
            case 0:
                sbl sblVar = ((w5l) this.e).f;
                sblVar.X();
                wzk wzkVar = sblVar.u;
                sbl.W(wzkVar);
                return wzkVar.a1((String) this.b, (String) this.c, (String) this.d);
            case 1:
                sbl sblVar2 = ((w5l) this.e).f;
                sblVar2.X();
                wzk wzkVar2 = sblVar2.u;
                sbl.W(wzkVar2);
                return wzkVar2.a1((String) this.b, (String) this.c, (String) this.d);
            case 2:
                sbl sblVar3 = ((w5l) this.e).f;
                sblVar3.X();
                wzk wzkVar3 = sblVar3.u;
                sbl.W(wzkVar3);
                return wzkVar3.e1((String) this.b, (String) this.c, (String) this.d);
            case 3:
                sbl sblVar4 = ((w5l) this.e).f;
                sblVar4.X();
                wzk wzkVar4 = sblVar4.u;
                sbl.W(wzkVar4);
                return wzkVar4.e1((String) this.b, (String) this.c, (String) this.d);
            default:
                xg1 xg1Var = (xg1) this.b;
                Bundle bundle = (Bundle) this.c;
                Activity activity = (Activity) this.d;
                vtk vtkVar = (vtk) this.e;
                try {
                    synchronized (xg1Var.a) {
                        jskVar = xg1Var.i;
                        break;
                    }
                    if (jskVar == null) {
                        xg1Var.B(-1, 107, null);
                    } else {
                        ((esk) jskVar).T(xg1Var.g.getPackageName(), bundle, new bvk(new WeakReference(activity), vtkVar));
                    }
                } catch (DeadObjectException e) {
                    xg1Var.B(-1, 106, e);
                } catch (Exception e2) {
                    xg1Var.B(6, 106, e2);
                }
                return null;
        }
    }

    public /* synthetic */ p4l(w5l w5lVar, String str, String str2, String str3, byte b) {
        this.a = b;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = w5lVar;
    }
}
