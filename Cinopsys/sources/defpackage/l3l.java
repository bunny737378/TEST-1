package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class l3l implements y8l {
    public final f4l q;

    public l3l(sbl sblVar) {
        this.q = sblVar.E;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    @Override // defpackage.y8l
    public final void a(int i, IOException iOException, byte[] bArr) {
        int i2 = i;
        f4l f4lVar = this.q;
        u8l u8lVar = f4lVar.E;
        zrk zrkVar = f4lVar.v;
        k2l k2lVar = f4lVar.x;
        if (i2 == 200 || i2 == 204) {
            if (iOException == null) {
                h3l h3lVar = f4lVar.w;
                f4l.k(h3lVar);
                h3lVar.J.a(true);
                if (bArr != null || bArr.length == 0) {
                    f4l.m(k2lVar);
                    k2lVar.E.a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        f4l.m(k2lVar);
                        k2lVar.E.a("Deferred Deep Link is empty.");
                        return;
                    }
                    String strOptString2 = jSONObject.optString("gclid", "");
                    String strOptString3 = jSONObject.optString("gbraid", "");
                    String strOptString4 = jSONObject.optString("gad_source", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    Bundle bundle = new Bundle();
                    gcl gclVar = f4lVar.A;
                    f4l.k(gclVar);
                    if (!gclVar.Y0(strOptString)) {
                        f4l.m(k2lVar);
                        k2lVar.A.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                        kqk.a();
                        if (zrkVar.j0(null, z0l.E0) && gcl.x0(f4lVar.q().f0())) {
                            gclVar.f1(bundle, Uri.parse(strOptString), false);
                            bundle.putString("_cis", "ddp");
                            u8lVar.k0("auto", "_cmp", bundle);
                            return;
                        }
                        return;
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        bundle.putString("gbraid", strOptString3);
                    }
                    if (!TextUtils.isEmpty(strOptString4)) {
                        bundle.putString("gad_source", strOptString4);
                    }
                    bundle.putString("gclid", strOptString2);
                    bundle.putString("_cis", "ddp");
                    kqk.a();
                    if (zrkVar.j0(null, z0l.E0) && gcl.x0(f4lVar.q().f0())) {
                        gclVar.f1(bundle, Uri.parse(strOptString), true);
                    }
                    u8lVar.k0("auto", "_cmp", bundle);
                    gclVar.Z0(strOptString, dOptDouble);
                    return;
                } catch (JSONException e) {
                    f4l.m(k2lVar);
                    k2lVar.x.b("Failed to parse the Deferred Deep Link response. exception", e);
                    return;
                }
            }
        } else if (i2 == 304) {
            i2 = 304;
            if (iOException == null) {
                h3l h3lVar2 = f4lVar.w;
                f4l.k(h3lVar2);
                h3lVar2.J.a(true);
                if (bArr != null) {
                }
                f4l.m(k2lVar);
                k2lVar.E.a("Deferred Deep Link response empty.");
                return;
            }
        }
        f4l.m(k2lVar);
        k2lVar.A.c(Integer.valueOf(i2), iOException, "Network Request for Deferred Deep Link failed. response, exception");
    }

    public final boolean b() {
        f4l f4lVar = this.q;
        try {
            return ufk.a(f4lVar.q).a(128, "com.android.vending").versionCode >= 80837300;
        } catch (Exception e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.F.b("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }

    public /* synthetic */ l3l(f4l f4lVar) {
        this.q = f4lVar;
    }
}
