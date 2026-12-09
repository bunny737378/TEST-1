package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class de5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public de5(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = wcg.a;
        ual.r("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static de5 a(Context context) {
        y9e y9eVar = new y9e(context, (byte) 6);
        String strN = y9eVar.n("google_app_id");
        if (TextUtils.isEmpty(strN)) {
            return null;
        }
        return new de5(strN, y9eVar.n("google_api_key"), y9eVar.n("firebase_database_url"), y9eVar.n("ga_trackingId"), y9eVar.n("gcm_defaultSenderId"), y9eVar.n("google_storage_bucket"), y9eVar.n("recaptcha_site_key"), y9eVar.n("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof de5)) {
            return false;
        }
        de5 de5Var = (de5) obj;
        return Objects.equals(this.b, de5Var.b) && Objects.equals(this.a, de5Var.a) && Objects.equals(this.c, de5Var.c) && Objects.equals(this.d, de5Var.d) && Objects.equals(this.e, de5Var.e) && Objects.equals(this.f, de5Var.f) && Objects.equals(this.g, de5Var.g) && Objects.equals(this.h, de5Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        pq6 pq6Var = new pq6(this);
        pq6Var.d("applicationId", this.b);
        pq6Var.d("apiKey", this.a);
        pq6Var.d("databaseUrl", this.c);
        pq6Var.d("gcmSenderId", this.e);
        pq6Var.d("storageBucket", this.f);
        pq6Var.d("recaptchaSiteKey", this.g);
        pq6Var.d("projectId", this.h);
        return pq6Var.toString();
    }
}
