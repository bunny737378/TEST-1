package defpackage;

import android.content.Context;
import android.view.View;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class de extends lk9 {
    public final /* synthetic */ byte l = 0;
    public final /* synthetic */ ge m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(ge geVar, Context context, qdg qdgVar, View view) {
        super(context, qdgVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = geVar;
        if ((qdgVar.A.x & 32) != 32) {
            View view2 = geVar.A;
            this.e = view2 == null ? (View) geVar.z : view2;
        }
        ztk ztkVar = geVar.O;
        this.h = ztkVar;
        jk9 jk9Var = this.i;
        if (jk9Var != null) {
            jk9Var.f(ztkVar);
        }
    }

    @Override // defpackage.lk9
    public final void c() {
        byte b = this.l;
        ge geVar = this.m;
        switch (b) {
            case 0:
                geVar.L = null;
                super.c();
                break;
            default:
                uj9 uj9Var = geVar.u;
                if (uj9Var != null) {
                    uj9Var.d(true);
                }
                geVar.K = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(ge geVar, Context context, uj9 uj9Var, View view) {
        super(context, uj9Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = geVar;
        this.f = 8388613;
        ztk ztkVar = geVar.O;
        this.h = ztkVar;
        jk9 jk9Var = this.i;
        if (jk9Var != null) {
            jk9Var.f(ztkVar);
        }
    }
}
