package androidx.work;

import android.content.Context;
import defpackage.b17;
import defpackage.df8;
import defpackage.gck;
import defpackage.n33;
import defpackage.p26;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class WorkManagerInitializer implements b17 {
    public static final String a = df8.g("WrkMgrInitializer");

    @Override // defpackage.b17
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.b17
    public final Object b(Context context) {
        df8.e().a(a, "Initializing WorkManager with default configuration.");
        n33 n33Var = new n33(new p26((byte) 7, false));
        context.getClass();
        gck.g(context, n33Var);
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        return gckVarE;
    }
}
