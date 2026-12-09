package defpackage;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import com.cinopsys.movieshows.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class mak {
    public static final WeakHashMap w = new WeakHashMap();
    public final rz a;
    public final rz b;
    public final rz c;
    public final rz d;
    public final rz e;
    public final rz f;
    public final rz g;
    public final rz h;
    public final rz i;
    public final owi j;
    public final f4b k;
    public final toi l;
    public final owi m;
    public final owi n;
    public final owi o;
    public final owi p;
    public final owi q;
    public final owi r;
    public final owi s;
    public final boolean t;
    public int u;
    public final y27 v;

    public mak(View view) {
        rz rzVar = new rz(4, "captionBar");
        this.a = rzVar;
        rz rzVar2 = new rz(128, "displayCutout");
        this.b = rzVar2;
        rz rzVar3 = new rz(8, "ime");
        this.c = rzVar3;
        rz rzVar4 = new rz(32, "mandatorySystemGestures");
        this.d = rzVar4;
        rz rzVar5 = new rz(2, "navigationBars");
        this.e = rzVar5;
        rz rzVar6 = new rz(1, "statusBars");
        this.f = rzVar6;
        rz rzVar7 = new rz(519, "systemBars");
        this.g = rzVar7;
        rz rzVar8 = new rz(16, "systemGestures");
        this.h = rzVar8;
        rz rzVar9 = new rz(64, "tappableElement");
        this.i = rzVar9;
        owi owiVar = new owi(new d37(0, 0, 0, 0), "waterfall");
        this.j = owiVar;
        this.k = tl8.B(null);
        toi toiVar = new toi(new toi(rzVar7, rzVar3), rzVar2);
        this.l = toiVar;
        new toi(toiVar, new toi(new toi(new toi(rzVar9, rzVar4), rzVar8), owiVar));
        this.m = e9e.M(4, "captionBarIgnoringVisibility");
        this.n = e9e.M(2, "navigationBarsIgnoringVisibility");
        this.o = e9e.M(1, "statusBarsIgnoringVisibility");
        this.p = e9e.M(519, "systemBarsIgnoringVisibility");
        this.q = e9e.M(64, "tappableElementIgnoringVisibility");
        this.r = new owi(new d37(0, 0, 0, 0), "imeAnimationTarget");
        this.s = new owi(new d37(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.t = bool != null ? bool.booleanValue() : false;
        this.v = new y27(this);
        WeakHashMap weakHashMap = dzi.a;
        hak hakVarA = xyi.a(view);
        if (hakVarA != null) {
            eak eakVar = hakVarA.a;
            rzVar.f(eakVar.u(4));
            rzVar2.f(eakVar.u(128));
            rzVar3.f(eakVar.u(8));
            rzVar4.f(eakVar.u(32));
            rzVar5.f(eakVar.u(2));
            rzVar6.f(eakVar.u(1));
            rzVar7.f(eakVar.u(519));
            rzVar8.f(eakVar.u(16));
            rzVar9.f(eakVar.u(64));
        }
    }

    public static void b(mak makVar, hak hakVar) {
        boolean z = false;
        makVar.a.g(hakVar, 0);
        makVar.c.g(hakVar, 0);
        makVar.b.g(hakVar, 0);
        makVar.e.g(hakVar, 0);
        makVar.f.g(hakVar, 0);
        makVar.g.g(hakVar, 0);
        makVar.h.g(hakVar, 0);
        makVar.i.g(hakVar, 0);
        makVar.d.g(hakVar, 0);
        makVar.m.f(zsk.Z(hakVar.a.j(4)));
        makVar.n.f(zsk.Z(hakVar.a.j(2)));
        makVar.o.f(zsk.Z(hakVar.a.j(1)));
        makVar.p.f(zsk.Z(hakVar.a.j(519)));
        makVar.q.f(zsk.Z(hakVar.a.j(64)));
        bd4 bd4VarH = hakVar.a.h();
        makVar.j.f(zsk.Z(bd4VarH != null ? bd4VarH.a() : u27.e));
        ew ewVar = null;
        if (bd4VarH != null) {
            Path pathG = Build.VERSION.SDK_INT >= 31 ? ad4.g(bd4VarH.a) : null;
            if (pathG != null) {
                ewVar = new ew(pathG);
            }
        }
        makVar.k.setValue(ewVar);
        synchronized (xyf.d) {
            z3a z3aVar = xyf.k.h;
            if (z3aVar != null && z3aVar.h()) {
                z = true;
            }
        }
        if (z) {
            xyf.c();
        }
    }

    public final void a(View view) {
        if (this.u == 0) {
            y27 y27Var = this.v;
            y27Var.v = false;
            y27Var.w = 0;
            y27Var.x = null;
            WeakHashMap weakHashMap = dzi.a;
            wyi.c(view, y27Var);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(y27Var);
            n9k.a(view, y27Var);
        }
        this.u++;
    }
}
