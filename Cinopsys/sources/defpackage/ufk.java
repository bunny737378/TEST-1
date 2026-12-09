package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ufk {
    public static final ufk b;
    public tr0 a;

    static {
        ufk ufkVar = new ufk();
        ufkVar.a = null;
        b = ufkVar;
    }

    public static tr0 a(Context context) {
        tr0 tr0Var;
        ufk ufkVar = b;
        synchronized (ufkVar) {
            tr0Var = ufkVar.a;
            if (tr0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                tr0Var = new tr0(context);
                ufkVar.a = tr0Var;
            }
        }
        return tr0Var;
    }
}
