package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class vyi implements View.OnApplyWindowInsetsListener {
    public hak a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ una c;

    public vyi(View view, una unaVar) {
        this.b = view;
        this.c = unaVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        hak hakVarC = hak.c(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        una unaVar = this.c;
        if (i < 30) {
            wyi.a(windowInsets, this.b);
            if (hakVarC.equals(this.a)) {
                return unaVar.j(view, hakVarC).b();
            }
        }
        this.a = hakVarC;
        hak hakVarJ = unaVar.j(view, hakVarC);
        if (i >= 30) {
            return hakVarJ.b();
        }
        WeakHashMap weakHashMap = dzi.a;
        view.requestApplyInsets();
        return hakVarJ.b();
    }
}
