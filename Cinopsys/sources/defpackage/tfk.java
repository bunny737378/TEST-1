package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class tfk {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final qfk a(o0 o0Var, x03 x03Var, cz2 cz2Var) {
        gt gtVar;
        qfk qfkVar;
        Object[] objArr = 0;
        if (v26.a.compareAndSet(false, true)) {
            rp1 rp1VarD = rn3.d(1, 6, null);
            i53.A(bv3.a((yb3) vy.E.getValue()), null, null, new oy0(rp1VarD, objArr == true ? 1 : 0, (byte) 11), 3);
            d2 d2Var = new d2(rp1VarD, (byte) 21);
            synchronized (xyf.d) {
                xyf.j = ql2.g1(xyf.j, d2Var);
            }
            xyf.c();
        }
        if (o0Var.getChildCount() > 0) {
            View childAt = o0Var.getChildAt(0);
            if (childAt instanceof gt) {
                gtVar = (gt) childAt;
            }
            if (gtVar == null) {
                gtVar = new gt(o0Var.getContext(), x03Var);
                o0Var.addView(gtVar.getView(), a);
            }
            gtVar.setComposeViewContext(x03Var);
            if (o0Var.getComposeViewContext$androidx_compose_ui_ui() != null) {
                x03Var.e();
                gtVar.setComposeViewContextIncrementedDuringInit$androidx_compose_ui_ui(true);
            }
            Object tag = gtVar.getTag(R.id.wrapped_composition_tag);
            qfkVar = tag instanceof qfk ? (qfk) tag : null;
            if (qfkVar == null) {
                qfkVar = new qfk(gtVar, new r13(x03Var.c(), new xli(gtVar.getRoot())));
                gtVar.setTag(R.id.wrapped_composition_tag, qfkVar);
            }
            qfkVar.b(cz2Var);
            gtVar.setFrameEndScheduler$androidx_compose_ui_ui(new sfk(x03Var.c()));
            return qfkVar;
        }
        o0Var.removeAllViews();
        gtVar = null;
        if (gtVar == null) {
            gtVar = new gt(o0Var.getContext(), x03Var);
            o0Var.addView(gtVar.getView(), a);
        }
        gtVar.setComposeViewContext(x03Var);
        if (o0Var.getComposeViewContext$androidx_compose_ui_ui() != null) {
            x03Var.e();
            gtVar.setComposeViewContextIncrementedDuringInit$androidx_compose_ui_ui(true);
        }
        Object tag2 = gtVar.getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof qfk) {
        }
        if (qfkVar == null) {
            qfkVar = new qfk(gtVar, new r13(x03Var.c(), new xli(gtVar.getRoot())));
            gtVar.setTag(R.id.wrapped_composition_tag, qfkVar);
        }
        qfkVar.b(cz2Var);
        gtVar.setFrameEndScheduler$androidx_compose_ui_ui(new sfk(x03Var.c()));
        return qfkVar;
    }
}
