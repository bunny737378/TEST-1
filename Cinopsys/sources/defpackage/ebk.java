package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class ebk {
    public static final y3a a;

    static {
        long[] jArr = cod.a;
        a = new y3a();
    }

    public static final l13 a(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof l13) {
            return (l13) tag;
        }
        return null;
    }

    public static final p0d b(View view) {
        yb3 yb3Var;
        yy yyVar;
        if (!view.isAttachedToWindow()) {
            j17.c("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        Object objC = e77.C(view);
        while (objC instanceof View) {
            View view2 = (View) objC;
            if (view2.getId() == 16908290) {
                break;
            }
            objC = view2.getParent();
            view = view2;
        }
        l13 l13VarA = a(view);
        ja3 ja3Var = null;
        if (l13VarA != null) {
            if (l13VarA instanceof p0d) {
                return (p0d) l13VarA;
            }
            ds.r("root viewTreeParentCompositionContext is not a Recomposer");
            return null;
        }
        ((yak) zak.a.get()).getClass();
        yb3 yb3Var2 = ip4.q;
        zj7 zj7Var = vy.E;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            yb3Var = (yb3) vy.E.getValue();
        } else {
            yb3Var = (yb3) vy.F.get();
            if (yb3Var == null) {
                ds.r("no AndroidUiDispatcher for this thread");
                return null;
            }
        }
        yb3 yb3VarO = yb3Var.O(yb3Var2);
        xr9 xr9Var = (xr9) yb3VarO.R(ya6.D);
        if (xr9Var != null) {
            yyVar = new yy(xr9Var);
            bc4 bc4Var = (bc4) yyVar.u;
            synchronized (bc4Var.c) {
                bc4Var.a = false;
            }
        } else {
            yyVar = null;
        }
        o1d o1dVar = new o1d();
        yb3 at9Var = (zs9) yb3VarO.R(xe8.S);
        if (at9Var == null) {
            at9Var = new at9(view.getContext().getApplicationContext());
            o1dVar.q = at9Var;
        }
        if (yyVar != null) {
            yb3Var2 = yyVar;
        }
        yb3 yb3VarO2 = yb3VarO.O(yb3Var2).O(at9Var);
        p0d p0dVar = new p0d(yb3VarO2);
        synchronized (p0dVar.d) {
            p0dVar.u = true;
        }
        da3 da3VarA = bv3.a(yb3VarO2);
        ns7 ns7VarN = tl8.n(view);
        ss7 ss7VarH = ns7VarN != null ? ns7VarN.h() : null;
        if (ss7VarH == null) {
            j17.d("ViewTreeLifecycleOwner not found from " + view);
            qp3.j();
            return null;
        }
        view.addOnAttachStateChangeListener(new abk(view, p0dVar));
        ss7VarH.a(new cbk(da3VarA, yyVar, p0dVar, o1dVar));
        view.setTag(R.id.androidx_compose_ui_view_composition_context, p0dVar);
        t26 t26Var = t26.q;
        Handler handler = view.getHandler();
        int i = f76.a;
        view.addOnAttachStateChangeListener(new ev(i53.A(t26Var, new e76(handler, "windowRecomposer cleanup", false).x, null, new vt((byte) 28, ja3Var, (Object) p0dVar, (Object) view), 2), (byte) 2));
        return p0dVar;
    }
}
