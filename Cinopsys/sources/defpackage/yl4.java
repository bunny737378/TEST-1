package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class yl4 extends View {
    public final /* synthetic */ xl4 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl4(xl4 xl4Var, Context context) {
        super(context);
        this.q = xl4Var;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.q.run();
    }
}
