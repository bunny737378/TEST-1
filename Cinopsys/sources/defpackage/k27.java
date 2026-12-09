package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class k27 {
    public final ekb a;
    public final qi b;
    public final Object c = new Object();
    public final h4a d = new h4a(0, new j8j[16]);
    public boolean e;

    public k27(ekb ekbVar, qi qiVar) {
        this.a = ekbVar;
        this.b = qiVar;
    }

    public final dka a(EditorInfo editorInfo) {
        dka ekaVar;
        synchronized (this.c) {
            if (this.e) {
                return null;
            }
            InputConnection inputConnectionA = this.a.a(editorInfo);
            or4 or4Var = new or4(this, (byte) 19);
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ekaVar = new fka(inputConnectionA, or4Var);
            } else {
                ekaVar = i >= 25 ? new eka(inputConnectionA, or4Var) : new dka(inputConnectionA, or4Var);
            }
            this.d.b(new j8j(ekaVar));
            return ekaVar;
        }
    }

    public final boolean b() {
        return !this.e;
    }
}
