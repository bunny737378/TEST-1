package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class ijk implements Runnable {
    public static final zp6 u = new zp6("RevokeAccessOperation", new String[0]);
    public final String q;
    public final w9g t;

    public ijk(String str) {
        ual.m(str);
        this.q = str;
        this.t = new w9g(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zp6 zp6Var = u;
        Status status = Status.y;
        try {
            String str = this.q;
            StringBuilder sb = new StringBuilder(str.length() + 50);
            sb.append("https://accounts.google.com/o/oauth2/revoke?token=");
            sb.append(str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(sb.toString()).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.w;
            } else {
                Log.e(zp6Var.a, zp6Var.b.concat("Unable to revoke access!"));
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(responseCode).length() + 15);
            sb2.append("Response Code: ");
            sb2.append(responseCode);
            String string = sb2.toString();
            if (zp6Var.c <= 3) {
                Log.d(zp6Var.a, zp6Var.b.concat(string));
            }
        } catch (IOException e) {
            Log.e(zp6Var.a, zp6Var.b.concat("IOException when revoking access: ".concat(String.valueOf(e.toString()))));
        } catch (Exception e2) {
            Log.e(zp6Var.a, zp6Var.b.concat("Exception when revoking access: ".concat(String.valueOf(e2.toString()))));
        }
        this.t.e(status);
    }
}
