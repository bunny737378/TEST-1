package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u88 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ d98 t;
    public final /* synthetic */ Uri u;

    public /* synthetic */ u88(d98 d98Var, Uri uri, byte b) {
        this.q = b;
        this.t = d98Var;
        this.u = uri;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws IOException {
        byte b = this.q;
        woi woiVar = woi.a;
        Uri uri = this.u;
        d98 d98Var = this.t;
        File file = (File) obj;
        switch (b) {
            case 0:
                file.getClass();
                InputStream inputStreamOpenInputStream = d98Var.a.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    vbd.t("cannot open ", uri);
                    return null;
                }
                try {
                    d98.a(inputStreamOpenInputStream, file, 12582912L, new n08((byte) 14));
                    inputStreamOpenInputStream.close();
                    return woiVar;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nal.g(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            default:
                file.getClass();
                InputStream inputStreamOpenInputStream2 = d98Var.a.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream2 == null) {
                    vbd.t("cannot open ", uri);
                    return null;
                }
                try {
                    d98.a(inputStreamOpenInputStream2, file, 8388608L, new n08((byte) 17));
                    inputStreamOpenInputStream2.close();
                    return woiVar;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        nal.g(inputStreamOpenInputStream2, th3);
                        throw th4;
                    }
                }
        }
    }
}
