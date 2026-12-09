package defpackage;

import android.util.JsonReader;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ag3 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        File file = (File) obj;
        try {
            yf3 yf3Var = cg3.g;
            String strF = cg3.f(file);
            yf3Var.getClass();
            try {
                JsonReader jsonReader = new JsonReader(new StringReader(strF));
                try {
                    yo0 yo0VarH = yf3.h(jsonReader);
                    jsonReader.close();
                    return Optional.of(yo0VarH);
                } catch (Throwable th) {
                    try {
                        jsonReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IllegalStateException e) {
                throw new IOException(e);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to read the Profiling Manager file ", e2);
            return Optional.empty();
        }
    }
}
