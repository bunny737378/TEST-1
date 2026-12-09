package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class w54 {
    public static final pv c = pv.d();
    public static w54 d;
    public volatile SharedPreferences a;
    public final ExecutorService b;

    public w54(ExecutorService executorService) {
        this.b = executorService;
    }

    public static Context a() {
        try {
            nd5.c();
            nd5 nd5VarC = nd5.c();
            nd5VarC.a();
            return nd5VarC.a;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public static synchronized w54 b() {
        w54 w54Var;
        w54Var = d;
        if (w54Var == null) {
            w54Var = new w54(Executors.newSingleThreadExecutor());
            d = w54Var;
        }
        return w54Var;
    }

    public final synchronized void c(Context context) {
        if (this.a == null && context != null) {
            this.b.execute(new xh1(this, context, (byte) 10));
        }
    }

    public final void d(String str, double d2) {
        if (this.a == null) {
            c(a());
            if (this.a == null) {
                return;
            }
        }
        this.a.edit().putLong(str, Double.doubleToRawLongBits(d2)).apply();
    }

    public final void e(String str, long j) {
        if (this.a == null) {
            c(a());
            if (this.a == null) {
                return;
            }
        }
        this.a.edit().putLong(str, j).apply();
    }

    public final void f(String str, String str2) {
        if (this.a == null) {
            c(a());
            if (this.a == null) {
                return;
            }
        }
        SharedPreferences sharedPreferences = this.a;
        if (str2 == null) {
            sharedPreferences.edit().remove(str).apply();
        } else {
            sharedPreferences.edit().putString(str, str2).apply();
        }
    }

    public final void g(String str, boolean z) {
        if (this.a == null) {
            c(a());
            if (this.a == null) {
                return;
            }
        }
        this.a.edit().putBoolean(str, z).apply();
    }
}
