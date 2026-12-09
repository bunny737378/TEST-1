package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class jjk extends b36 {
    public static byte k = 1;

    public final synchronized int c() {
        byte b;
        b = k;
        if (b == 1) {
            Context context = this.a;
            d36 d36Var = d36.d;
            int iB = d36Var.b(context, 12451000);
            if (iB == 0) {
                b = 4;
                k = (byte) 4;
            } else if (d36Var.a(iB, context, null) != null || hl4.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                b = 2;
                k = (byte) 2;
            } else {
                b = 3;
                k = (byte) 3;
            }
        }
        return b;
    }
}
