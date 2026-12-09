package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xl4 implements Runnable {
    public final /* synthetic */ fm4 q;
    public final /* synthetic */ jvg t;
    public final /* synthetic */ jvg u;
    public final /* synthetic */ MainActivity v;
    public final /* synthetic */ View w;

    public /* synthetic */ xl4(fm4 fm4Var, jvg jvgVar, jvg jvgVar2, MainActivity mainActivity, View view) {
        this.q = fm4Var;
        this.t = jvgVar;
        this.u = jvgVar2;
        this.v = mainActivity;
        this.w = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.v.getWindow();
        window.getClass();
        jvg jvgVar = this.t;
        gt5 gt5Var = jvgVar.c;
        View view = this.w;
        Resources resources = view.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) gt5Var.j(resources)).booleanValue();
        jvg jvgVar2 = this.u;
        gt5 gt5Var2 = jvgVar2.c;
        Resources resources2 = view.getResources();
        resources2.getClass();
        this.q.b(jvgVar, jvgVar2, window, view, zBooleanValue, ((Boolean) gt5Var2.j(resources2)).booleanValue());
    }
}
