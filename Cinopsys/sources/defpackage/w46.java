package defpackage;

import android.os.Build;
import android.view.View;
import com.cinopsys.movieshows.MainActivity;
import java.io.IOException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w46 implements lg, una, yy3 {
    public static /* synthetic */ void b() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void d(int i, int i2, Object obj, String str) {
        throw new IllegalArgumentException((str + i + obj + i2).toString());
    }

    public static /* synthetic */ void e(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + obj);
    }

    public static /* synthetic */ void f(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void g(pbd pbdVar) {
        throw new bo6(pbdVar);
    }

    public static /* synthetic */ void h(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void i(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void k(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void l(String str, Object obj) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void n(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void o() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void p(String str, Object obj) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void q() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void r(String str, Object obj) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void s(String str, Object obj) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void t(String str, Object obj) {
        throw new IllegalArgumentException(str + obj + '.');
    }

    public static /* synthetic */ void u(String str, Object obj) {
        throw new IllegalStateException(str + obj);
    }

    @Override // defpackage.lg
    public final void c(Object obj) {
        kg kgVar = (kg) obj;
        int i = MainActivity.M0;
        kgVar.getClass();
        if (kgVar.q != -1) {
            vc7 vc7Var = ef8.b;
        }
    }

    @Override // defpackage.una
    public final hak j(View view, hak hakVar) {
        v9k p9kVar;
        int i = MainActivity.M0;
        view.getClass();
        eak eakVar = hakVar.a;
        u27 u27VarI = eakVar.i(1);
        u27VarI.getClass();
        u27 u27VarI2 = eakVar.i(4);
        u27VarI2.getClass();
        int i2 = u27VarI2.b;
        if (i2 <= u27VarI.b) {
            return hakVar;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 36) {
            p9kVar = new u9k(hakVar);
        } else if (i3 >= 35) {
            p9kVar = new t9k(hakVar);
        } else if (i3 >= 34) {
            p9kVar = new s9k(hakVar);
        } else if (i3 >= 31) {
            p9kVar = new r9k(hakVar);
        } else if (i3 >= 30) {
            p9kVar = new q9k(hakVar);
        } else {
            p9kVar = i3 >= 29 ? new p9k(hakVar) : new o9k(hakVar);
        }
        p9kVar.d(1, u27.b(u27VarI.a, i2, u27VarI.c, u27VarI.d));
        return p9kVar.b();
    }

    @Override // defpackage.yy3
    public final void a(hgc hgcVar) {
    }
}
