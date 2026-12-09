package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.ai2;
import defpackage.b17;
import defpackage.io4;
import defpackage.jo4;
import defpackage.lo4;
import defpackage.ns7;
import defpackage.qn5;
import defpackage.ss7;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b17 {
    @Override // defpackage.b17
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.b17
    public final Object b(Context context) {
        Object objE;
        qn5 qn5Var = new qn5(new lo4(context));
        qn5Var.a = true;
        if (io4.j == null) {
            synchronized (io4.i) {
                if (io4.j == null) {
                    io4.j = new io4(qn5Var);
                }
            }
        }
        ai2 ai2VarI = ai2.I(context);
        ai2VarI.getClass();
        synchronized (ai2.x) {
            objE = ((HashMap) ai2VarI.t).get(ProcessLifecycleInitializer.class);
            if (objE == null) {
                objE = ai2VarI.E(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        ss7 ss7VarH = ((ns7) objE).h();
        ss7VarH.a(new jo4(this, ss7VarH));
        return Boolean.TRUE;
    }
}
