package defpackage;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class epd extends c2i {
    public volatile xa5 d;

    public final void e0() {
        if (this.d == null) {
            return;
        }
        try {
            this.d.close();
        } finally {
            this.d = null;
        }
    }

    public abstract void f0();

    @Override // defpackage.c2i
    public final void v(ufi ufiVar) {
        e0();
        if (ufiVar == null || bvc.c(ufiVar.q)) {
            return;
        }
        Log.w("FirebaseCrashlytics", "Scotty upload is in an unrecoverable state!", null);
        f0();
    }

    @Override // defpackage.c2i
    public final void w(iv ivVar) {
        String message;
        int i;
        e0();
        if (ivVar == null || (i = ivVar.a) == 200 || !(i == 504 || i == 503 || i == 502 || i == 500 || i == 429 || i == 425 || i == 408)) {
            int i2 = ivVar.a;
            String strB = ((hz3) ivVar.b).b("X-GUploader-UploadID");
            if (Build.VERSION.SDK_INT < 33) {
                message = "";
            } else {
                try {
                    InputStream inputStream = (InputStream) ivVar.c;
                    try {
                        String str = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
                        inputStream.close();
                        message = str;
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    message = e.getMessage();
                }
            }
            StringBuilder sbS = tb2.s("Scotty upload returned; status ", i2, ", uploadId: ", strB, ": ");
            sbS.append(message);
            String string = sbS.toString();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", string, null);
            }
            f0();
        }
    }

    public void g0(String str) {
    }
}
