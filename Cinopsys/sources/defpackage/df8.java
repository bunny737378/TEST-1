package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class df8 {
    public static final Object b = new Object();
    public static volatile df8 c;
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public df8(int i) {
        this.a = i;
    }

    public static df8 e() {
        df8 df8Var;
        synchronized (b) {
            if (c == null) {
                c = new df8(3);
            }
            df8Var = c;
        }
        return df8Var;
    }

    public static String g(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public final void a(String str, String str2) {
        if (this.a <= 3) {
            Log.d(str, str2);
        }
    }

    public final void b(String str, String str2, Throwable th) {
        if (this.a <= 3) {
            Log.d(str, str2, th);
        }
    }

    public final void c(String str, String str2) {
        if (this.a <= 6) {
            Log.e(str, str2);
        }
    }

    public final void d(String str, String str2, Throwable th) {
        if (this.a <= 6) {
            Log.e(str, str2, th);
        }
    }

    public final void f(String str, String str2) {
        if (this.a <= 4) {
            Log.i(str, str2);
        }
    }

    public final void h(String str, String str2) {
        if (this.a <= 5) {
            Log.w(str, str2);
        }
    }

    public final void i(String str, String str2, Exception exc) {
        if (this.a <= 5) {
            Log.w(str, str2, exc);
        }
    }
}
