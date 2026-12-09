package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class bf8 extends ze8 {
    public final re3 a;

    public bf8(akd akdVar) {
        this.a = new re3(akdVar);
    }

    @Override // defpackage.ze8
    public final void a(nie nieVar, String str, String str2, Throwable th) {
        str.getClass();
        re3 re3Var = this.a;
        try {
            if (th == null) {
                int iOrdinal = nieVar.ordinal();
                if (iOrdinal == 0) {
                    Log.v(str2, str);
                    return;
                }
                if (iOrdinal == 1) {
                    Log.d(str2, str);
                    return;
                }
                if (iOrdinal == 2) {
                    Log.i(str2, str);
                    return;
                }
                if (iOrdinal == 3) {
                    Log.w(str2, str);
                    return;
                } else if (iOrdinal == 4) {
                    Log.e(str2, str);
                    return;
                } else {
                    if (iOrdinal != 5) {
                        throw new wv2();
                    }
                    Log.println(7, str2, str);
                    return;
                }
            }
            int iOrdinal2 = nieVar.ordinal();
            if (iOrdinal2 == 0) {
                Log.v(str2, str, th);
                return;
            }
            if (iOrdinal2 == 1) {
                Log.d(str2, str, th);
                return;
            }
            if (iOrdinal2 == 2) {
                Log.i(str2, str, th);
                return;
            }
            if (iOrdinal2 == 3) {
                Log.w(str2, str, th);
                return;
            }
            if (iOrdinal2 == 4) {
                Log.e(str2, str, th);
                return;
            }
            if (iOrdinal2 != 5) {
                throw new wv2();
            }
            Log.println(7, str2, str + '\n' + Log.getStackTraceString(th));
        } catch (RuntimeException unused) {
            re3Var.a(nieVar, str, str2, th);
        } catch (UnsatisfiedLinkError unused2) {
            re3Var.a(nieVar, str, str2, th);
        }
    }
}
