package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class kmc implements cb5 {
    public static final Charset u = Charset.forName("UTF-8");
    public final File q;
    public jmc t;

    public kmc(File file) {
        this.q = file;
    }

    @Override // defpackage.cb5
    public final void a() {
        iv2.b(this.t, "There was a problem closing the Crashlytics log file.");
        this.t = null;
    }

    public final void b() {
        File file = this.q;
        if (this.t == null) {
            try {
                this.t = new jmc(file);
            } catch (IOException e) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    @Override // defpackage.cb5
    public final String d() {
        xv2 xv2Var;
        byte[] bArr;
        if (this.q.exists()) {
            b();
            jmc jmcVar = this.t;
            if (jmcVar == null) {
                xv2Var = null;
            } else {
                int[] iArr = {0};
                byte[] bArr2 = new byte[jmcVar.y()];
                try {
                    this.t.i(new pq6(bArr2, iArr, (byte) 23));
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e);
                }
                xv2Var = new xv2(bArr2, iArr[0], (byte) 4);
            }
        } else {
            xv2Var = null;
        }
        if (xv2Var == null) {
            bArr = null;
        } else {
            int i = xv2Var.t;
            bArr = new byte[i];
            System.arraycopy((byte[]) xv2Var.u, 0, bArr, 0, i);
        }
        if (bArr != null) {
            return new String(bArr, u);
        }
        return null;
    }

    @Override // defpackage.cb5
    public final void f(String str, long j) {
        b();
        if (this.t != null) {
            try {
                if (str.length() > 16384) {
                    str = "...".concat(str.substring(str.length() - 16384));
                }
                this.t.c(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(u));
                while (!this.t.l() && this.t.y() > 65536) {
                    this.t.r();
                }
            } catch (IOException e) {
                Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e);
            }
        }
    }
}
