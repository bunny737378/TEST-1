package defpackage;

import android.view.autofill.AutofillId;
import java.util.ConcurrentModificationException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ds implements fe0 {
    public static /* bridge */ /* synthetic */ AutofillId e(Object obj) {
        return (AutofillId) obj;
    }

    public static /* synthetic */ void f() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void g(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void i(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void l(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void r(String str) {
        throw new IllegalStateException(str);
    }

    @Override // defpackage.fe0
    public final int d(int i, eh7 eh7Var) {
        return lra.d(1.0f, eh7Var == eh7.q ? -1.0f : 1.0f, i / 2.0f);
    }
}
